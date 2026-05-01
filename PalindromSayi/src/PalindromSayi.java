import java.util.Scanner;

public class PalindromSayi {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Bir sayı giriniz: ");
        int sayi = input.nextInt();

        int geciciSayi = sayi;
        int tersSayi = 0;
        int basamak;

        while (geciciSayi != 0) {
            basamak = geciciSayi % 10;
            tersSayi = tersSayi * 10 + basamak;
            geciciSayi /= 10;
        }

        if (sayi == tersSayi) {
            System.out.println(sayi + " palindrom bir sayıdır.");
        } else {
            System.out.println(sayi + " palindrom bir sayı değildir.");
        }

        input.close();
    }
}