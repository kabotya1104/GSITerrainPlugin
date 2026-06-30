package com.example.gsiterrain;

import org.bukkit.plugin.java.JavaPlugin;
import com.example.gsiterrain.command.GSICommand;
import com.example.gsiterrain.config.PluginConfig;
import com.example.gsiterrain.task.GenerationTaskManager;

public class GSITerrainPlugin extends JavaPlugin {

    private static GSITerrainPlugin instance;
    private PluginConfig config;
    private GenerationTaskManager taskManager;

    @Override
    public void onEnable() {
        instance = this;
        
        // Initialize config
        this.config = new PluginConfig(this);
        
        // Create directories
        getDataFolder().mkdirs();
        new java.io.File(getDataFolder(), "saves").mkdirs();
        new java.io.File(getDataFolder(), "cache").mkdirs();
        
        // Initialize task manager
        this.taskManager = new GenerationTaskManager(this);
        
        // Register commands
        getCommand("gsi").setExecutor(new GSICommand(this));
        
        getLogger().info("GSI Terrain Plugin enabled!");
    }

    @Override
    public void onDisable() {
        if (taskManager != null) {
            taskManager.cancelAll();
        }
        getLogger().info("GSI Terrain Plugin disabled!");
    }

    public static GSITerrainPlugin getInstance() {
        return instance;
    }

    public PluginConfig getPluginConfig() {
        return config;
    }

    public GenerationTaskManager getTaskManager() {
        return taskManager;
    }
}
