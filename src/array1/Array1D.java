package array1;

public class Array1D {

    public String getArrayInfo(int[] array) {
        // StringBuilder untuk menyimpan output (lebih efisien untuk membangun string)
        StringBuilder output = new StringBuilder();

        // Variabel untuk menyimpan jumlah elemen array
        int sum = 0;

        // Perulangan untuk menampilkan setiap elemen dan menambahkan ke sum
        for (int i = 0; i < array.length; i++) {
            output.append(array[i]); // Menambahkan elemen ke string

            if (i < array.length - 1) {
                output.append(" "); // Menambahkan spasi antar elemen
            }

            sum += array[i]; // Menambahkan nilai ke total sum
        }

        // Menambahkan baris baru dan menampilkan jumlah total
        output.append("\nSum: ").append(sum);

        // Mengembalikan hasil akhir ke string
        return output.toString();
    }
}
