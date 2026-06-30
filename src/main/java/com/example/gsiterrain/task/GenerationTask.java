package com.example.gsiterrain.task;

import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitTask;
import com.example.gsiterrain.GSITerrainPlugin;
import com.example.gsiterrain.terrain.TileGenerator;
import com.example.gsiterrain.util.ProgressTracker;

public class GenerationTask {
    private Player player;
    private GSITerrainPlugin plugin;
    private int width = 16;
    private int length = 16;
    private double heightScale = 1.0;
    private int seaLevel = 64;
    private boolean useFAWE = true;
    private boolean useCache = true;
    private BukkitTask task;
    private boolean running = false;
    private ProgressTracker progress;
    private TileGenerator generator;

    public GenerationTask(Player player, GSITerrainPlugin plugin) {
        this.player = player;
        this.plugin = plugin;
    }

    public void setGenerationArea(int width, int length) {
        this.width = width;
        this.length = length;
    }

    public void start() {
        if (running) return;
        
        running = true;
        long totalChunks = (long) width * length;
        progress = new ProgressTracker(totalChunks);
        generator = new TileGenerator(player, plugin, this);
        
        player.sendMessage("§6[GSI]§a Generation started! Chunks: " + totalChunks);
        player.sendMessage("§6[GSI]§e Use /gsi cancel to stop.");

        task = plugin.getServer().getScheduler().runTaskAsynchronously(plugin, () -> {
            try {
                generator.generate(width, length, heightScale, seaLevel, useFAWE, useCache);
                player.sendMessage("§6[GSI]§a Generation completed!");
            } catch (Exception e) {
                player.sendMessage("§6[GSI]§c Error: " + e.getMessage());
                plugin.getLogger().severe("Generation error: " + e.getMessage());
                e.printStackTrace();
            } finally {
                running = false;
            }
        });
    }

    public void cancel() {
        if (task != null && !task.isCancelled()) {
            task.cancel();
        }
        running = false;
        player.sendMessage("§6[GSI]§c Generation cancelled.");
    }

    public void reportProgress(int chunksProcessed) {
        progress.update(chunksProcessed);
        int percent = (int) ((chunksProcessed * 100L) / (width * length));
        
        if (percent % 10 == 0) {
            player.sendMessage("§6[GSI]§e Progress: " + percent + "% (" + chunksProcessed + "/" + (width * length) + ")");
            player.sendMessage("§6[GSI]§b Speed: " + progress.getChunksPerSecond() + " chunks/sec | ETA: " + progress.getETA() + "s");
        }
    }

    public Player getPlayer() {
        return player;
    }

    public boolean isRunning() {
        return running;
    }
}
