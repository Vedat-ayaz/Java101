import java.util.Scanner;

public class AtmProjesi {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String userName, password;
        int right = 3;
        int balance = 1500;
        int select;

        while (right > 0) {

            System.out.print("Kullanıcı Adınız : ");
            userName = input.nextLine();

            System.out.print("Parolanız : ");
            password = input.nextLine();

            if (userName.equals("patika") && password.equals("dev123")) {

                System.out.println("Merhaba, Kodluyoruz Bankasına Hoşgeldiniz!");

                do {
                    System.out.println("1- Para Yatırma");
                    System.out.println("2- Para Çekme");
                    System.out.println("3- Bakiye Sorgula");
                    System.out.println("4- Çıkış Yap");

                    System.out.print("Lütfen yapmak istediğiniz işlemi seçiniz : ");
                    select = input.nextInt();

                    switch (select) {
                        case 1:
                            System.out.print("Para miktarı : ");
                            int yatirilanPara = input.nextInt();

                            if (yatirilanPara > 0) {
                                balance += yatirilanPara;
                                System.out.println("Para yatırma işlemi başarılı.");
                            } else {
                                System.out.println("Geçersiz para miktarı.");
                            }
                            break;

                        case 2:
                            System.out.print("Para miktarı : ");
                            int cekilenPara = input.nextInt();

                            if (cekilenPara > balance) {
                                System.out.println("Bakiye yetersiz.");
                            } else if (cekilenPara <= 0) {
                                System.out.println("Geçersiz para miktarı.");
                            } else {
                                balance -= cekilenPara;
                                System.out.println("Para çekme işlemi başarılı.");
                            }
                            break;

                        case 3:
                            System.out.println("Bakiyeniz : " + balance + " TL");
                            break;

                        case 4:
                            System.out.println("Çıkış yapılıyor...");
                            break;

                        default:
                            System.out.println("Hatalı seçim yaptınız.");
                            break;
                    }

                } while (select != 4);

                System.out.println("Tekrar görüşmek üzere.");
                break;

            } else {
                right--;
                System.out.println("Hatalı kullanıcı adı veya şifre. Tekrar deneyiniz.");

                if (right == 0) {
                    System.out.println("Hesabınız bloke olmuştur lütfen banka ile iletişime geçiniz.");
                } else {
                    System.out.println("Kalan Hakkınız : " + right);
                }
            }
        }

        input.close();
    }
}