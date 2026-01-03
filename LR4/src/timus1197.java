import java.util.Scanner;

public class timus1197 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < n; i++) {
            String position = scanner.nextLine();
            char column = position.charAt(0);
            char row = position.charAt(1);

            int moves = countKnightMoves(column, row);
            System.out.println(moves);
        }

        scanner.close();
    }

    private static int countKnightMoves(char col, char row) {
        int count = 0;

        int[][] moves = {
                {2, 1}, {2, -1}, {-2, 1}, {-2, -1},
                {1, 2}, {1, -2}, {-1, 2}, {-1, -2}
        };

        for (int[] move : moves) {
            int newCol = (col - 'a' + 1) + move[0];
            int newRow = (row - '0') + move[1];

            if (newCol >= 1 && newCol <= 8 && newRow >= 1 && newRow <= 8) {
                count++;
            }
        }

        return count;
    }
}