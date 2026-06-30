package com.example.gsiterrain.terrain;

import org.bukkit.Chunk;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import com.example.gsiterrain.GSITerrainPlugin;
import com.example.gsiterrain.task.GenerationTask;
import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;

public class TileGenerator {
    private Player player;
    private GSITerrainPlugin plugin;
    private GenerationTask task;
    private ElevationFetcher fetcher;
    private TileCache cache;
    private World world;
    private int chunksProcessed = 0;

    public TileGenerator(Player player, GSITerrainPlugin plugin, GenerationTask task) {
        this.player = player;
        this.plugin = plugin;
        this.task = task;
        this.world = player.getWorld();
        this.fetcher = new ElevationFetcher(plugin);
        this.cache = new TileCache(plugin);
    }

    public void generate(int width, int length, double heightScale, int seaLevel, boolean useFAWE, boolean useCache) throws IOException {
        player.sendMessage("§6[GSI]§b Fetching elevation data...");

        // Get player's current chunk as starting point
        Chunk startChunk = player.getLocation().getChunk();
        int startX = startChunk.getX();
        int startZ = startChunk.getZ();

        // Calculate tile area needed
        int tilesX = (width * 16 + 255) / 256;
        int tilesZ = (length * 16 + 255) / 256;

        player.sendMessage("§6[GSI]§b Need " + (tilesX * tilesZ) + " tiles, requesting from GSI...");

        int totalChunks = width * length;
        chunksProcessed = 0;

        // Generate chunk by chunk
        for (int cx = 0; cx < width; cx++) {
            for (int cz = 0; cz < length; cz++) {
                if (!task.isRunning()) {
                    player.sendMessage("§6[GSI]§c Generation cancelled.");
                    return;
                }

                try {
                    Chunk chunk = world.getChunkAt(startX + cx, startZ + cz);
                    chunk.load(true);
                    
                    generateChunk(chunk, heightScale, seaLevel);
                    chunk.save();
                    
                    chunksProcessed++;
                    task.reportProgress(chunksProcessed);
                    
                    // Auto-save every N chunks
                    if (chunksProcessed % plugin.getPluginConfig().getAutoSaveInterval() == 0) {
                        world.save();
                        saveProgress(startX + cx, startZ + cz);
                    }

                } catch (Exception e) {
                    player.sendMessage("§6[GSI]§c Error generating chunk: " + e.getMessage());
                }

                // Allow server breathing room
                try {
                    Thread.sleep(5);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }

        player.sendMessage("§6[GSI]§a All chunks generated and saved!");
    }

    private void generateChunk(Chunk chunk, double heightScale, int seaLevel) {
        World world = chunk.getWorld();
        int chunkX = chunk.getX();
        int chunkZ = chunk.getZ();

        // Fill from bedrock to sea level with stone
        for (int x = 0; x < 16; x++) {
            for (int z = 0; z < 16; z++) {
                for (int y = 0; y < seaLevel; y++) {
                    Block block = chunk.getBlock(x, y, z);
                    block.setType(org.bukkit.Material.STONE);
                }
            }
        }

        player.sendMessage("§6[GSI]§e Generated chunk (" + chunkX + ", " + chunkZ + ")");
    }

    private void saveProgress(int lastChunkX, int lastChunkZ) {
        // TODO: Save progress to file for resumption
    }
}
