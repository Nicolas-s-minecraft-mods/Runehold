package io.github.nicolasgoyon.runesmith.mixin;

import io.github.nicolasgoyon.runesmith.anvil.AnvilRules;
import net.minecraft.client.gui.screens.inventory.AnvilScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

/**
 * The anvil screen. With the anvil rules of Runesmith, the screen never shows "Too Expensive!": it shows the
 * cost, in red when the player does not have enough levels.
 */
@Mixin(AnvilScreen.class)
// Mixin calls the injected method.
@SuppressWarnings("UnusedMethod")
abstract class AnvilScreenMixin {
    @ModifyConstant(method = "renderLabels", constant = @Constant(intValue = 40))
    private int runesmith$noTooExpensive(int limit) {
        return AnvilRules.isEnabled() ? Integer.MAX_VALUE : limit;
    }
}
