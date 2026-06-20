# 🚀 Quick Start - JMH Benchmark

## ⚡ Cara Tercepat Menjalankan Benchmark

### Opsi 1: Jalankan dari IDE (< 1 menit)

```
1. Buka file: src/main/java/com/blackspring/BenchmarkRunner.java
2. Klik kanan → Run 'BenchmarkRunner.main()'
3. Lihat hasil di console
```

**Keuntungan**: Cepat, bisa debug di IDE
**Kekurangan**: Kurang akurat (no fork)

---

### Opsi 2: Jalankan dari Terminal (Recommended, ~2 menit)

```bash
# Compile
mvn clean install

# Jalankan semua benchmark
java -jar target/benchmark-jmh-test-1.0-SNAPSHOT.jar

# Atau jalankan spesifik benchmark
java -jar target/benchmark-jmh-test-1.0-SNAPSHOT.jar ".*StringBuilder.*"
```

---

## 📊 Contoh Hasil yang Diharapkan

```
StringOperationsBenchmark.concatenateUsingPlus:
  Score: 5,234,123.456 ± 456,789.123 ns/op   ❌ LAMBAT

StringOperationsBenchmark.concatenateUsingStringBuilder:
  Score:     12,345.123 ±     1,234.789 ns/op ✅ CEPAT

Kesimpulan: StringBuilder 424x lebih cepat dari operator +
```

---

## 🔍 Interpretasi Score

**Nilai Score**: Waktu eksekusi dalam nanoseconds

```
Score semakin KECIL = Operasi semakin CEPAT

Contoh:
- 10 ns/op  = Super cepat
- 100 ns/op = Cepat
- 1000 ns/op = Normal
- 10000 ns/op = Lambat
```

---

## 📁 File yang Sudah Dibuat

```
src/main/java/com/blackspring/
├── StringOperations.java          ← Operasi yang di-test
├── StringOperationsBenchmark.java ← Benchmark JMH
├── BenchmarkRunner.java           ← Runner untuk IDE/command line
└── Main.java                      ← Main class asli

BENCHMARK_GUIDE.md                 ← Dokumentasi lengkap
QUICK_START.md                     ← File ini
```

---

## 📝 Daftar Benchmark

1. **concatenateUsingPlus** - String + operator (lambat)
2. **concatenateUsingStringBuilder** - StringBuilder (cepat)
3. **concatenateUsingStringBuffer** - StringBuffer (thread-safe)
4. **concatenateUsingJoin** - String.join() (cepat & readable)
5. **searchInString** - indexOf() search
6. **countCharacter** - Character counting

---

## 💡 Tips

- Untuk hasil yang akurat, gunakan command line (Opsi 2)
- Jika ingin debug, gunakan IDE (Opsi 1)
- Lihat BENCHMARK_GUIDE.md untuk dokumentasi lengkap
- Jangan khawatir jika ada warning saat compile, itu normal

---

## ❓ FAQ

**Q: Kenapa hasil saya berbeda dengan orang lain?**
A: Normal karena hardware dan JVM setting berbeda. Fokus pada relatif comparison, bukan absolute score.

**Q: Berapa lama benchmark selesai?**
A: ~1-2 menit dari IDE, ~3-5 menit dari command line (tergantung fork count).

**Q: Bisa nambah benchmark baru?**
A: Bisa! Tambahkan method baru dengan @Benchmark annotation di StringOperationsBenchmark.java

**Q: Apa arti ± (error)?**
A: Standard deviation. Semakin kecil = hasil semakin konsisten/akurat.

