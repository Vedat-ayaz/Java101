import java.util.Scanner;

public class RecursivePattern {

    static void pattern(int number, int original, boolean decreasing) {
        System.out.print(number + " ");

        if (number <= 0) {
            decreasing = false;
        }

        if (decreasing) {
            pattern(number - 5, original, true);
        } else {
            if (number == original) {
                return;
            }
            pattern(number + 5, original, false);
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("N Sayısı : ");
        int n = input.nextInt();

        System.out.print("Çıktısı : ");
        pattern(n, n, true);

        input.close();
    }
}