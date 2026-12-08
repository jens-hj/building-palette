package dev.jensh.buildingpalette.mixin.neoforge;

import dev.jensh.buildingpalette.compat.BulkStorage;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.items.IItemHandlerModifiable;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Create wraps many inventories this way; only the ones marked as bulk storage are changed.
 * Writing through the wrapper keeps its version counter, which packagers watch, in step. */
@Pseudo
@Mixin(targets = "com.simibubi.create.foundation.blockEntity.behaviour.inventory.VersionedInventoryWrapper", remap = false)
public abstract class CreateVersionedInventoryMixin implements BulkStorage.Inventory {
    @Unique private boolean palette$bulk;
    @Override public void palette$bulk() {
        if (palette$bulk) return;
        palette$bulk = true;
        BulkStorage.consolidate((IItemHandlerModifiable)(Object)this);
    }

    @Inject(method = "insertItem", at = @At("HEAD"), cancellable = true, require = 0)
    private void palette$wholeBlocks(int slot, ItemStack stack, boolean simulate, CallbackInfoReturnable<ItemStack> cir) {
        if (!palette$bulk) return;
        ItemStack rest = BulkStorage.insert((IItemHandlerModifiable)(Object)this, stack, simulate);
        if (rest != null) cir.setReturnValue(rest);
    }
}
