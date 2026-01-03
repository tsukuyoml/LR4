import java.util.Random;

public class ex6 {
    public static void main(String[] args) {
        Random rand = new Random();
        int rows = 4;
        int cols = 6;

        int[][] original = new int[rows][cols];
        System.out.println("Исходный массив:");

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                original[i][j] = rand.nextInt(100);
                System.out.print(original[i][j] + "\t");
            }
            System.out.println();
        }

        int rowToRemove = rand.nextInt(rows);
        int colToRemove = rand.nextInt(cols);

        System.out.println("\nУдаляем строку " + rowToRemove + " и столбец " + colToRemove);

        int[][] newArray = new int[rows - 1][cols - 1];

        int newRow = 0;
        for (int i = 0; i < rows; i++) {
            if (i == rowToRemove) continue;

            int newCol = 0;
            for (int j = 0; j < cols; j++) {
                if (j == colToRemove) continue;

                newArray[newRow][newCol] = original[i][j];
                newCol++;
            }
            newRow++;
        }

        System.out.println("\nМассив после удаления:");
        for (int i = 0; i < rows - 1; i++) {
            for (int j = 0; j < cols - 1; j++) {
                System.out.print(newArray[i][j] + "\t");
            }
            System.out.println();
        }
    }
}