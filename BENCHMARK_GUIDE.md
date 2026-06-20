# JMH Benchmark Test Guide

## 📌 Overview

Benchmark ini menggunakan **Java Microbenchmark Harness (JMH)** untuk mengukur performa operasi String di Java dengan presisi tinggi.

JMH adalah tool resmi dari OpenJDK yang didesain untuk:
- Mengukur performa dengan akurat (menghindari compiler optimization yang menyimpulkan hasil)
- Melakukan warmup JVM sebelum measurement (JVM melakukan JIT compilation dan optimasi)
- Memberikan statistical analysis (rata-rata, standard deviation, confidence interval)

---

## 🔍 Apa yang Di-Benchmark?

File: `src/main/java/com/blackspring/StringOperationsBenchmark.java`

Operasi yang ditest:

### 1. **concatenateUsingPlus**
   - Menggunakan operator `+` untuk concatenate string
   - **Performa**: ❌ LAMBAT (100x lebih lambat dari StringBuilder)
   - **Alasan**: Setiap operasi `+` membuat object String baru di heap
   
   ```java
   String result = "";
   result = result + "word1";  // Membuat object baru
   result = result + "word2";  // Membuat object baru lagi
   ```

### 2. **concatenateUsingStringBuilder**
   - Menggunakan `StringBuilder` untuk concatenate string
   - **Performa**: ✅ CEPAT (Baseline/Reference)
   - **Alasan**: StringBuilder adalah mutable, hanya membuat object String 1x di akhir
   
   ```java
   StringBuilder sb = new StringBuilder();
   sb.append("word1");
   sb.append("word2");
   String result = sb.toString();  // Hanya 1x create String
   ```

### 3. **concatenateUsingStringBuffer**
   - Menggunakan `StringBuffer` (thread-safe version StringBuilder)
   - **Performa**: 🟡 SEDANG (10-30% lebih lambat dari StringBuilder)
   - **Alasan**: Synchronized untuk thread-safety (overhead)
   
   ```java
   StringBuffer sb = new StringBuffer();  // synchronized
   sb.append("word1");
   sb.append("word2");
   ```

### 4. **concatenateUsingJoin**
   - Menggunakan `String.join()` (Java 8+)
   - **Performa**: ✅ CEPAT (mirip StringBuilder)
   - **Alasan**: Optimized dan readable
   
   ```java
   String result = String.join("", "word1", "word2");
   ```

### 5. **searchInString**
   - Menggunakan `indexOf()` untuk search substring
   - **Performa**: Tergantung algoritma internal
   
   ```java
   int index = text.indexOf("pattern");
   ```

### 6. **countCharacter**
   - Iterasi string dan count character spesifik
   - **Performa**: Linear dengan panjang string

---

## 🚀 Cara Menjalankan Benchmark

### **CARA 1: Dari IDE (Cepat, untuk quick test)**

1. Buka class `BenchmarkRunner`
2. Klik kanan → Run 'BenchmarkRunner.main()'
3. Lihat hasil di console

```
Benchmark                                              Mode  Cnt        Score         Error  Units
StringOperationsBenchmark.concatenateUsingPlus        avgt    3    12345678.123 ±   123456.789  ns/op
StringOperationsBenchmark.concatenateUsingStringBuilder avgt    3       12345.123 ±     1234.789  ns/op
```

---

### **CARA 2: Dari Command Line (Recommended untuk production)**

Langkah-langkah:

#### Step 1: Compile dan Build JAR
```bash
cd /Users/andrerizaldibrillianto/Documents/JAVA/benchmark-jmh-test/benchmark-jmh-test
mvn clean install
```

Output:
```
[INFO] Building jar: .../target/benchmark-jmh-test-1.0-SNAPSHOT.jar
[INFO] BUILD SUCCESS
```

#### Step 2a: Jalankan Semua Benchmark
```bash
java -jar target/benchmark-jmh-test-1.0-SNAPSHOT.jar
```

#### Step 2b: Jalankan Benchmark Spesifik (Filter)
```bash
# Jalankan hanya benchmark yang match pattern "StringBuilder"
java -jar target/benchmark-jmh-test-1.0-SNAPSHOT.jar ".*StringBuilder.*"

# Jalankan hanya benchmark concat methods
java -jar target/benchmark-jmh-test-1.0-SNAPSHOT.jar ".*concatenate.*"

# Jalankan hanya search dan count
java -jar target/benchmark-jmh-test-1.0-SNAPSHOT.jar ".*search.*|.*count.*"
```

#### Step 2c: Jalankan dengan Custom Options
```bash
# Dengan lebih banyak fork (lebih akurat tapi lebih lama)
java -jar target/benchmark-jmh-test-1.0-SNAPSHOT.jar \
  -f 3 \
  -wi 5 \
  -i 5

# Jalankan dengan multi-thread
java -jar target/benchmark-jmh-test-1.0-SNAPSHOT.jar \
  -t 4 \
  -f 1

# Export hasil ke CSV
java -jar target/benchmark-jmh-test-1.0-SNAPSHOT.jar \
  -f 1 \
  -i 3 \
  -wi 3 \
  -rf csv
```

---

## 📊 Memahami Output Benchmark

Contoh output:
```
Benchmark                                              Mode  Cnt          Score          Error  Units
StringOperationsBenchmark.concatenateUsingPlus        avgt    3  12,345,678.123 ±   123,456.789  ns/op
StringOperationsBenchmark.concatenateUsingStringBuilder avgt    3      12,345.123 ±     1,234.789  ns/op
StringOperationsBenchmark.concatenateUsingStringBuffer avgt    3      14,567.123 ±     1,456.789  ns/op
StringOperationsBenchmark.concatenateUsingJoin        avgt    3      11,234.123 ±     1,123.789  ns/op
StringOperationsBenchmark.searchInString              avgt    3         123.456 ±        12.345  ns/op
StringOperationsBenchmark.countCharacter              avgt    3         456.789 ±        45.678  ns/op
```

