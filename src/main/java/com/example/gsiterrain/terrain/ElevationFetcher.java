package com.example.gsiterrain.terrain;

import com.example.gsiterrain.GSITerrainPlugin;
import java.io.IOException;
import java.net.URL;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;

public class ElevationFetcher {
    private static final String API_BASE = "https://cyberjapandata.gsi.go.jp/xyz/dem_png";
    private GSITerrainPlugin plugin;

    public ElevationFetcher(GSITerrainPlugin plugin) {
        this.plugin = plugin;
    }

    /**
     * Fetch elevation tile from GSI API
     * @param z Zoom level (15 recommended)
     * @param x Tile X coordinate
     * @param y Tile Y coordinate
     * @return BufferedImage containing elevation data
     */
    public BufferedImage fetchTile(int z, int x, int y) throws IOException {
        String url = String.format("%s/%d/%d/%d.png", API_BASE, z, x, y);
        plugin.getLogger().info("Fetching tile: " + url);
        
        return ImageIO.read(new URL(url));
    }

    /**
     * Convert RGB pixel value to elevation (meters)
     * GSI PNG: (R*256 + G) / 0.01 meters
     */
    public double pixelToElevation(int pixel) {
        int r = (pixel >> 16) & 0xFF;
        int g = (pixel >> 8) & 0xFF;
        
        // Handle nodata (240, 240, 240)
        if (r == 240 && g == 240) {
            return 0; // Default to sea level for nodata
        }
        
        return ((r * 256 + g) / 0.01);
    }
}
