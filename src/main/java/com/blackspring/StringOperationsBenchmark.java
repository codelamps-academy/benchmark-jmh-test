package com.blackspring;

import org.openjdk.jmh.annotations.*;
import org.openjdk.jmh.infra.Blackhole;
import java.util.concurrent.TimeUnit;

/**
 * Benchmark test menggunakan Java Microbenchmark Harness (JMH)
 *
 * Pengertian Benchmark:
 * - Mengukur performa (kecepatan) dari suatu operasi
 * - Mengetahui metode mana yang paling efisien
 * - Menghindari perubahan kode yang sebenarnya membuat performa lebih buruk
 *
 * Cara Kerja JMH:
 * 1. Warmup: JMH menjalankan benchmark berkali-kali untuk "warm up" JVM
 *    (JVM melakukan optimasi seperti JIT compilation)
 * 2. Measurement: Setelah warmup, JMH mengukur waktu eksekusi dengan presisi tinggi
 * 3. Statistic: Menampilkan hasil rata-rata, standard deviation, dan yang lain
 */
@BenchmarkMode(Mode.AverageTime)              // Mode pengukuran: rata-rata waktu per operasi
@OutputTimeUnit(TimeUnit.NANOSECONDS)          // Satuan output: nanoseconds
@State(Scope.Thread)                           // Scope state: setiap thread punya instance tersendiri
@Fork(value = 2, jvmArgs = "-XX:+UseG1GC")   // Fork: jalankan benchmark di 2 JVM terpisah dengan G1GC
@Warmup(iterations = 5, time = 1)             // Warmup: 5 iterasi, 1 detik per iterasi
@Measurement(iterations = 5, time = 1)        // Measurement: 5 iterasi, 1 detik per iterasi
public class StringOperationsBenchmark {

    // ==================== Setup ====================

    private StringOperations stringOperations;
    private String[] words;
    private String longText;
    private final String PATTERN = "world";

    /**
     * Method setup() dipanggil sebelum setiap benchmark dimulai
     * Digunakan untuk inisialisasi data yang diperlukan
     */
    @Setup(Level.Trial)
    public void setup() {
        stringOperations = new StringOperations();

        // Buat array dengan 100 kata untuk di-concatenate
        words = new String[100];
        for (int i = 0; i < 100; i++) {
            words[i] = "word_" + i + "_";
        }

        // Buat string panjang untuk operasi search
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 1000; i++) {
            sb.append("The quick brown fox jumps over the lazy dog. ");
        }
        longText = sb.toString();
    }

    /**
     * Method tearDown() dipanggil setelah setiap benchmark selesai
     * Digunakan untuk cleanup resource jika diperlukan
     */
    @TearDown(Level.Trial)
    public void tearDown() {
        stringOperations = null;
        words = null;
        longText = null;
    }

    // ==================== Benchmark Methods ====================

    /**
     * Benchmark: String concatenation dengan operator +
     * Performa: LAMBAT karena membuat object String baru untuk setiap operasi
     * Hasil: Biasanya 100x lebih lambat dari StringBuilder
     *
     * @param bh Blackhole: consumer hasil agar compiler tidak optimize away
     */
    @Benchmark
    public void concatenateUsingPlus(Blackhole bh) {
        String result = stringOperations.concatenateUsingPlus(words);
        bh.consume(result);
    }

    /**
     * Benchmark: String concatenation dengan StringBuilder
     * Performa: CEPAT karena menggunakan mutable buffer
     * Hasil: Baseline untuk operasi string concatenation
     *
     * @param bh Blackhole: consumer hasil agar compiler tidak optimize away
     */
    @Benchmark
    public void concatenateUsingStringBuilder(Blackhole bh) {
        String result = stringOperations.concatenateUsingStringBuilder(words);
        bh.consume(result);
    }

    /**
     * Benchmark: String concatenation dengan StringBuffer
     * Performa: LAMBAT dari StringBuilder karena thread-safe (synchronized)
     * Hasil: Biasanya 10-30% lebih lambat dari StringBuilder dalam single-thread
     * Catatan: Di multi-thread, overhead lebih terasa
     *
     * @param bh Blackhole: consumer hasil agar compiler tidak optimize away
     */
    @Benchmark
    public void concatenateUsingStringBuffer(Blackhole bh) {
        String result = stringOperations.concatenateUsingStringBuffer(words);
        bh.consume(result);
    }

    /**
     * Benchmark: String concatenation dengan String.join()
     * Performa: CEPAT, mirip StringBuilder
     * Hasil: Performa bagus dan code lebih readable
     * Rekomendasi: Gunakan ini untuk operasi join string
     *
     * @param bh Blackhole: consumer hasil agar compiler tidak optimize away
     */
    @Benchmark
    public void concatenateUsingJoin(Blackhole bh) {
        String result = stringOperations.concatenateUsingJoin(words);
        bh.consume(result);
    }

    /**
     * Benchmark: Search operasi indexOf()
     * Mengukur performa pencarian substring dalam string panjang
     * Performa: Tergantung panjang string dan posisi pattern
     *
     * @param bh Blackhole: consumer hasil agar compiler tidak optimize away
     */
    @Benchmark
    public void searchInString(Blackhole bh) {
        int result = stringOperations.searchInString(longText, PATTERN);
        bh.consume(result);
    }

    /**
     * Benchmark: Count character dalam string
     * Mengukur performa iterasi dan comparison character
     * Performa: Relatif cepat tapi tergantung panjang string
     *
     * @param bh Blackhole: consumer hasil agar compiler tidak optimize away
     */
    @Benchmark
    public void countCharacter(Blackhole bh) {
        int result = stringOperations.countCharacter(longText, 'o');
        bh.consume(result);
    }
}