**Penjelasan Kolom:**

| Kolom | Arti |
|-------|------|
| **Benchmark** | Nama method benchmark yang dijalankan |
| **Mode** | Mode pengukuran (avgt = average time) |
| **Cnt** | Jumlah iterasi measurement |
| **Score** | Hasil rata-rata dalam satuan (ns/op = nanosecond per operation) |
| **Error** | Standard deviation/uncertainty |
| **Units** | Satuan waktu (ns/op, µs/op, ms/op, s/op) |

**Interpretasi Score:**

- **Semakin kecil score = Semakin cepat**
  - Score 12,345,678 ns = lambat
  - Score 12,345 ns = cepat

- **Perbandingan relatif:**
  - concatenateUsingPlus: 12,345,678 ns
  - concatenateUsingStringBuilder: 12,345 ns
  - **Rasio**: 12,345,678 / 12,345 ≈ **1000x lebih lambat**

---

## 🔧 Command Line Options

```bash
java -jar target/benchmark-jmh-test-1.0-SNAPSHOT.jar [options]
```

| Option | Deskripsi | Contoh |
|--------|-----------|--------|
| `-f <int>` | Fork count (JVM terpisah) | `-f 2` (default: 1) |
| `-wi <int>` | Warmup iterations | `-wi 5` (default: 1) |
| `-i <int>` | Measurement iterations | `-i 5` (default: 1) |
| `-t <int>` | Thread count | `-t 4` (default: 1) |
| `-w <time>` | Warmup time per iteration | `-w 1s` |
| `-r <time>` | Measurement time per iteration | `-r 1s` |
| `-rf <format>` | Result format (csv, json, text) | `-rf csv` |
| `-p <param>` | Set parameter JMH | `-p threads=4` |

---

## 💡 Tips & Best Practices

### 1. **Jangan Lupa Warmup**
```
Tanpa warmup:
- JVM belum JIT compile
- Hasil tidak akurat

Dengan warmup (5 iterasi):
- JVM melakukan optimization
- Hasil stabil dan akurat
```

### 2. **Gunakan Blackhole untuk Consumer Result**
```java
// ❌ SALAH - Compiler bisa eliminate dead code
@Benchmark
public void test() {
    stringOperations.concatenateUsingPlus(words);
}

// ✅ BENAR - Gunakan Blackhole
@Benchmark
public void test(Blackhole bh) {
    String result = stringOperations.concatenateUsingPlus(words);
    bh.consume(result);  // Consume result agar tidak di-eliminate
}
```

### 3. **Fork untuk Isolasi JVM**
```
Fork > 0: Jalankan setiap benchmark di JVM terpisah
- Lebih akurat
- Lebih lama

Fork = 0: Jalankan di JVM yang sama (hanya IDE testing)
- Lebih cepat
- Kurang akurat
```

### 4. **Perhatikan Variabilitas**
```
Jika Error besar:
- Naikkan measurement iterations
- Naikkan fork count
- Naikkan measurement time

Contoh:
Score: 1000.123 ± 500.456  ❌ Error 50% - tidak akurat
Score: 1000.123 ±  10.456  ✅ Error 1% - akurat
```

---

## 📝 Benchmark Annotations Cheat Sheet

```java
@Benchmark              // Tandai method sebagai benchmark
@BenchmarkMode(Mode)    // Mode pengukuran (AverageTime, Throughput, dll)
@OutputTimeUnit(unit)   // Satuan output (NANOSECONDS, MICROSECONDS, dll)
@State(Scope)           // Scope variable (@State) - Thread/Benchmark/Group
@Setup(Level)           // Setup sebelum benchmark - Trial/Iteration/Invocation
@TearDown(Level)        // Cleanup setelah benchmark
@Fork                   // Jumlah JVM fork untuk isolasi
@Warmup                 // Konfigurasi warmup
@Measurement            // Konfigurasi measurement
@Threads                // Jumlah thread
@Param                  // Parameter yang bisa di-vary
```

---

## ✅ Checklist Sebelum Commit

- [ ] Semua benchmark method ada comment penjelasan
- [ ] Setup dan TearDown method ada comment
- [ ] State variable ada comment
- [ ] Hasil benchmark sudah di-check dan reasonable
- [ ] pom.xml sudah include maven-shade-plugin
- [ ] JAR bisa di-build tanpa error
- [ ] JAR bisa di-jalankan dari command line

---

## 🎯 Contoh Use Case

### Use Case 1: Memilih Metode String Concatenation

**Problem**: Kode production menggunakan loop dengan operator `+`
```java
String result = "";
for (String item : items) {
    result = result + item;
}
```

**Solusi**: Jalankan benchmark untuk bandingkan
```bash
java -jar target/benchmark-jmh-test-1.0-SNAPSHOT.jar ".*concatenate.*" -f 2 -i 10
```

**Hasil**: Ubah ke StringBuilder, dapat 100x speedup ✅

---

### Use Case 2: Performance Regression Detection

**Before Optimization**:
```
Score: 1000.123 ± 10.456 ns/op
```

**After Optimization**:
```
Score: 950.789 ± 11.234 ns/op
```

**Kesimpulan**: 4.9% faster ✅

---

## 🔗 Referensi

- [JMH Official Guide](https://github.com/openjdk/jmh)
- [JMH Samples](https://github.com/openjdk/jmh/tree/master/jmh-samples/src/main/java/org/openjdk/jmh/samples)
- [OpenJDK JMH Docs](https://docs.oracle.com/javase/8/docs/technotes/guides/javac/javac.html)

