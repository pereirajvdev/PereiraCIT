package com.pereirajvdev.config;

import net.minecraft.util.Identifier;
import com.pereirajvdev.mixin.broken_paths.*;

/**
 * Broken paths are resourcepack file paths that do not follow {@link Identifier}'s specifications.<br>
 * When enabled in config, CIT Reborn will forcibly allow broken paths to load.<br>
 * If not enabled, broken paths has no effect on the game.
 * @see PereiraCITConfig#broken_paths
 * @see PereiraCITMixinConfiguration#broken_paths
 * @see ReloadableResourceManagerImplMixin
 * @see IdentifierMixin
 * @see AbstractFileResourcePackMixin
 */
public class BrokenPaths {
    /**
     * When enabled, {@link Identifier}s will not check for their path's validity.
     * @see ReloadableResourceManagerImplMixin
     * @see IdentifierMixin
     */
    public static boolean processingBrokenPaths = false;
}
