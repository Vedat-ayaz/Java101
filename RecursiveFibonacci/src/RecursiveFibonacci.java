import java.util.Scanner;

public class RecursiveFibonacci {
    static int fibonacci(int n) {
        if (n == 0) {
            return 0;
        }

        if (n == 1) {
            return 1;
        }

        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Fibonacci serisi kaç elemanlı olsun: ");
        int elemanSayisi = input.nextInt();

        System.out.print(elemanSayisi + " elemanlı Fibonacci serisi: ");

        for (int i = 0; i < elemanSayisi; i++) {
            System.out.print(fibonacci(i) + " ");
        }

        input.close();
    }
}