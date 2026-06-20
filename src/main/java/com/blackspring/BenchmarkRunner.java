package com.blackspring;

import org.openjdk.jmh.runner.Runner;
import org.openjdk.jmh.runner.RunnerException;
import org.openjdk.jmh.runner.options.Options;
import org.openjdk.jmh.runner.options.OptionsBuilder;

/**
 * Class untuk menjalankan JMH Benchmark secara programmatic
 *
 * Cara Menjalankan Benchmark:
 *
 * 1. CARA 1 - Dari Command Line (Recommended):
 *    - Kompile project: mvn clean install
 *    - Jalankan benchmark jar:
 *      java -jar target/benchmark-jmh-test-1.0-SNAPSHOT.jar StringOperationsBenchmark
 *
 * 2. CARA 2 - Dari IDE (Quick test):
 *    - Run class BenchmarkRunner ini langsung dari IDE
 *    - Hasilnya akan ditampilkan di console
 *
 * 3. CARA 3 - Command Line dengan filter (selective benchmark):
 *    - java -jar target/benchmark-jmh-test-1.0-SNAPSHOT.jar ".*StringBuil.*"
 *      (Hanya jalankan benchmark yang match pattern)
 *
 * Output Benchmark:
 * - Score: Nilai rata-rata waktu eksekusi (dalam satuan yang ditentukan)
 * - Error: Standard deviation/uncertainty
 * - Semakin kecil score = semakin cepat operasi tersebut
 *
 * Interpretasi Hasil:
 * Jika score concatenateUsingPlus = 10000 ns
 * dan score concatenateUsingStringBuilder = 100 ns
 * Berarti StringBuilder 100x lebih cepat dari operator +
 */
public class BenchmarkRunner {

    public static void main(String[] args) throws RunnerException {
        // Konfigurasi options untuk menjalankan benchmark
        Options opt = new OptionsBuilder()
                // Include hanya class StringOperationsBenchmark
                .include(StringOperationsBenchmark.class.getSimpleName())
                // Lewati fork, jalankan di current JVM (lebih cepat, kurang accurate)
                .forks(0)
                // Warmup: 3 iterasi, 1 detik per iterasi
                .warmupIterations(3)
                // Measurement: 3 iterasi, 1 detik per iterasi
                .measurementIterations(3)
                // Thread: gunakan 1 thread
                .threads(1)
                // Report progress setiap kali benchmark selesai
                .shouldDoGC(true)
                // Build options
                .build();

        // Jalankan benchmark dengan options yang sudah dikonfigurasi
        new Runner(opt).run();
    }
}