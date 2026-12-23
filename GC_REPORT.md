# GC Benchmark Report: G1 GC vs Parallel GC

## Objective
Compare two garbage collectors using the same workload of short-lived byte arrays.

## Results
Fill in measurements from your own GC logs. Repeat each run at least three times.

| Collector | Run | Elapsed time (ms) | GC pause count | Total pause time (ms) | Maximum pause (ms) |
|---|---:|---:|---:|---:|---:|
| G1 GC | 1 | | | | |
| G1 GC | 2 | | | | |
| G1 GC | 3 | | | | |
| Parallel GC | 1 | | | | |
| Parallel GC | 2 | | | | |
| Parallel GC | 3 | | | | |

## How to compare
- Elapsed time: read from the benchmark program output.
- Pause count: count GC pause events in the corresponding JVM log.
- Total pause time: add the durations of GC pause events.
- Maximum pause: the longest single pause.
- Use the same JDK version, heap size, and allocation workload for both collectors.

## Recommendation for a Todo service
G1 GC is a reasonable starting point when pause behavior matters. Parallel GC may be suitable when throughput is the primary goal and longer pauses are acceptable. Treat this as a hypothesis, then choose based on real service measurements. Do not insert estimated or fabricated metrics.
