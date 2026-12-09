package io.github.thevoidblock.donthidethetooltip.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.gui.components.inventory.SlotWidget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(SlotWidget.class)
public class HandledScreenMixin {
    @ModifyExpressionValue (
            method = "extractTooltipForNextRenderPass",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/item/ItemStack;isEmpty()Z"
            )
    )
    private boolean dontHideTheTooltip(boolean original) {
        return true;
    }
}
