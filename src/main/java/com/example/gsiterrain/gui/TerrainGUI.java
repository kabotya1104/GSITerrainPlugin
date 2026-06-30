package com.example.gsiterrain.gui;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import com.example.gsiterrain.GSITerrainPlugin;
import java.util.Arrays;

public class TerrainGUI {
    private Player player;
    private GSITerrainPlugin plugin;
    private int width = 16;
    private int length = 16;
    private double heightScale = 1.0;
    private int seaLevel = 64;
    private boolean useFAWE = true;
    private boolean useCache = true;

    public TerrainGUI(Player player, GSITerrainPlugin plugin) {
        this.player = player;
        this.plugin = plugin;
        loadDefaults();
    }

    private void loadDefaults() {
        this.width = plugin.getPluginConfig().getDefaultWidth();
        this.length = plugin.getPluginConfig().getDefaultLength();
        this.heightScale = plugin.getPluginConfig().getHeightScale();
        this.seaLevel = plugin.getPluginConfig().getSeaLevel();
        this.useFAWE = plugin.getPluginConfig().usesFAWE();
        this.useCache = plugin.getPluginConfig().isCacheEnabled();
    }

    public void open() {
        Inventory inv = Bukkit.createInventory(null, 27, "§6GSI Terrain Config");

        // Width setter
        inv.setItem(10, createItem(Material.IRON_INGOT, "§aWidth: " + width, "Click to change"));
        inv.setItem(11, createItem(Material.GREEN_CONCRETE, "§a+1", ""));
        inv.setItem(9, createItem(Material.RED_CONCRETE, "§c-1", ""));

        // Length setter
        inv.setItem(13, createItem(Material.IRON_INGOT, "§aLength: " + length, "Click to change"));
        inv.setItem(14, createItem(Material.GREEN_CONCRETE, "§a+1", ""));
        inv.setItem(12, createItem(Material.RED_CONCRETE, "§c-1", ""));

        // Height Scale
        inv.setItem(16, createItem(Material.DIAMOND, "§bHeight Scale: " + heightScale, "Adjust real-world height"));

        // Sea Level
        inv.setItem(17, createItem(Material.WATER_BUCKET, "§bSea Level: Y=" + seaLevel, "Reference height"));

        // Settings
        Material faweIcon = useFAWE ? Material.LIME_CONCRETE : Material.RED_CONCRETE;
        inv.setItem(19, createItem(faweIcon, "§eFAWE: " + (useFAWE ? "§aON" : "§cOFF"), "Toggle fast placement"));

        Material cacheIcon = useCache ? Material.LIME_CONCRETE : Material.RED_CONCRETE;
        inv.setItem(20, createItem(cacheIcon, "§eCache: " + (useCache ? "§aON" : "§cOFF"), "Toggle tile caching"));

        // Estimated load
        long chunks = (long) width * length;
        inv.setItem(22, createItem(Material.CHEST, "§cEstimate: " + chunks + " chunks", "Approx load"));

        // Generate button
        inv.setItem(25, createItem(Material.EMERALD_BLOCK, "§a§lGENERATE", "Start terrain generation"));

        // Close/Cancel
        inv.setItem(26, createItem(Material.BARRIER, "§cClose", "Close this GUI"));

        player.openInventory(inv);
    }

    private ItemStack createItem(Material material, String displayName, String... lore) {
        ItemStack item = new ItemStack(material);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.setDisplayName(displayName);
            if (lore.length > 0) {
                meta.setLore(Arrays.asList(lore));
            }
            item.setItemMeta(meta);
        }
        return item;
    }

    public int getWidth() {
        return width;
    }

    public int getLength() {
        return length;
    }

    public double getHeightScale() {
        return heightScale;
    }

    public int getSeaLevel() {
        return seaLevel;
    }

    public boolean usesFAWE() {
        return useFAWE;
    }

    public boolean usesCache() {
        return useCache;
    }
}
