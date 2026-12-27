package com.pereirajvdev.defaults;

import net.minecraft.util.Identifier;
import org.junit.jupiter.api.Test;
import com.pereirajvdev.cit.CIT;
import com.pereirajvdev.cit.CITType;
import com.pereirajvdev.pack.PresetParser;
import com.pereirajvdev.pack.format.PropertyGroup;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PresetParserTest {
    private static PropertyGroup group(String id, String contents) throws Exception {
        return PropertyGroup.tryParseGroup("pack", Identifier.of("test", id),
                new ByteArrayInputStream(contents.getBytes(StandardCharsets.UTF_8)));
    }

    @Test
    void readsValidManifestAndRejectsMissingFields() throws Exception {
        var valid = PresetParser.parseManifest("pack", Identifier.of("test", "cit/scythe.preset"),
                new ByteArrayInputStream("preset=Foice\nproperties=foice.properties\n".getBytes(StandardCharsets.UTF_8)));
        assertNotNull(valid);
        assertEquals("Foice", valid.name());
        assertEquals("foice.properties", valid.properties());
        assertNull(PresetParser.parseManifest("pack", Identifier.of("test", "cit/bad.preset"),
                new ByteArrayInputStream("preset=Broken\n".getBytes(StandardCharsets.UTF_8))));
    }

    @Test
    void resolvesRelativeReferencesWithoutEscapingNamespaceRoot() {
        Identifier manifest = Identifier.of("test", "citresewn/cit/weapons/foice.preset");
        assertEquals(Identifier.of("test", "citresewn/cit/weapons/foice.properties"),
                PresetParser.resolveReference(manifest, "foice.properties"));
        assertEquals(Identifier.of("test", "citresewn/cit/shared/foice.properties"),
                PresetParser.resolveReference(manifest, "../shared/foice.properties"));
        assertNull(PresetParser.resolveReference(manifest, "../../../../outside.properties"));
        assertNull(PresetParser.resolveReference(manifest, "other:foice.properties"));
    }

    @Test
    void onlyMatchItemsAndTexturePropertiesSurvivePresetFiltering() throws Exception {
        PropertyGroup source = group("cit/foice.properties", """
                type=item
                matchItems=netherite_sword
                texture=foice.png
                name=ipattern:*foice*
                enchantments=minecraft:sharpness
                nbt.display.Name=ipattern:*foice*
                damage=1-20
                hand=main
                stackSize=1
                weight=100
                """);
        PropertyGroup filtered = PresetParser.filterProperties(source);
        assertEquals(1, filtered.get("citresewn", "matchItems").size());
        assertEquals("netherite_sword", filtered.getLastWithoutMetadata("citresewn", "matchItems").value());
        assertEquals("foice.png", filtered.getLastWithoutMetadata("citresewn", "texture").value());
        for (String ignored : List.of("name", "enchantments", "nbt", "damage", "hand", "stackSize", "weight"))
            assertTrue(filtered.get("citresewn", ignored).isEmpty(), ignored + " should not survive preset filtering");
    }

    @Test
    void presetWeightIsOneAndOrdinaryCitDefaultsToConventionalMode() {
        CITType type = new CITType() {
            @Override public java.util.Set<com.pereirajvdev.pack.format.PropertyKey> typeProperties() { return java.util.Set.of(); }
            @Override public void load(List<com.pereirajvdev.cit.CITCondition> conditions, PropertyGroup properties, net.minecraft.resource.ResourceManager manager) {}
        };
        Identifier id = Identifier.of("test", "cit/foice.properties");
        CIT<?> normal = new CIT<>(id, "pack", type, new com.pereirajvdev.cit.CITCondition[0], 100, null);
        CIT<?> preset = new CIT<>(id, "pack", type, new com.pereirajvdev.cit.CITCondition[0], 1, null, true);
        assertFalse(normal.preset);
        assertTrue(preset.preset);
        assertEquals(1, preset.weight);
    }
}
