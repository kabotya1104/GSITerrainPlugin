package com.example.gsiterrain.task;

import org.bukkit.entity.Player;
import com.example.gsiterrain.GSITerrainPlugin;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class GenerationTaskManager {
    private GSITerrainPlugin plugin;
    private Map<UUID, GenerationTask> activeTasks = new HashMap<>();

    public GenerationTaskManager(GSITerrainPlugin plugin) {
        this.plugin = plugin;
    }

    public void addTask(GenerationTask task) {
        UUID playerUUID = task.getPlayer().getUniqueId();
        
        // Cancel previous task if exists
        if (activeTasks.containsKey(playerUUID)) {
            activeTasks.get(playerUUID).cancel();
        }

        activeTasks.put(playerUUID, task);
        task.start();
    }

    public void cancelForPlayer(Player player) {
        UUID uuid = player.getUniqueId();
        if (activeTasks.containsKey(uuid)) {
            activeTasks.get(uuid).cancel();
            activeTasks.remove(uuid);
        }
    }

    public void cancelAll() {
        for (GenerationTask task : activeTasks.values()) {
            task.cancel();
        }
        activeTasks.clear();
    }

    public GenerationTask getTask(Player player) {
        return activeTasks.get(player.getUniqueId());
    }

    public boolean hasActiveTask(Player player) {
        return activeTasks.containsKey(player.getUniqueId());
    }
}
