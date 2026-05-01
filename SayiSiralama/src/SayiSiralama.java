import java.util.Scanner;

public class SayiSiralama {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("1. sayıyı giriniz: ");
        int sayi1 = scanner.nextInt();

        System.out.print("2. sayıyı giriniz: ");
        int sayi2 = scanner.nextInt();

        System.out.print("3. sayıyı giriniz: ");
        int sayi3 = scanner.nextInt();

        int gecici;

        if (sayi1 > sayi2) {
            gecici = sayi1;
            sayi1 = sayi2;
            sayi2 = gecici;
        }

        if (sayi1 > sayi3) {
            gecici = sayi1;
            sayi1 = sayi3;
            sayi3 = gecici;
        }

        if (sayi2 > sayi3) {
            gecici = sayi2;
            sayi2 = sayi3;
            sayi3 = gecici;
        }

        System.out.println("Küçükten büyüğe sıralama: " 
                + sayi1 + " < " + sayi2 + " < " + sayi3);

        scanner.close();
    }
}