package com.pereirajvdev.pack;

import net.minecraft.resource.Resource;
import net.minecraft.resource.ResourceManager;
import net.minecraft.resource.ResourceType;
import net.minecraft.resource.InputSupplier;
import net.minecraft.util.Identifier;
import com.pereirajvdev.PereiraCIT;
import com.pereirajvdev.cit.CIT;
import com.pereirajvdev.cit.CITParsingException;
import com.pereirajvdev.pack.format.*;

import java.io.InputStream;
import java.util.*;

/** Discovers preset manifests and parses their referenced CIT properties once per resource reload. */
public final class PresetParser {
    private PresetParser() {}

    public record Preset(String name, List<CIT<?>> cits) {}
    public record Manifest(String name, String properties) {}

    public static Manifest parseManifest(String packName, Identifier identifier, InputStream input) throws Exception {
        String path = identifier.getPath();
        Identifier propertiesIdentifier = path.endsWith(".preset")
                ? Identifier.of(identifier.getNamespace(), path.substring(0, path.length() - ".preset".length()) + ".properties")
                : identifier;
        PropertyGroup group = PropertyGroup.tryParseGroup(packName, propertiesIdentifier, input);
        if (group == null) return null;
        String name = value(group, "preset");
        String properties = value(group, "properties");
        return name == null || name.isBlank() || properties == null || properties.isBlank() ? null : new Manifest(name, properties);
    }

    public static Map<String, Preset> parse(ResourceManager manager) {
        Map<String, List<CIT<?>>> collected = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
        for (String root : PackParser.ROOTS) {
            for (Map.Entry<Identifier, Resource> entry : manager.findResources(root + "/cit", id -> id.getPath().endsWith(".preset")).entrySet()) {
                Identifier manifestId = entry.getKey();
                String packName = entry.getValue().getPack().getId();
                try (InputStream stream = entry.getValue().getInputStream()) {
                    Manifest manifest = parseManifest(packName, manifestId, stream);
                    if (manifest == null) {
                        PereiraCIT.logWarnLoading("Invalid preset manifest " + manifestId + " from " + packName);
                        continue;
                    }
                    String name = manifest.name();
                    Identifier propertiesId = resolveReference(manifestId, manifest.properties());
                    if (propertiesId == null) {
                        PereiraCIT.logWarnLoading("Invalid properties reference in preset " + manifestId + ": " + manifest.properties());
                        continue;
                    }
                    InputSupplier<InputStream> propertiesSupplier = entry.getValue().getPack().open(ResourceType.CLIENT_RESOURCES, propertiesId);
                    if (propertiesSupplier == null) {
                        PereiraCIT.logWarnLoading("Missing properties " + propertiesId + " referenced by " + manifestId);
                        continue;
                    }
                    try (InputStream propertiesStream = propertiesSupplier.get()) {
                        PropertyGroup source = PropertyGroup.tryParseGroup(packName, propertiesId, propertiesStream);
                        if (source == null || source.get("citresewn", "matchItems", "items").isEmpty()) {
                            PereiraCIT.logWarnLoading("Preset CIT requires matchItems: " + propertiesId);
                            continue;
                        }
                        PropertyGroup filtered = filterProperties(source);
                        try {
                            CIT<?> cit = PackParser.parseCIT(filtered, manager);
                            collected.computeIfAbsent(name, ignored -> new ArrayList<>()).add(new CIT<>(cit.propertiesIdentifier, cit.packName, cit.type, cit.conditions, 1, cit.fallback, true));
                        } catch (CITParsingException e) {
                            PereiraCIT.logWarnLoading(e.getMessage());
                        }
                    }
                } catch (Exception e) {
                    PereiraCIT.logWarnLoading("Could not load preset manifest " + manifestId + " from " + packName + ": " + e.getMessage());
                }
            }
        }
        Map<String, Preset> result = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
        collected.forEach((name, cits) -> result.put(name.toLowerCase(Locale.ROOT), new Preset(name, List.copyOf(cits))));
        return result;
    }

    private static String value(PropertyGroup group, String key) {
        PropertyValue value = group.getLastWithoutMetadata("citresewn", key);
        return value == null ? null : value.value().trim();
    }

    public static Identifier resolveReference(Identifier manifest, String reference) {
        String path = reference.replace('\\', '/');
        if (path.startsWith("/") || path.contains(":") || path.split("/").length == 0) return null;
        String parent = manifest.getPath().substring(0, manifest.getPath().lastIndexOf('/') + 1);
        Deque<String> parts = new ArrayDeque<>(Arrays.asList((parent + path).split("/")));
        Deque<String> normalized = new ArrayDeque<>();
        for (String part : parts) {
            if (part.isEmpty() || part.equals(".")) continue;
            if (part.equals("..")) { if (normalized.isEmpty()) return null; normalized.removeLast(); }
            else normalized.addLast(part);
        }
        String resolved = String.join("/", normalized);
        if (!resolved.endsWith(".properties")) resolved += ".properties";
        return Identifier.tryParse(manifest.getNamespace() + ":" + resolved);
    }

    public static PropertyGroup filterProperties(PropertyGroup source) {
        PropertyGroup copy = new PropertyGroup(source.packName, source.identifier) {
            @Override public String getExtension() { return ".properties"; }
            @Override public PropertyGroup load(String packName, Identifier identifier, InputStream is) { return this; }
        };
        source.properties.forEach((key, values) -> {
            boolean allowed = key.namespace().equals("citresewn") && Set.of("matchItems", "items", "texture", "tile").contains(key.path());
            if (allowed) copy.properties.put(key, new LinkedHashSet<>(values));
        });
        return copy;
    }
}
