import java.util.Scanner;

public class Taksimetre {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Gidilen mesafeyi (KM) giriniz: ");
        double km = input.nextDouble();

        double acilisUcreti = 10;
        double kmBasiUcret = 2.20;

        double toplamUcret = acilisUcreti + (km * kmBasiUcret);

        // Minimum ücret kontrolü
        if (toplamUcret < 20) {
            toplamUcret = 20;
        }

        System.out.println("Toplam Tutar: " + toplamUcret + " TL");
    }
}