package com.example.gsiterrain.util;

public class ProgressTracker {
    private long totalChunks;
    private long startTime;
    private int lastChunksProcessed = 0;
    private long lastUpdateTime;

    public ProgressTracker(long totalChunks) {
        this.totalChunks = totalChunks;
        this.startTime = System.currentTimeMillis();
        this.lastUpdateTime = startTime;
    }

    public void update(int chunksProcessed) {
        this.lastChunksProcessed = chunksProcessed;
    }

    public double getProgress() {
        return (double) lastChunksProcessed / totalChunks * 100;
    }

    public double getChunksPerSecond() {
        long elapsedMs = System.currentTimeMillis() - startTime;
        if (elapsedMs == 0) return 0;
        return (lastChunksProcessed * 1000.0) / elapsedMs;
    }

    public long getETA() {
        if (lastChunksProcessed == 0) return -1;
        double chunksPerSec = getChunksPerSecond();
        if (chunksPerSec == 0) return -1;
        long remainingChunks = totalChunks - lastChunksProcessed;
        return Math.round(remainingChunks / chunksPerSec);
    }

    public long getElapsedSeconds() {
        return (System.currentTimeMillis() - startTime) / 1000;
    }
}
