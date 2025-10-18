package function2;

public class Factorial {
    //Method untuk menghitung faktorial dari sebuah bilangan bulat n
    public int factorial(int n) {
        //Basis kasus: faktorial dari 0 atau 1 adalah 1
        if (n == 0 || n == 1) {
            return 1;
        }
        //Kasus rekursif: n! = n * (n-1)!
        return n * factorial(n - 1);
    }
}