import java.util.Scanner;

public class UcgenHesaplama {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Dik üçgen için kenarlar
        System.out.print("1. dik kenarı giriniz: ");
        double a = input.nextDouble();

        System.out.print("2. dik kenarı giriniz: ");
        double b = input.nextDouble();

        // Hipotenüs hesaplama
        double c = Math.sqrt(a * a + b * b);

        System.out.println("Hipotenüs: " + c);

        // Üçgen alanı için 3 kenar (a, b, c kullanıyoruz)
        double u = (a + b + c) / 2;

        double alan = Math.sqrt(u * (u - a) * (u - b) * (u - c));

        System.out.println("Üçgenin Alanı: " + alan);
    }
}