package array2;

public class Array2D {
    public String getMatrixInfo(int[][] matrix) {
        //StringBuilder untuk menyimpan output (lebih efisien untuk membangun string)     
        StringBuilder output = new StringBuilder();

        // Variabel untuk menyimpan jumlah total seluruh elemen
        int total = 0;
        // Variabel untuk menghitung jumlah elemen
        int count = 0;

        // Perulangan untuk setiap baris (i)
        for (int i = 0; i < matrix.length; i++) {
            output.append("Row ").append(i + 1).append(": ");

            // Perulangan untuk setiap kolom (j)
            for (int j = 0; j < matrix[i].length; j++) {
                int value = matrix[i][j];

                // Tambahkan label "E" jika genap, "O" jika ganjil
                if (value % 2 == 0) {
                    output.append(value).append("E ");
                } else {
                    output.append(value).append("O ");
                }

                // Tambahkan ke total dan tingkatkan penghitung elemen
                total += value;
                count++;
            }

            // Tambahkan baris baru setelah setiap baris matriks
            output.append("\n");
        }

        // Hitung rata-rata (total dibagi jumlah elemen)
        double average = (double) total / count;

        // Tambahkan total dan rata-rata ke output
        output.append("Total: ").append(total).append("\n");
        output.append("Average: ").append(average);

        // Kembalikan hasil akhir sebagai string
        return output.toString();
    }
}