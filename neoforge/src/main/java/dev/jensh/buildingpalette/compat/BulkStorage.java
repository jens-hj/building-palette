package dev.jensh.buildingpalette.compat;

import dev.jensh.buildingpalette.*;
import dev.jensh.buildingpalette.core.Balance;
import dev.jensh.buildingpalette.core.Shape;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.items.IItemHandlerModifiable;

/** Bulk storage holds material, not shapes: whatever shape goes in is kept as full blocks, and every
 * stack of a material is filled before another is started, so a material has one partial stack at most. */
public final class BulkStorage {
    private BulkStorage() {}
    /** Marks an inventory whose inserts go through {@link #insert}. */
    public interface Inventory { void palette$bulk(); }

    /** Inserts into the inventory as a whole. Returns what did not fit in the shape it came in,
     * or null when the stack is not building material and the inventory should handle it itself. */
    public static ItemStack insert(IItemHandlerModifiable inventory, ItemStack stack, boolean simulate) {
        if (!PaletteState.ready || stack.isEmpty()) return null;
        var selection = Materials.get(stack);
        if (selection == null) return null;
        ItemStack block = null;
        for (ItemStack entry : Materials.palette(stack))
            if (Materials.get(entry).shape() == Shape.BLOCK) block = ScrollPayload.reshape(stack, entry, Shape.BLOCK.cost);
        if (block == null || block.isEmpty()) return null;
        long offered = selection.shape() == Shape.BLOCK && MaterialStacks.missing(stack) == 0
            ? (long)stack.getCount() * Shape.BLOCK.cost : MaterialStacks.units(stack);
        // What does not fit goes back in the shape it came in, so only whole pieces of it are taken.
        long room = fill(inventory, block, offered, true);
        long accepted = room >= offered ? offered : room / selection.shape().cost * selection.shape().cost;
        if (accepted <= 0) return stack;
        if (!simulate) fill(inventory, block, accepted, false);
        long left = offered - accepted;
        if (left == 0) return ItemStack.EMPTY;
        ItemStack rest = stack.transmuteCopy(stack.getItem(), 1);
        MaterialStacks.clearRemainder(rest);
        return MaterialStacks.withStoredUnits(rest, (int)left);
    }
    /** Rewrites what an inventory already holds: other shapes and scattered leftovers become blocks. */
    public static void consolidate(IItemHandlerModifiable inventory) {
        if (!PaletteState.ready) return;
        for (int slot = 0; slot < inventory.getSlots(); slot++) {
            ItemStack held = inventory.getStackInSlot(slot);
            if (held.isEmpty()) continue;
            var selection = Materials.get(held);
            if (selection == null || (selection.shape() == Shape.BLOCK && MaterialStacks.missing(held) == 0)) continue;
            inventory.setStackInSlot(slot, ItemStack.EMPTY);
            ItemStack rest = insert(inventory, held, true);
            if (rest != null && rest.isEmpty()) insert(inventory, held, false);
            else inventory.setStackInSlot(slot, held);
        }
    }
    /** Puts up to the given units in as blocks and returns how many were placed (or would be). */
    private static long fill(IItemHandlerModifiable inventory, ItemStack block, long units, boolean simulate) {
        long left = units;
        // Stacks already holding this material first, then empty slots.
        for (int pass = 0; pass < 2 && left > 0; pass++) for (int slot = 0; slot < inventory.getSlots() && left > 0; slot++) {
            ItemStack held = inventory.getStackInSlot(slot);
            int capacity = Math.min(Balance.CAPACITY, Math.min(inventory.getSlotLimit(slot), block.getMaxStackSize()) * Shape.BLOCK.cost);
            int stored;
            if (pass == 0) {
                if (held.getItem() != block.getItem()) continue;
                var existing = Materials.get(held);
                if (existing == null || existing.shape() != Shape.BLOCK || !MaterialStacks.sameMaterial(held, block)) continue;
                stored = MaterialStacks.units(held);
            } else {
                if (!held.isEmpty() || !inventory.isItemValid(slot, block)) continue;
                stored = 0;
            }
            int moved = (int)Math.min(left, capacity - stored);
            if (moved <= 0) continue;
            if (!simulate) inventory.setStackInSlot(slot, MaterialStacks.withUnits(block, stored + moved));
            left -= moved;
        }
        return units - left;
    }
}
