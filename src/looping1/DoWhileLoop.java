package looping1;

public class DoWhileLoop {
     public int getOddNumbersAndSum(int n) {
        // Untuk menyimpan jumlah total bilangan ganjil
        int sum = 0;

        // Menghitung yang dimulai dari 1 (karena bilangan ganjil pertama adalah 1)
        int i = 1;

        // Perulangan do-while akan dijalankan minimal sekali, lalu memeriksa kondisi
        do {
            // Jika i adalah bilangan ganjil, tambahkan ke sum
            if (i % 2 != 0) {
                sum += i;
            }

            // Naikkan nilai i untuk iterasi berikutnya
            i++;

        } while (i <= n); // Kondisi berhenti ketika i lebih besar dari n

        // Kembalikan hasil penjumlahan
        return sum;
    }
}