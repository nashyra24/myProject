package looping2;

public class DoWhileLoopNested {
    public String getNumberTriangle(int n) {

        // StringBuilder untuk menyimpan hasil output agar efisien
        StringBuilder result = new StringBuilder();

        // Variabel untuk baris luar (baris segitiga)
        int i = 1;

        // Perulangan do-while untuk setiap baris
        do {
            // Variabel untuk kolom dalam setiap baris
            int j = 1;

            // Perulangan do-while dalam (nested loop)
            do {
                // Menambahkan angka ke hasil
                result.append(j);
                j++;
            } while (j <= i); // Ulangi sampai kolom mencapai nilai baris

            // Tambahkan baris baru jika belum mencapai baris terakhir
            if (i < n) {
                result.append("\n");
            }

            i++; // Naik ke baris berikutnya

        } while (i <= n); // Ulangi sampai mencapai batas n

        // Kembalikan hasil akhir sebagai string
        return result.toString();
    }
}

