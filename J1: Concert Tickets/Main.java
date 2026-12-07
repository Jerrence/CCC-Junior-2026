// https://cccgrader.com/getproblem.php?fid=1408915&authcode=c7e30abf915a9a8625905bc8a7f3a9fd

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // number of tickets Besa bought
        int b = scanner.nextInt();
        // total amount of tickets for sale
        int t = scanner.nextInt();
        // amount of tickets that others have bought
        int p = scanner.nextInt();

        int remaining = t - (p + b);

        if (remaining >= 0) {
            System.out.println("Y " + remaining);
        } else {
            System.out.println("N");
        }

        scanner.close();
    }
}
