import java.util.Scanner;

public class DortunKatlariToplami {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int sayi;
        int toplam = 0;

        do {
            System.out.print("Sayı giriniz: ");
            sayi = scanner.nextInt();

            if (sayi % 2 == 0 && sayi % 4 == 0) {
                toplam += sayi;
            }

        } while (sayi % 2 == 0);

        System.out.println("Çift ve 4'ün katı olan sayıların toplamı: " + toplam);

        scanner.close();
    }
}