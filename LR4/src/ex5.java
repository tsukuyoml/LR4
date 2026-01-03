import java.util.Random;

public class ex5{
    public static void main(String[] args) {
        Random rand = new Random();
        int originalRows = 3;
        int originalCols = 5;

        int[][] original = new int[originalRows][originalCols];
        System.out.println("Исходный массив (" + originalRows + "x" + originalCols + "):");

        for (int i = 0; i < originalRows; i++) {
            for (int j = 0; j < originalCols; j++) {
                original[i][j] = rand.nextInt(100);
                System.out.print(original[i][j] + "\t");
            }
            System.out.println();
        }

        int[][] transposed = new int[originalCols][originalRows];

        for (int i = 0; i < originalRows; i++) {
            for (int j = 0; j < originalCols; j++) {
                transposed[j][i] = original[i][j];
            }
        }

        System.out.println("\nТранспонированный массив (" + originalCols + "x" + originalRows + "):");
        for (int i = 0; i < originalCols; i++) {
            for (int j = 0; j < originalRows; j++) {
                System.out.print(transposed[i][j] + "\t");
            }
            System.out.println();
        }
    }
}