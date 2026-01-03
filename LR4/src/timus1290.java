import java.util.*;

public class timus1290 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int[] people = new int[n];

        for (int i = 0; i < n; i++) {
            people[i] = scanner.nextInt();
        }

        Integer[] sortedPeople = new Integer[n];
        for (int i = 0; i < n; i++) {
            sortedPeople[i] = people[i];
        }
        Arrays.sort(sortedPeople, Collections.reverseOrder());

        for (int i = 0; i < n; i++) {
            System.out.println(sortedPeople[i] + 1);
        }

        scanner.close();
    }
}