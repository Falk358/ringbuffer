package org.example;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;


public class TestRingBuffer  {
    @Test
    public void testRingBufferInit() {
        int maxSize = 128;
        RingBuffer ringBuffer = new RingBuffer(maxSize);

        assertEquals(0, ringBuffer.getCurrentSize());
        assertEquals(maxSize, ringBuffer.getMaxSize());
    }

    @Test
    public void testRingBufferInitFilledWithZeroes() {
        int maxSize = 128;
        RingBuffer ringBuffer = new RingBuffer(maxSize);
        double[] expectedArray = new double[maxSize];
        Arrays.fill(expectedArray, 0.0);
        double[] ringBufferSnapshot = ringBuffer.getCurrentMemorySnapshot();

        assertEquals(maxSize, expectedArray.length);
        assertEquals(0, Arrays.compare(ringBufferSnapshot, expectedArray));
    }

    @Test
    public void testRingBufferPushSuccess() {
        int maxSize = 128;
        RingBuffer ringBuffer = new RingBuffer(maxSize);
        double valToBePushed = 1.0;
        double res = ringBuffer.push(valToBePushed);
        double[] expectedArray = new double[maxSize];
        expectedArray[0] = valToBePushed;

        assertEquals(valToBePushed, res);
        assertEquals(0,  Arrays.compare(ringBuffer.getCurrentMemorySnapshot(), expectedArray));
        assertEquals(1, ringBuffer.getCurrentSize());
    }

    @Test
    public void testRingBufferWrapsAroundWhenFull() {
        int maxSize = 3;
        RingBuffer ringBuffer = new RingBuffer(maxSize);
        double[] expectedArrayBeforeWrapAround = new double[maxSize];
        Arrays.fill(expectedArrayBeforeWrapAround, 100.0);
        for (double val : expectedArrayBeforeWrapAround) {
            ringBuffer.push(val);
        }
        assertEquals(0, Arrays.compare(ringBuffer.getCurrentMemorySnapshot(), expectedArrayBeforeWrapAround));
        assertEquals(maxSize, ringBuffer.getCurrentSize());

        double[] expectedArrayAfterWrapAround = new double[maxSize];
        Arrays.fill(expectedArrayAfterWrapAround, 100.0);
        double valWhichShouldWrapAround = 1.0;
        expectedArrayAfterWrapAround[0] = valWhichShouldWrapAround;
        ringBuffer.push(valWhichShouldWrapAround);
        assertEquals(maxSize, ringBuffer.getCurrentSize());
        assertEquals(0, Arrays.compare(expectedArrayAfterWrapAround, ringBuffer.getCurrentMemorySnapshot()));
    }



}
