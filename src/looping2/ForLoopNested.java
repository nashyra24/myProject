package looping2;

public class ForLoopNested {
    public String getGrid(int n) {

      // StringBuilder digunakan agar efisien dalam membangun string output
        StringBuilder output = new StringBuilder();

        // Perulangan luar untuk baris (Row)
        for (int i = 1; i <= n; i++) {

            // Perulangan dalam untuk kolom (Col)
            for (int j = 1; j <= n; j++) {

                // Menambahkan teks sesuai format yang diinginkan
                output.append("Row ").append(i).append(" Col ").append(j);

                // Menambahkan baris baru (\n) jika belum mencapai elemen terakhir, agar tidak ada newline ekstra
                if (!(i == n && j == n)) {
                    output.append("\n");
                }
            }
        }

        // Kembalikan hasil sebagai string
        return output.toString();
    }
}  