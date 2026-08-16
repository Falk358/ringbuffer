package org.example;

import java.util.Arrays;

public class RingBuffer {
    private final int maxSize;
    private int currentSize = 0;
    private int writeIndex = 0;
    private int readIndex = 0;
    private double[] memoryArray;

    public RingBuffer(int maxSize) {
        this.maxSize = maxSize;

        this.memoryArray = new double[maxSize];
        Arrays.fill(memoryArray, 0.0);
    }

    /**
     *
     * @param val value to be pushed to ringbuffer
     * @return value just pushed to ringbuffer
     * this ringbuffer will wrap around when full, overwriting the oldest value without throwing an error
     */
    public double push(double val) {
        this.memoryArray[writeIndex] = val;
        this.writeIndex = (this.writeIndex + 1) % maxSize;
        if (this.currentSize < this.maxSize) {
            this.currentSize++;
        }
        return val;
    }

    public double pop() {
        double val = this.memoryArray[readIndex];
        if (this.currentSize == 0 && this.writeIndex == this.readIndex) {
            throw new RingBufferEmptyException("The ring buffer is empty; Cannot be popped.");
        }
        this.readIndex = (this.readIndex + 1)  % this.maxSize;
        if (this.currentSize > 0) {
            this.currentSize--;
        }
        return val;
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
