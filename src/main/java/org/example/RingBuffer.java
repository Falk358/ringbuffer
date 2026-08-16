package org.example;

import java.util.Arrays;

public class RingBuffer {
    private final int maxSize;
    private int currentSize = 0;
    private double[] memoryArray;

    public RingBuffer(int maxSize) {
        this.maxSize = maxSize;

        this.memoryArray = new double[maxSize];
        Arrays.fill(memoryArray, 0.0);
    }


    public double[] getCurrentMemorySnapshot() {
        double[] buf = new double[maxSize];
        System.arraycopy(memoryArray, 0, buf, 0, maxSize);
        return buf;
    }
    public void push(double val) {
        this.currentSize += 1;
    }
    public int getMaxSize() {
        return maxSize;
    }
    public int getCurrentSize() {
        return currentSize;
    }
}
