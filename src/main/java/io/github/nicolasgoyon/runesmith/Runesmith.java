package io.github.nicolasgoyon.runesmith;

import com.mojang.logging.LogUtils;
import io.github.nicolasgoyon.runesmith.anvil.AnvilRules;
import io.github.nicolasgoyon.runesmith.config.LegacyIds;
import io.github.nicolasgoyon.runesmith.config.RunesmithConfig;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.loading.FMLConfig;
import net.neoforged.fml.loading.FMLPaths;
import net.neoforged.neoforge.common.NeoForge;
import org.slf4j.Logger;

/** The Runesmith mod: balance of the enchantments, with an anvil that has no level cap. */
@Mod(Runesmith.MOD_ID)
public final class Runesmith {
    /** The id of the mod. */
    public static final String MOD_ID = "runesmith";
    public static final Logger LOGGER = LogUtils.getLogger();

    public Runesmith(IEventBus modEventBus, ModContainer container) {
        LegacyIds.copyConfigFile(FMLPaths.CONFIGDIR.get(), "server");
        LegacyIds.copyConfigFile(FMLPaths.GAMEDIR.get().resolve(FMLConfig.defaultConfigPath()), "server");
        container.registerConfig(ModConfig.Type.SERVER, RunesmithConfig.SPEC);
        modEventBus.addListener(AnvilRules::onConfigLoad);
        modEventBus.addListener(AnvilRules::onConfigReload);
        // Lowest priority: the anvil recipes of other mods set their output first.
        NeoForge.EVENT_BUS.addListener(EventPriority.LOWEST, AnvilRules::onAnvilUpdate);
        LOGGER.debug("{} {} starts", MOD_ID, container.getModInfo().getVersion());
    }
}
