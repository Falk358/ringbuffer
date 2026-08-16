package org.example;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;


public class TestRingBuffer  {
    private int maxSize;
    private RingBuffer ringBuffer;

    @BeforeEach
    public void setUp() {
        maxSize = 128;
        ringBuffer = new RingBuffer(maxSize);
    }

    @AfterEach
    public void tearDown() {
        ringBuffer = null;
    }

    @Test
    public void testRingBufferInit() {

        assertEquals(0, ringBuffer.getCurrentSize());
        assertEquals(maxSize, ringBuffer.getMaxSize());
    }

    @Test
    public void testRingBufferInitFilledWithZeroes() {
        double[] expectedArray = new double[maxSize];
        Arrays.fill(expectedArray, 0.0);
        double[] ringBufferSnapshot = ringBuffer.getCurrentMemorySnapshot();

        assertEquals(maxSize, expectedArray.length);
        assertEquals(0, Arrays.compare(ringBufferSnapshot, expectedArray));
    }

    @Test
    public void testRingBufferPushSuccess() {
        double valToBePushed = 1.0;
        double res = ringBuffer.push(valToBePushed);
        double[] expectedArray = new double[maxSize];
        expectedArray[0] = valToBePushed;

        assertEquals(valToBePushed, res);
        assertArrayEquals(expectedArray, ringBuffer.getCurrentMemorySnapshot());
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
        assertArrayEquals(expectedArrayBeforeWrapAround, ringBuffer.getCurrentMemorySnapshot());
        assertEquals(maxSize, ringBuffer.getCurrentSize());

        double[] expectedArrayAfterWrapAround = new double[maxSize];
        Arrays.fill(expectedArrayAfterWrapAround, 100.0);
        double valWhichShouldWrapAround = 1.0;
        expectedArrayAfterWrapAround[0] = valWhichShouldWrapAround;
        ringBuffer.push(valWhichShouldWrapAround);
        assertEquals(maxSize, ringBuffer.getCurrentSize());
        assertArrayEquals(expectedArrayAfterWrapAround, ringBuffer.getCurrentMemorySnapshot());
    }

    @Test
    public void testRingBufferPopSuccess() {
        double valToBePopped = 1.0;
        ringBuffer.push(valToBePopped);
        ringBuffer.push(2.0);
        ringBuffer.push(3.0);
        assertEquals(3, ringBuffer.getCurrentSize());

        double[] expectedArrayBeforePop = new double[maxSize];
        Arrays.fill(expectedArrayBeforePop, 0.0);
        expectedArrayBeforePop[0] = valToBePopped;
        expectedArrayBeforePop[1] = 2.0;
        expectedArrayBeforePop[2] = 3.0;
        assertArrayEquals(expectedArrayBeforePop, ringBuffer.getCurrentMemorySnapshot());

        Optional<Double> poppedValue = ringBuffer.pop();
        assertEquals(2, ringBuffer.getCurrentSize());
        //noinspection OptionalGetWithoutIsPresent
        assertEquals(valToBePopped, poppedValue.get());
    }

    @Test()
    public void testRingBufferPopFailWhenEmpty() {
        Optional<Double> poppedValue = ringBuffer.pop();

        assertFalse(poppedValue.isPresent());
    }


}
