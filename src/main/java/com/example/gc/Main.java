package com.example.gc;
public class Main {
    public static void main(String[] args) {
        long count = args.length > 0 ? Long.parseLong(args[0]) : 200000L;
        int arraySize = args.length > 1 ? Integer.parseInt(args[1]) : 1024;
        System.out.println("Java GC allocation benchmark");
        System.out.println("Allocations: " + count + ", bytes per array: " + arraySize);
        GcBenchmark.Result r = GcBenchmark.run(count, arraySize);
        System.out.printf("Elapsed time: %.3f ms%n", r.getElapsedMs());
        System.out.println("Approximate used heap before: " + r.getMemoryBefore() + " bytes");
        System.out.println("Approximate used heap after:  " + r.getMemoryAfter() + " bytes");
        System.out.println("Checksum: " + r.getChecksum());
        System.out.println("Use JVM GC log files to measure pause count, total pause time, and maximum pause.");
    }
}