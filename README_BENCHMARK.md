# JMH Benchmark Project

Benchmark project untuk mengukur performa operasi String di Java menggunakan Java Microbenchmark Harness (JMH).

## 🚀 Quick Start (30 detik)

### Cara 1: Quick Demo
```bash
mvn exec:java -Dexec.mainClass="com.blackspring.SimpleBenchmarkTest"
```

### Cara 2: Dari IDE
1. Buka `BenchmarkRunner.java`
2. Klik Run atau tekan `Ctrl+Shift+F10` (atau Cmd+Shift+R untuk Mac)
3. Lihat hasil di console

### Cara 3: Full Benchmark (Accurate)
```bash
mvn clean install
java -jar target/benchmark-jmh-test-1.0-SNAPSHOT.jar
```

---

## 📊 Apa yang Di-Benchmark?

6 operasi String yang sering digunakan:

| # | Operasi | Kecepatan | Use Case |
|---|---------|----------|----------|
| 1 | `+` operator | ❌ LAMBAT (100x) | Avoid! |
| 2 | StringBuilder | ✅ CEPAT | Recommended |
| 3 | StringBuffer | 🟡 SEDANG | Thread-safe string building |
| 4 | String.join() | ✅ CEPAT | Join multiple strings |
| 5 | indexOf() | ✅ CEPAT | Search substring |
| 6 | count character | ✅ CEPAT | Character counting |

---

## 📁 Struktur File

```
src/main/java/com/blackspring/
├── StringOperations.java              ← Operasi yang di-test
├── StringOperationsBenchmark.java     ← Benchmark JMH penuh
├── BenchmarkRunner.java               ← Runner untuk IDE
├── SimpleBenchmarkTest.java           ← Quick test demo
└── Main.java                          ← Main class

QUICK_START.md                         ← Panduan singkat (5 menit)
BENCHMARK_GUIDE.md                     ← Dokumentasi lengkap (30 menit)
SETUP_SUMMARY.md                       ← Summary setup
README_BENCHMARK.md                    ← File ini
pom.xml                                ← Maven configuration
```

---

## 📚 Dokumentasi

- **QUICK_START.md** - Cara tercepat menjalankan dan interpret hasil (5 min read)
- **BENCHMARK_GUIDE.md** - Dokumentasi lengkap, tips, best practices (30 min read)
- **SETUP_SUMMARY.md** - Summary struktur project dan setup (10 min read)

---

## 💡 Contoh Output

```
=== Simple Benchmark Test ===

1️⃣ STRING CONCATENATION:
   • Operator +:      68.542 ns
   • StringBuilder:   11.250 ns    ✅ 6x lebih cepat!
   • StringBuffer:    19.250 ns
   • String.join():   20.916 ns

2️⃣ STRING SEARCH:
   • indexOf():       25.292 ns

3️⃣ CHARACTER COUNTING:
   • countCharacter: 487.500 ns (Found: 4000 chars)
```

---

## ⚡ Konsep Penting

### Warmup
JVM perlu "warm up" sebelum measurement karena:
- JIT compilation
- JVM optimization
- Memory allocation

Tanpa warmup = hasil tidak akurat ❌

### Fork
Menjalankan benchmark di JVM terpisah untuk:
- Isolasi test
- Menghindari interference
- Hasil lebih akurat

Fork=0: Cepat tapi kurang akurat (IDE testing)
Fork>0: Lambat tapi akurat (production)

### Blackhole
Consumer untuk result agar compiler tidak eliminate dead code:
```java
@Benchmark
public void test(Blackhole bh) {
    String result = ops.concatenate(words);
    bh.consume(result);  // Consume agar tidak di-eliminate
}
```

---

## 🔧 Commands Penting

```bash
# Quick test (< 10 detik)
mvn exec:java -Dexec.mainClass="com.blackspring.SimpleBenchmarkTest"

# Dari IDE
# Buka BenchmarkRunner.java → Run

# Full benchmark (akurat, ~5 menit)
mvn clean install
java -jar target/benchmark-jmh-test-1.0-SNAPSHOT.jar

# Benchmark spesifik
java -jar target/benchmark-jmh-test-1.0-SNAPSHOT.jar ".*StringBuilder.*"

# Dengan custom options
java -jar target/benchmark-jmh-test-1.0-SNAPSHOT.jar -f 3 -wi 5 -i 10

# Export hasil ke CSV
java -jar target/benchmark-jmh-test-1.0-SNAPSHOT.jar -rf csv
```

---

## 🎯 Command Line Options

```
-f <int>      Fork count (default: 1)
-wi <int>     Warmup iterations (default: 1)
-i <int>      Measurement iterations (default: 1)
-t <int>      Thread count (default: 1)
-w <time>     Warmup time (default: 1s)
-r <time>     Measurement time (default: 1s)
-rf <format>  Result format: text, csv, json
```

---

## 💬 FAQ

**Q: Berapa lama benchmark selesai?**
A: Simple test ~10 detik, IDE ~30 detik, Full JAR ~5 menit

**Q: Kenapa hasil saya berbeda dengan orang lain?**
A: Normal karena hardware/OS berbeda. Fokus pada relatif comparison.

**Q: Bisa nambah benchmark baru?**
A: Ya! Tambah method di StringOperations.java, lalu add @Benchmark method

**Q: Apa itu Score dan Error?**
A: Score = waktu eksekusi (ns/op). Error = standard deviation (variabilitas).

**Q: Semakin besar atau kecil score lebih baik?**
A: LEBIH KECIL lebih baik! Score = waktu, jadi kecil = cepat.

---

## 🚦 Next Steps

1. **Baca**: QUICK_START.md (5 menit)
2. **Jalankan**: SimpleBenchmarkTest (10 detik)
3. **Jalankan**: BenchmarkRunner dari IDE (30 detik)
4. **Pelajari**: BENCHMARK_GUIDE.md (30 menit)
5. **Jalankan**: Full JAR benchmark (5 menit)

---

## 📖 Dokumentasi Eksternal

- [OpenJDK JMH](https://github.com/openjdk/jmh)
- [JMH Samples](https://github.com/openjdk/jmh/tree/master/jmh-samples)

---

**Ready to benchmark! 🚀**

