package com.pereirajvdev.defaults.config;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.NoticeScreen;
import net.minecraft.text.Text;

public class PereiraCITDefaultsModMenu implements ModMenuApi {
    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        if (FabricLoader.getInstance().isModLoaded("cloth-config2"))
            return new ClothConfigOpenImpl().getModConfigScreenFactory();

        return parent -> new NoticeScreen(() -> MinecraftClient.getInstance().setScreen(parent), Text.of("PereiraCIT: Defaults"), Text.of("PereiraCIT requires Cloth Config to be able to show the config."));
    }

    private static class ClothConfigOpenImpl implements ModMenuApi {
        @Override
        public ConfigScreenFactory<?> getModConfigScreenFactory() {
            return PereiraCITDefaultsConfigScreenFactory::create;
        }
    }
}
