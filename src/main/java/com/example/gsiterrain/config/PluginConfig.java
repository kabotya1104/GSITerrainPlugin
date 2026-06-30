package com.example.gsiterrain.config;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.Plugin;
import java.io.File;

public class PluginConfig {
    private Plugin plugin;
    private FileConfiguration config;

    public PluginConfig(Plugin plugin) {
        this.plugin = plugin;
        reload();
    }

    public void reload() {
        if (!new File(plugin.getDataFolder(), "config.yml").exists()) {
            plugin.saveResource("config.yml", false);
        }
        this.config = plugin.getConfig();
    }

    public int getDefaultWidth() {
        return config.getInt("generation.default-width", 16);
    }

    public int getDefaultLength() {
        return config.getInt("generation.default-length", 16);
    }

    public int getZoomLevel() {
        return config.getInt("generation.zoom-level", 15);
    }

    public double getHeightScale() {
        return config.getDouble("generation.height-scale", 1.0);
    }

    public int getSeaLevel() {
        return config.getInt("generation.sea-level", 64);
    }

    public int getAutoSaveInterval() {
        return config.getInt("generation.auto-save-interval", 10);
    }

    public boolean usesFAWE() {
        return config.getBoolean("generation.use-fawe", true);
    }

    public boolean isCacheEnabled() {
        return config.getBoolean("generation.enable-cache", true);
    }

    public int getMaxCacheSize() {
        return config.getInt("generation.max-cache-size", 20);
    }

    public double getTargetTPS() {
        return config.getDouble("performance.target-tps", 18.0);
    }

    public int getTPSCheckInterval() {
        return config.getInt("performance.tps-check-interval", 20);
    }

    public int getBlocksPerTick() {
        return config.getInt("performance.blocks-per-tick", 10000);
    }

    public File getSaveDirectory() {
        return new File(plugin.getDataFolder(), "saves");
    }

    public File getCacheDirectory() {
        return new File(plugin.getDataFolder(), "cache");
    }

    public String getMessage(String key) {
        return config.getString("messages." + key, "[Message not found]");
    }
}
