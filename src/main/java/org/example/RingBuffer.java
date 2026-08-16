package org.example;

import java.util.Optional;

public class RingBuffer {
    private final int maxSize;
    private int currentSize = 0;
    private int writeIndex = 0;
    private int readIndex = 0;
    private final double[] memoryArray;

    public RingBuffer(int maxSize) {
        this.maxSize = maxSize;

        memoryArray = new double[maxSize];
    }

    /**
     *
     * @param val value to be pushed to ringbuffer
     * @return value just pushed to ringbuffer
     * this ringbuffer will wrap around when full, overwriting the oldest value without throwing an error
     */
    public double push(double val) {
        memoryArray[writeIndex] = val;
        writeIndex = (writeIndex + 1) % maxSize;
        if (currentSize < maxSize) {
            currentSize++;
        }
        return val;
    }

    public Optional<Double> pop() {
        double val = memoryArray[readIndex];
        if (currentSize == 0 && writeIndex == readIndex) {
            return Optional.empty();
        }
        readIndex = (readIndex + 1)  % maxSize;
        if (currentSize > 0) {
            currentSize--;
        }
        return Optional.of(val);
    }

    public double[] getCurrentMemorySnapshot() {
        double[] buf = new double[maxSize];
        System.arraycopy(memoryArray, 0, buf, 0, maxSize);
        return buf;
    }

    public int getMaxSize() {
        return maxSize;
    }

    public int getCurrentSize() {
        return currentSize;
    }
}
