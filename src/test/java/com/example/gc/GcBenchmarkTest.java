package com.example.gc;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
class GcBenchmarkTest {
    @Test void returnsRequestedWorkload() {
        GcBenchmark.Result r = GcBenchmark.run(1000, 128);
        assertEquals(1000, r.getCount());
        assertEquals(128, r.getArraySize());
        assertTrue(r.getElapsedMs() >= 0);
    }
    @Test void rejectsInvalidCount() {
        assertThrows(IllegalArgumentException.class, () -> GcBenchmark.run(0, 128));
    }
    @Test void rejectsInvalidArraySize() {
        assertThrows(IllegalArgumentException.class, () -> GcBenchmark.run(10, 0));
    }
}