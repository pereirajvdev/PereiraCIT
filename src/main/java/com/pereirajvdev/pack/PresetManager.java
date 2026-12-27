package com.pereirajvdev.pack;

import net.minecraft.resource.ResourceManager;
import com.pereirajvdev.cit.CIT;

import java.util.*;

/** Client-side preset state. Resource reloads rebuild its index and selected CITs. */
public final class PresetManager {
    private PresetManager() {}
    private static Map<String, PresetParser.Preset> presets = Map.of();
    private static String activeName;
    private static long revision;

    public static void load(ResourceManager resources) {
        presets = PresetParser.parse(resources);
    }

    public static Set<String> names() {
        Set<String> names = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
        presets.values().forEach(preset -> names.add(preset.name()));
        return Collections.unmodifiableSet(names);
    }

    public static String resolveName(String name) {
        if (name == null) return null;
        PresetParser.Preset preset = presets.get(name.toLowerCase(Locale.ROOT));
        return preset == null ? null : preset.name();
    }

    public static boolean requestActivation(String name) {
        String resolved = resolveName(name);
        if (resolved == null) return false;
        activeName = resolved;
        revision++;
        return true;
    }

    public static void deactivate() { if (activeName != null) { activeName = null; revision++; } }
    public static String activeName() { return activeName; }
    public static long revision() { return revision; }

    public static List<CIT<?>> activeCits() {
        if (activeName == null) return List.of();
        PresetParser.Preset preset = presets.get(activeName.toLowerCase(Locale.ROOT));
        return preset == null ? List.of() : preset.cits();
    }
}
