package com.example.gsiterrain.terrain;

import com.example.gsiterrain.GSITerrainPlugin;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;

public class TileCache {
    private GSITerrainPlugin plugin;
    private LinkedHashMap<String, BufferedImage> cache;
    private int maxSize;

    public TileCache(GSITerrainPlugin plugin) {
        this.plugin = plugin;
        this.maxSize = plugin.getPluginConfig().getMaxCacheSize();
        this.cache = new LinkedHashMap<String, BufferedImage>(maxSize, 0.75f, true) {
            @Override
            protected boolean removeEldestEntry(Map.Entry eldest) {
                return size() > maxSize;
            }
        };
    }

    public String getCacheKey(int z, int x, int y) {
        return z + "-" + x + "-" + y;
    }

    public BufferedImage get(int z, int x, int y) {
        return cache.get(getCacheKey(z, x, y));
    }

    public void put(int z, int x, int y, BufferedImage image) {
        cache.put(getCacheKey(z, x, y), image);
    }

    public boolean contains(int z, int x, int y) {
        return cache.containsKey(getCacheKey(z, x, y));
    }

    public void clear() {
        cache.clear();
    }

    public int getCacheSize() {
        return cache.size();
    }
}
