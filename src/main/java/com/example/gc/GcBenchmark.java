package com.example.gc;

public class GcBenchmark {
    public static Result run(long count, int arraySize) {
        if (count < 1) throw new IllegalArgumentException("count must be positive");
        if (arraySize < 1 || arraySize > 10000000) throw new IllegalArgumentException("arraySize must be between 1 and 10000000");
        long checksum = 0L;
        long before = usedMemory();
        long start = System.nanoTime();
        for (long i = 0; i < count; i++) {
            byte[] temporary = new byte[arraySize];
            temporary[0] = (byte)i;
            temporary[arraySize - 1] = (byte)(i >>> 8);
            checksum += temporary[0] + temporary[arraySize - 1];
        }
        double elapsedMs = (System.nanoTime() - start) / 1_000_000.0;
        long after = usedMemory();
        return new Result(count, arraySize, elapsedMs, before, after, checksum);
    }
    private static long usedMemory() {
        Runtime r = Runtime.getRuntime();
        return r.totalMemory() - r.freeMemory();
    }
    public static class Result {
        private final long count; private final int arraySize; private final double elapsedMs;
        private final long memoryBefore, memoryAfter, checksum;
        Result(long count, int arraySize, double elapsedMs, long memoryBefore, long memoryAfter, long checksum) {
            this.count=count; this.arraySize=arraySize; this.elapsedMs=elapsedMs;
            this.memoryBefore=memoryBefore; this.memoryAfter=memoryAfter; this.checksum=checksum;
        }
        public long getCount(){return count;} public int getArraySize(){return arraySize;}
        public double getElapsedMs(){return elapsedMs;} public long getMemoryBefore(){return memoryBefore;}
        public long getMemoryAfter(){return memoryAfter;} public long getChecksum(){return checksum;}
    }
}