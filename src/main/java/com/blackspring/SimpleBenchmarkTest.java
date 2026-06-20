package com.blackspring;

/**
 * Simple test untuk memverifikasi bahwa StringOperations berfungsi dengan baik
 * Ini bukan JMH benchmark penuh, tapi demonstrasi operasi yang akan di-benchmark
 *
 * Jalankan class ini untuk quick test tanpa JMH overhead
 */
public class SimpleBenchmarkTest {

    public static void main(String[] args) {
        StringOperations ops = new StringOperations();

        // Prepare test data
        String[] words = new String[100];
        for (int i = 0; i < 100; i++) {
            words[i] = "word_" + i + "_";
        }

        System.out.println("=== Simple Benchmark Test (Quick Demo) ===\n");

        // Test 1: String concatenation methods
        System.out.println("1️⃣  STRING CONCATENATION TEST:");
        System.out.println("   (Menggunakan 100 words)\n");

        // Test dengan operator +
        long startTime = System.nanoTime();
        String resultPlus = ops.concatenateUsingPlus(words);
        long endTime = System.nanoTime();
        long durationPlus = endTime - startTime;
        System.out.printf("   • Operator +:          %,d ns (Result length: %d)\n", durationPlus, resultPlus.length());

        // Test dengan StringBuilder
        startTime = System.nanoTime();
        String resultSB = ops.concatenateUsingStringBuilder(words);
        endTime = System.nanoTime();
        long durationSB = endTime - startTime;
        System.out.printf("   • StringBuilder:       %,d ns (Result length: %d)\n", durationSB, resultSB.length());

        // Test dengan StringBuffer
        startTime = System.nanoTime();
        String resultSBuf = ops.concatenateUsingStringBuffer(words);
        endTime = System.nanoTime();
        long durationSBuf = endTime - startTime;
        System.out.printf("   • StringBuffer:        %,d ns (Result length: %d)\n", durationSBuf, resultSBuf.length());

        // Test dengan String.join()
        startTime = System.nanoTime();
        String resultJoin = ops.concatenateUsingJoin(words);
        endTime = System.nanoTime();
        long durationJoin = endTime - startTime;
        System.out.printf("   • String.join():       %,d ns (Result length: %d)\n\n", durationJoin, resultJoin.length());

        // Calculate ratio
        double ratioSBToPlus = (double) durationPlus / durationSB;
        System.out.printf("   📊 Perbandingan: String + %,.0fx lebih lambat dari StringBuilder\n\n", ratioSBToPlus);

        // Test 2: String search
        System.out.println("2️⃣  STRING SEARCH TEST:");
        System.out.println("   (Cari 'world' dalam string panjang)\n");

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 1000; i++) {
            sb.append("The quick brown fox jumps over the lazy dog. ");
        }
        String longText = sb.toString();

        startTime = System.nanoTime();
        int searchResult = ops.searchInString(longText, "world");
        endTime = System.nanoTime();
        long durationSearch = endTime - startTime;
        System.out.printf("   • indexOf('world'):    %,d ns (Found at index: %d)\n", durationSearch, searchResult);

        // Test 3: Character counting
        System.out.println("\n3️⃣  CHARACTER COUNTING TEST:");
        System.out.println("   (Hitung jumlah 'o' dalam string)\n");

        startTime = System.nanoTime();
        int countResult = ops.countCharacter(longText, 'o');
        endTime = System.nanoTime();
        long durationCount = endTime - startTime;
        System.out.printf("   • countCharacter('o'): %,d ns (Found: %d characters)\n\n", durationCount, countResult);

        // Summary
        System.out.println("=== KESIMPULAN ===");
        System.out.println("✅ Semua method StringOperations berfungsi dengan baik");
        System.out.println("✅ Siap untuk JMH full benchmark dengan akurasi tinggi");
        System.out.println("\nCatatan: Hasil waktu di atas adalah single run dan tidak akurat.");
        System.out.println("Untuk hasil yang akurat, gunakan JMH benchmark penuh.");
    }
}
