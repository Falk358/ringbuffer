package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class TestRingBuffer  {
    @Test
    public void testRingBufferInit() {
        int maxSize = 128;
        RingBuffer ringBuffer = new RingBuffer(maxSize);

        assertEquals(0, ringBuffer.getCurrentSize());
        assertEquals(maxSize, ringBuffer.getMaxSize());
    }
}
