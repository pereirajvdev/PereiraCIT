package com.pereirajvdev.mixin;

import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.screen.NoticeScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import com.pereirajvdev.PereiraCITCommand;
import com.pereirajvdev.config.PereiraCITConfigScreenFactory;

import static com.pereirajvdev.PereiraCITCommand.openConfig;

/**
 * Opens the config screen when running the "/citreborn config" command.
 * @see PereiraCITCommand#openConfig
 */
@Mixin(ChatScreen.class)
public class ChatScreenMixin {
    /**
     * If {@link PereiraCITCommand#openConfig} is true, changes the screen that's opened when the chat is closed to the config screen.
     * @see PereiraCITCommand#openConfig
     */
    @ModifyArg(method = "keyPressed", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/MinecraftClient;setScreen(Lnet/minecraft/client/gui/screen/Screen;)V"))
    public Screen PereiraCIT$redirectConfigScreen(Screen original) {
        if (openConfig) {
            openConfig = false;
            return FabricLoader.getInstance().isModLoaded("cloth-config2") ?
                    PereiraCITConfigScreenFactory.create(null) :
                    new NoticeScreen(() -> MinecraftClient.getInstance().setScreen(null), Text.of("PereiraCIT"), Text.of("PereiraCIT requires Cloth Config to be able to show the config."));
        }

        return original;
    }
}
