import java.util.Scanner;

public class FibonacciSerisi {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Fibonacci serisinin eleman sayısını giriniz: ");
        int elemanSayisi = input.nextInt();

        int ilkSayi = 0;
        int ikinciSayi = 1;

        System.out.print(elemanSayisi + " Elemanlı Fibonacci Serisi : ");

        for (int i = 1; i <= elemanSayisi; i++) {
            System.out.print(ilkSayi + " ");

            int sonrakiSayi = ilkSayi + ikinciSayi;
            ilkSayi = ikinciSayi;
            ikinciSayi = sonrakiSayi;
        }

        input.close();
    }
}