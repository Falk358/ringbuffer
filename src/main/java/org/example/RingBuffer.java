package org.example;

public class RingBuffer {
    private final int maxSize;
    private int currentSize = 0;

    public RingBuffer(int maxSize) {
        this.maxSize = maxSize;
    }


    public int getMaxSize() {
        return maxSize;
    }
    public int getCurrentSize() {
        return currentSize;
    }
}
