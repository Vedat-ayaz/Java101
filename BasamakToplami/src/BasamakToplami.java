import java.util.Scanner;

public class BasamakToplami {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Sayı Giriniz : ");
        int sayi = input.nextInt();

        int tempSayi = sayi;
        int basamakDegeri;
        int toplam = 0;

        while (tempSayi != 0) {
            basamakDegeri = tempSayi % 10;
            toplam += basamakDegeri;
            tempSayi /= 10;
        }

        System.out.println(sayi + " sayısının basamakları toplamı: " + toplam);

        input.close();
    }
}