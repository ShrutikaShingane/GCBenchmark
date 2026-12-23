# Java GC Benchmark: G1 GC vs Parallel GC

This Java 8+ Maven project allocates and discards short-lived byte arrays, records elapsed time, and provides instructions for comparing G1 GC with Parallel GC using JVM GC logs.

## Import into Eclipse
1. Extract the ZIP.
2. Select **File → Import → Maven → Existing Maven Projects**.
3. Select the extracted `GCBenchmark` folder and click **Finish**.
4. Run `src/main/java/com/example/gc/Main.java` as **Java Application**.

## Compare collectors
Build with `mvn clean package` first.

JDK 9+:
```bash
java -Xms256m -Xmx256m -XX:+UseG1GC -Xlog:gc*:file=gc-results-g1.log:time,uptime,level,tags -cp target/classes com.example.gc.Main 200000 1024
java -Xms256m -Xmx256m -XX:+UseParallelGC -Xlog:gc*:file=gc-results-parallel.log:time,uptime,level,tags -cp target/classes com.example.gc.Main 200000 1024
```

Java 8:
```bash
java -Xms256m -Xmx256m -XX:+UseG1GC -Xloggc:gc-results-g1.log -XX:+PrintGCDetails -XX:+PrintGCDateStamps -cp target/classes com.example.gc.Main 200000 1024
java -Xms256m -Xmx256m -XX:+UseParallelGC -Xloggc:gc-results-parallel.log -XX:+PrintGCDetails -XX:+PrintGCDateStamps -cp target/classes com.example.gc.Main 200000 1024
```

Arguments are allocation count and byte-array size. Run each configuration at least three times with identical settings. GC measurements vary by JDK, hardware, and workload. Record actual values in `GC_REPORT.md`; do not invent pause metrics.

## Report
See `GC_REPORT.md` for the comparison table and interpretation guidance. G1 is a reasonable starting point when pause behavior matters; Parallel GC may suit throughput-focused workloads. Choose based on actual Todo-service measurements.
