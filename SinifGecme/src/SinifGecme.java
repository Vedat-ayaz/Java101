import java.util.Scanner;

public class SinifGecme {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int matematik, fizik, turkce, kimya, muzik;

        System.out.print("Matematik notu: ");
        matematik = input.nextInt();

        System.out.print("Fizik notu: ");
        fizik = input.nextInt();

        System.out.print("Türkçe notu: ");
        turkce = input.nextInt();

        System.out.print("Kimya notu: ");
        kimya = input.nextInt();

        System.out.print("Müzik notu: ");
        muzik = input.nextInt();

        int toplam = 0;
        int dersSayisi = 0;

        // Geçerli not kontrolü
        if (matematik >= 0 && matematik <= 100) {
            toplam += matematik;
            dersSayisi++;
        }

        if (fizik >= 0 && fizik <= 100) {
            toplam += fizik;
            dersSayisi++;
        }

        if (turkce >= 0 && turkce <= 100) {
            toplam += turkce;
            dersSayisi++;
        }

        if (kimya >= 0 && kimya <= 100) {
            toplam += kimya;
            dersSayisi++;
        }

        if (muzik >= 0 && muzik <= 100) {
            toplam += muzik;
            dersSayisi++;
        }

        if (dersSayisi == 0) {
            System.out.println("Geçerli not girilmedi.");
        } else {
            double ortalama = toplam / (double) dersSayisi;

            System.out.println("Ortalama: " + ortalama);

            if (ortalama >= 55) {
                System.out.println("Sınıfı Geçtiniz.");
            } else {
                System.out.println("Sınıfta Kaldınız.");
            }
        }
    }
}