package net.blay09.mods.clienttweaks.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.blay09.mods.clienttweaks.ClientTweaksConfig;
import net.minecraft.client.gui.screens.inventory.AbstractRecipeBookScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(AbstractRecipeBookScreen.class)
public class AbstractRecipeBookScreenMixin {

    @ModifyExpressionValue(method = "updateScreenPositions()V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screens/recipebook/RecipeBookComponent;isVisible()Z"))
    private boolean clienttweaks$shouldShiftInventory(boolean visible) {
        return visible && !ClientTweaksConfig.getActive().recipeBook.noRecipeBookShifting;
    }
}
