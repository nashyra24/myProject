package looping1;

public class ForLoop {
    public int  getNumbersAndSum(int max) {
        //Menghitung jumlah bilangan dari 1 hingga max menggunakan for loop
        int sum = 0;
        //Perulangan dari 1 hingga max
        for (int i = 1; i <= max; i++) {
            sum += i;
        }
        //Mengembalikan hasil penjumlahan
        return sum;
    }
}