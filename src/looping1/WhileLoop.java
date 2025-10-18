package looping1;

public class WhileLoop {
    //Method untuk mendapatkan jumlah bilangan genap dari 1 hingga n menggunakan while loop
    public int getEvenNumbersAndSum(int n) {
        int sum = 0;//Inisialisasi variabel sum untuk menyimpan jumlah bilangan genap
        int i = 1;//Inisialisasi variabel i untuk iterasi
        while (i <= n) {//Perulangan selama i kurang dari atau sama dengan n
            if (i % 2 == 0) {//Cek apakah i adalah bilangan genap
                sum += i;//Jika genap, tambahkan i ke sum
            }
            i++;//Meningkatkan nilai i untuk iterasi berikutnya
        }
        return sum;//Mengembalikan hasil penjumlahan bilangan genap
    }
}
