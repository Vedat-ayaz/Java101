import java.util.Random;
import java.util.Scanner;

public class MineSweeper {

    int row;
    int col;
    int mineCount;
    int openedCellCount = 0;

    String[][] mineMap;
    String[][] gameMap;

    Scanner input = new Scanner(System.in);
    Random random = new Random();

    public MineSweeper() {
        createBoardSize();
        this.mineCount = (this.row * this.col) / 4;
        this.mineMap = new String[this.row][this.col];
        this.gameMap = new String[this.row][this.col];

        prepareMaps();
        placeMines();
    }

    public void createBoardSize() {
        while (true) {
            System.out.print("Satır sayısını giriniz : ");
            this.row = input.nextInt();

            System.out.print("Sütun sayısını giriniz : ");
            this.col = input.nextInt();

            if (this.row >= 2 && this.col >= 2) {
                break;
            }

            System.out.println("Matris boyutu en az 2x2 olmalıdır. Tekrar deneyiniz.");
        }
    }

    public void prepareMaps() {
        for (int i = 0; i < this.row; i++) {
            for (int j = 0; j < this.col; j++) {
                this.mineMap[i][j] = "-";
                this.gameMap[i][j] = "-";
            }
        }
    }

    public void placeMines() {
        int placedMine = 0;

        while (placedMine < this.mineCount) {
            int randomRow = random.nextInt(this.row);
            int randomCol = random.nextInt(this.col);

            if (!this.mineMap[randomRow][randomCol].equals("*")) {
                this.mineMap[randomRow][randomCol] = "*";
                placedMine++;
            }
        }
    }

    public void run() {
        System.out.println("Mayınların Konumu");
        printMap(this.mineMap);

        System.out.println("===========================");
        System.out.println("Mayın Tarlası Oyuna Hoşgeldiniz !");
        printMap(this.gameMap);

        while (true) {
            System.out.print("Satır Giriniz : ");
            int selectedRow = input.nextInt();

            System.out.print("Sütun Giriniz : ");
            int selectedCol = input.nextInt();

            if (!isInBounds(selectedRow, selectedCol)) {
                System.out.println("Geçersiz koordinat girdiniz. Tekrar deneyiniz.");
                continue;
            }

            if (!this.gameMap[selectedRow][selectedCol].equals("-")) {
                System.out.println("Bu koordinat daha önce seçildi, başka bir koordinat girin.");
                continue;
            }

            if (this.mineMap[selectedRow][selectedCol].equals("*")) {
                System.out.println("Game Over!!");
                System.out.println("===========================");
                break;
            }

            int mineAround = countMinesAround(selectedRow, selectedCol);
            this.gameMap[selectedRow][selectedCol] = String.valueOf(mineAround);
            this.openedCellCount++;

            System.out.println("===========================");

            if (isWin()) {
                System.out.println("Oyunu Kazandınız !");
                printMap(this.gameMap);
                System.out.println("===========================");
                break;
            }

            printMap(this.gameMap);
        }
    }

    public boolean isInBounds(int selectedRow, int selectedCol) {
        return selectedRow >= 0 &&
                selectedRow < this.row &&
                selectedCol >= 0 &&
                selectedCol < this.col;
    }

    public int countMinesAround(int selectedRow, int selectedCol) {
        int count = 0;

        for (int i = selectedRow - 1; i <= selectedRow + 1; i++) {
            for (int j = selectedCol - 1; j <= selectedCol + 1; j++) {

                if (i == selectedRow && j == selectedCol) {
                    continue;
                }

                if (isInBounds(i, j) && this.mineMap[i][j].equals("*")) {
                    count++;
                }
            }
        }

        return count;
    }

    public boolean isWin() {
        int safeCellCount = (this.row * this.col) - this.mineCount;
        return this.openedCellCount == safeCellCount;
    }

    public void printMap(String[][] map) {
        for (int i = 0; i < map.length; i++) {
            for (int j = 0; j < map[i].length; j++) {
                System.out.print(map[i][j] + " ");
            }
            System.out.println();
        }
    }
}