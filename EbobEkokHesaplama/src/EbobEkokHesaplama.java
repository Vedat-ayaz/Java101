import java.util.Scanner;

public class EbobEkokHesaplama {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("1. sayıyı giriniz: ");
        int sayi1 = input.nextInt();

        System.out.print("2. sayıyı giriniz: ");
        int sayi2 = input.nextInt();

        int ebob = 1;
        int i = 1;

        while (i <= sayi1 && i <= sayi2) {

            if (sayi1 % i == 0 && sayi2 % i == 0) {
                ebob = i;
            }

            i++;
        }

        int ekok = (sayi1 * sayi2) / ebob;

        System.out.println("EBOB: " + ebob);
        System.out.println("EKOK: " + ekok);

        input.close();
    }
}