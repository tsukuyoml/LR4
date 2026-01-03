public class ex7{
    public static void main(String[] args) {
        int rows = 5;
        int cols = 5;
        int[][] snake = new int[rows][cols];
        int value = 1;

        for (int i = 0; i < rows; i++) {
            if (i % 2 == 0) {
                for (int j = 0; j < cols; j++) {
                    snake[i][j] = value++;
                }
            } else {
                for (int j = cols - 1; j >= 0; j--) {
                    snake[i][j] = value++;
                }
            }
        }

        System.out.println("Массив, заполненный змейкой:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(snake[i][j] + "\t");
            }
            System.out.println();
        }
    }
}