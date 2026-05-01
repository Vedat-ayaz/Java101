import java.util.Scanner;

public class KombinasyonHesaplama {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("n değerini giriniz: ");
        int n = scanner.nextInt();

        System.out.print("r değerini giriniz: ");
        int r = scanner.nextInt();

        int nFaktoriyel = 1;
        int rFaktoriyel = 1;
        int nEksiRFaktoriyel = 1;

        for (int i = 1; i <= n; i++) {
            nFaktoriyel *= i;
        }

        for (int i = 1; i <= r; i++) {
            rFaktoriyel *= i;
        }

        for (int i = 1; i <= (n - r); i++) {
            nEksiRFaktoriyel *= i;
        }

        int kombinasyon = nFaktoriyel / (rFaktoriyel * nEksiRFaktoriyel);

        System.out.println("C(" + n + "," + r + ") = " + kombinasyon);

        scanner.close();
    }
}