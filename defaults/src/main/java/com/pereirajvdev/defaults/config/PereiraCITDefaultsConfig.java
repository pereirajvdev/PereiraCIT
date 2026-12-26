package com.pereirajvdev.defaults.config;

import com.google.gson.Gson;
import com.google.gson.stream.JsonWriter;
import org.apache.commons.io.IOUtils;
import com.pereirajvdev.PereiraCIT;

import java.io.*;

public class PereiraCITDefaultsConfig {
    public float type_enchantment_scroll_multiplier = 1f;

    private static final File FILE = new File("config/citreborn-defaults.json");

    public static final PereiraCITDefaultsConfig INSTANCE = read();

    public static PereiraCITDefaultsConfig read() {
        if (!FILE.exists())
            return new PereiraCITDefaultsConfig().write();

        Reader reader = null;
        try {
            return new Gson().fromJson(reader = new FileReader(FILE), PereiraCITDefaultsConfig.class);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        } finally {
            IOUtils.closeQuietly(reader);
        }
    }

    public PereiraCITDefaultsConfig write() {
        Gson gson = new Gson();
        JsonWriter writer = null;
        try {
            FILE.getParentFile().mkdirs();
            writer = gson.newJsonWriter(new FileWriter(FILE));
            writer.setIndent("    ");

            gson.toJson(gson.toJsonTree(this, PereiraCITDefaultsConfig.class), writer);
        } catch (Exception e) {
            PereiraCIT.LOG.error("Couldn't save defaults config");
            e.printStackTrace();
            throw new RuntimeException(e);
        } finally {
            IOUtils.closeQuietly(writer);
        }
        return this;
    }
}
