// https://cccgrader.com/getproblem.php?fid=1408916&authcode=a49739f3c51de9837e6c953a0297488e

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int total = 0;
        int max = 0;
        int min = 10;

        for (int i = 0; i < 5; i++) {
            int score = scanner.nextInt();

            total += score;

            if (score >= max) {
                max = score;
            }

            if (score <= min) {
                min = score;
            }
        }

        int d = scanner.nextInt();

        System.out.println((total - min - max) * d);
    }
}
