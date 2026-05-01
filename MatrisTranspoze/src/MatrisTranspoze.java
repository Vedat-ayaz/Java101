public class MatrisTranspoze {
    public static void main(String[] args) {

        int[][] matrix = {
                {2, 3, 4},
                {5, 6, 4}
        };

        int row = matrix.length;
        int col = matrix[0].length;

        int[][] transpose = new int[col][row];

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                transpose[j][i] = matrix[i][j];
            }
        }

        System.out.println("Matris : ");
        printMatrix(matrix);

        System.out.println("Transpoze : ");
        printMatrix(transpose);
    }

    static void printMatrix(int[][] arr) {
        for (int[] row : arr) {
            for (int value : row) {
                System.out.print(value + "    ");
            }
            System.out.println();
        }
    }
}