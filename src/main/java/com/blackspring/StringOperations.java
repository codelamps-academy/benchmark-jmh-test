package com.blackspring;

/**
 * Class yang berisi berbagai operasi String untuk di-benchmark
 * Demonstrasi perbedaan performa antara berbagai cara manipulasi String
 */
public class StringOperations {

    /**
     * String concatenation menggunakan operator +
     * Cara ini kurang efisien karena setiap operasi + membuat object String baru
     */
    public String concatenateUsingPlus(String[] words) {
        String result = "";
        for (String word : words) {
            result = result + word;
        }
        return result;
    }

    /**
     * String concatenation menggunakan StringBuilder
     * Lebih efisien karena StringBuilder menyimpan character dalam buffer
     * dan hanya membuat String final di akhir
     */
    public String concatenateUsingStringBuilder(String[] words) {
        StringBuilder sb = new StringBuilder();
        for (String word : words) {
            sb.append(word);
        }
        return sb.toString();
    }

    /**
     * String concatenation menggunakan StringBuffer
     * Sama seperti StringBuilder tapi synchronized (thread-safe)
     * Lebih lambat dari StringBuilder karena overhead synchronization
     */
    public String concatenateUsingStringBuffer(String[] words) {
        StringBuffer sb = new StringBuffer();
        for (String word : words) {
            sb.append(word);
        }
        return sb.toString();
    }

    /**
     * String concatenation menggunakan String.join()
     * Cara modern dan readable, performa mirip StringBuilder
     */
    public String concatenateUsingJoin(String[] words) {
        return String.join("", words);
    }

    /**
     * Operasi searching dalam String
     * Mengukur performa indexOf() untuk mencari substring
     */
    public int searchInString(String text, String pattern) {
        return text.indexOf(pattern);
    }

    /**
     * Operasi untuk menghitung jumlah character spesifik dalam String
     * Demonstrasi iterasi dan comparison
     */
    public int countCharacter(String text, char target) {
        int count = 0;
        for (char c : text.toCharArray()) {
            if (c == target) {
                count++;
            }
        }
        return count;
    }
}