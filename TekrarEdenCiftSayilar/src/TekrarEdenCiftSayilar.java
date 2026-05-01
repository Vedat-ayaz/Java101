public class TekrarEdenCiftSayilar {
    public static void main(String[] args) {

        int[] numbers = {3, 7, 3, 2, 9, 10, 2, 10, 21, 1, 33, 9, 1};

        System.out.println("Tekrar eden çift sayılar:");

        for (int i = 0; i < numbers.length; i++) {

            if (numbers[i] % 2 == 0 && isRepeated(numbers, i) && !isPrinted(numbers, i)) {
                System.out.println(numbers[i]);
            }
        }
    }

    static boolean isRepeated(int[] arr, int index) {
        for (int i = index + 1; i < arr.length; i++) {
            if (arr[index] == arr[i]) {
                return true;
            }
        }
        return false;
    }

    static boolean isPrinted(int[] arr, int index) {
        for (int i = 0; i < index; i++) {
            if (arr[index] == arr[i]) {
                return true;
            }
        }
        return false;
    }
}