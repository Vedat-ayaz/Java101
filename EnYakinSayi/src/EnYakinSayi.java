import java.util.Scanner;

public class EnYakinSayi {
    public static void main(String[] args) {

        int[] list = {15, 12, 788, 1, -1, -778, 2, 0};

        Scanner input = new Scanner(System.in);

        System.out.print("Girilen Sayı : ");
        int number = input.nextInt();

        int nearestSmall = list[0];
        int nearestBig = list[0];

        for (int i : list) {
            if (i < number) {
                nearestSmall = i;
                break;
            }
        }

        for (int i : list) {
            if (i > number) {
                nearestBig = i;
                break;
            }
        }

        for (int i : list) {
            if (i < number && i > nearestSmall) {
                nearestSmall = i;
            }

            if (i > number && i < nearestBig) {
                nearestBig = i;
            }
        }

        System.out.println("Girilen sayıdan küçük en yakın sayı : " + nearestSmall);
        System.out.println("Girilen sayıdan büyük en yakın sayı : " + nearestBig);

        input.close();
    }
}