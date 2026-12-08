package dev.jensh.buildingpalette.test;

import dev.jensh.buildingpalette.*;
import dev.jensh.buildingpalette.compat.BulkStorage;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.*;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.ItemStackHandler;

public final class BulkStorageTest {
    /** Any shape becomes blocks, tops up the stack already there, and nothing is rounded. */
    public static void keepsBlocks(GameTestHelper test) {
        var storage = new ItemStackHandler(4);
        test.assertTrue(BulkStorage.insert(storage, new ItemStack(Items.DIAMOND, 3), false) == null, "Other items are left to the inventory");
        ItemStack slabs = new ItemStack(Items.OAK_SLAB, 3);
        test.assertTrue(BulkStorage.insert(storage, slabs, true).isEmpty(), "Slabs fit");
        test.assertTrue(storage.getStackInSlot(0).isEmpty(), "Simulation stores nothing");
        test.assertTrue(BulkStorage.insert(storage, slabs, false).isEmpty(), "Slabs stored");
        test.assertTrue(storage.getStackInSlot(0).is(Items.OAK_PLANKS), "Slabs are kept as planks");
        test.assertValueEqual(MaterialStacks.units(storage.getStackInSlot(0)), 12, "One and a half blocks");
        test.assertTrue(BulkStorage.insert(storage, new ItemStack(Items.OAK_STAIRS, 5), false).isEmpty(), "Stairs stored");
        test.assertValueEqual(MaterialStacks.units(storage.getStackInSlot(0)), 42, "Stairs join the same stack");
        test.assertTrue(storage.getStackInSlot(1).isEmpty(), "No second stack while the first has room");
        test.assertTrue(BulkStorage.insert(storage, new ItemStack(Items.OAK_PLANKS, 64), false).isEmpty(), "Planks stored");
        test.assertValueEqual(MaterialStacks.units(storage.getStackInSlot(0)), 512, "First stack is filled");
        test.assertValueEqual(MaterialStacks.units(storage.getStackInSlot(1)), 42, "Overflow starts the next stack");
        test.assertTrue(BulkStorage.insert(storage, new ItemStack(Items.STONE_BRICK_SLAB, 2), false).isEmpty(), "Another material stored");
        test.assertTrue(storage.getStackInSlot(2).is(Items.STONE_BRICKS) && storage.getStackInSlot(2).getCount() == 1, "Materials stay apart");

        // Nearly full: only whole pieces of the offered shape are taken, the rest comes back unchanged in shape.
        var full = new ItemStackHandler(1);
        full.setStackInSlot(0, MaterialStacks.withUnits(new ItemStack(Items.OAK_PLANKS), 508));
        ItemStack stairs = new ItemStack(Items.OAK_STAIRS, 2);
        test.assertTrue(BulkStorage.insert(full, stairs, false) == stairs, "A stair does not fit in half a block");
        ItemStack rest = BulkStorage.insert(full, new ItemStack(Items.OAK_SLAB, 3), false);
        test.assertTrue(rest.is(Items.OAK_SLAB) && rest.getCount() == 2 && MaterialStacks.units(rest) == 8, "Two slabs come back");
        test.assertValueEqual(MaterialStacks.units(full.getStackInSlot(0)), 512, "One slab filled the stack");

        // Contents from before: other shapes and a second leftover are gathered into blocks.
        var old = new ItemStackHandler(5);
        old.setStackInSlot(0, new ItemStack(Items.OAK_STAIRS, 5));
        old.setStackInSlot(1, new ItemStack(Items.DIAMOND, 7));
        old.setStackInSlot(2, MaterialStacks.withUnits(new ItemStack(Items.OAK_PLANKS), 12));
        old.setStackInSlot(4, new ItemStack(Items.OAK_SLAB, 64));
        BulkStorage.consolidate(old);
        int units = 0, stacks = 0;
        for (int slot = 0; slot < old.getSlots(); slot++) {
            ItemStack held = old.getStackInSlot(slot);
            if (held.isEmpty() || held.is(Items.DIAMOND)) continue;
            test.assertTrue(held.is(Items.OAK_PLANKS), "Only planks remain, found " + held);
            units += MaterialStacks.units(held); stacks++;
        }
        test.assertValueEqual(units, 30 + 12 + 256, "Gathering keeps every unit");
        test.assertValueEqual(stacks, 1, "Gathered into one stack");
        test.assertTrue(old.getStackInSlot(1).getCount() == 7, "Other items untouched");
        test.succeed();
    }

    /** The same through a real Create vault's item handler, as funnels and packagers reach it. */
    public static void createVault(GameTestHelper test) {
        var block = BuiltInRegistries.BLOCK.get(ResourceLocation.fromNamespaceAndPath("create", "item_vault"));
        BlockPos pos = test.absolutePos(new BlockPos(1, 1, 1));
        test.getLevel().setBlock(pos, block.defaultBlockState(), 3);
        test.runAfterDelay(10, () -> {
            // Stairs put in before this version: gathered when the vault's inventory is next built.
            var entity = test.getLevel().getBlockEntity(pos);
            try {
                ((ItemStackHandler)entity.getClass().getMethod("getInventoryOfBlock").invoke(entity)).setStackInSlot(9, new ItemStack(Items.OAK_STAIRS, 4));
                entity.getClass().getMethod("removeController", boolean.class).invoke(entity, true);
            } catch (ReflectiveOperationException e) { throw new AssertionError(e); }
        });
        test.runAfterDelay(20, () -> {
            IItemHandler vault = test.getLevel().getCapability(Capabilities.ItemHandler.BLOCK, pos, null);
            test.assertTrue(vault != null, "Vault exposes items");
            test.assertTrue(vault.insertItem(3, new ItemStack(Items.OAK_SLAB, 3), false).isEmpty(), "Slabs stored");
            test.assertTrue(vault.insertItem(0, new ItemStack(Items.OAK_STAIRS, 5), false).isEmpty(), "Stairs stored");
            test.assertTrue(vault.insertItem(5, new ItemStack(Items.DIAMOND, 2), false).isEmpty(), "Other items stored as usual");
            int units = 0, stacks = 0;
            for (int slot = 0; slot < vault.getSlots(); slot++) {
                ItemStack held = vault.getStackInSlot(slot);
                if (held.isEmpty() || held.is(Items.DIAMOND)) continue;
                test.assertTrue(held.is(Items.OAK_PLANKS), "Vault holds planks, found " + held);
                units += MaterialStacks.units(held); stacks++;
            }
            test.assertValueEqual(stacks, 1, "One stack of the material");
            test.assertValueEqual(units, 42 + 24, "Every unit kept");
            test.succeed();
        });
    }
}
