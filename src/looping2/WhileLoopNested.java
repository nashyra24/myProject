package looping2;

public class WhileLoopNested {
    //Method untuk menghasilkan pola segitiga bintang menggunakan nested while loop
    public String getTriangle(int n) {
        //StringBuilder untuk menyimpan hasil pola segitiga
        StringBuilder result = new StringBuilder();
        //Inisialisasi variabel baris
        int i = 1;
        //Perulangan untuk setiap baris
        while (i <= n) {
            //Inisialisasi variabel kolom
            int j = 1;
            //Perulangan untuk setiap kolom dalam baris
            while (j <= i) {
                //Menambahkan bintang ke hasil
                result.append("*");
                //Meningkatkan kolom
                j++;
            }
            //Menambahkan baris baru setelah setiap baris selesai
            if (i < n) {
                result.append("\n");
            }
                //Meningkatkan baris
                i++;
        }
        //Mengembalikan hasil pola segitiga sebagai string
        return result.toString();
        } 
 }