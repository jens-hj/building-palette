package dev.jensh.buildingpalette.mixin.neoforge;

import com.simibubi.create.foundation.ICapabilityProvider;
import dev.jensh.buildingpalette.compat.BulkStorage;
import net.neoforged.neoforge.items.IItemHandler;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** A vault of any size exposes one inventory, built by its controller: that is the bulk storage. */
@Pseudo
@Mixin(targets = "com.simibubi.create.content.logistics.vault.ItemVaultBlockEntity", remap = false)
public abstract class CreateVaultMixin {
    @Shadow protected ICapabilityProvider<IItemHandler> itemCapability;
    @Shadow public abstract boolean isController();

    @Inject(method = "initCapability", at = @At("RETURN"), require = 0)
    private void palette$bulkStorage(CallbackInfo ci) {
        var level = ((net.minecraft.world.level.block.entity.BlockEntity)(Object)this).getLevel();
        if (level != null && !level.isClientSide && itemCapability != null && isController() && itemCapability.getCapability() instanceof BulkStorage.Inventory bulk) bulk.palette$bulk();
    }
}
