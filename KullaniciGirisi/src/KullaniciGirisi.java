import java.util.Scanner;

public class KullaniciGirisi {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String dogruKullaniciAdi = "admin";
        String dogruSifre = "12345";

        System.out.print("Kullanıcı Adı: ");
        String kullaniciAdi = input.nextLine();

        System.out.print("Şifre: ");
        String sifre = input.nextLine();

        if (kullaniciAdi.equals(dogruKullaniciAdi) && sifre.equals(dogruSifre)) {
            System.out.println("Giriş başarılı!");
        } else {
            System.out.println("Hatalı giriş!");

            System.out.print("Şifrenizi sıfırlamak ister misiniz? (evet/hayır): ");
            String cevap = input.nextLine();

            if (cevap.equals("evet")) {
                System.out.print("Yeni şifreyi giriniz: ");
                String yeniSifre = input.nextLine();

                if (yeniSifre.equals(dogruSifre)) {
                    System.out.println("Şifre oluşturulamadı, lütfen başka şifre giriniz.");
                } else {
                    System.out.println("Şifre oluşturuldu.");
                }
            } else {
                System.out.println("Şifre sıfırlama işlemi iptal edildi.");
            }
        }
    }
}