// https://cccgrader.com/getproblem.php?fid=1408919&authcode=9bd1c1e01975465c44a1850eede95a1a

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // number of parking lots
        int n = scanner.nextInt();
        // number of lights
        int l = scanner.nextInt();
        // number of parking lots that are questioned
        int q = scanner.nextInt();

        // this array keeps track of where the illumination starts and stops
        int c[] = new int[n + 1];
        // keeps track of whether of not a parking lot is illuminated
        boolean[] light = new boolean[n + 1];

        for (int i = 0; i < l; i++) {
            // parking number that has a light on top of it
            int pi = scanner.nextInt();
            // the spread of the light
            int si = scanner.nextInt();

            int start = pi - si;
            int end = pi + si;
            
            // if start goes out of bounds, set it to 1
            if (start < 1) {
                start = 1;
            }

            // this will indicate that the start of the spread is +1
            c[start]++;

            // end can actually go out of bounds, so we prevent this by using end only if its less than the number of lots
            if (end < n) {
                // all the lots from start BEFORE the end (valued as -1) is illuminated
                c[end + 1]--;
            }
        }

        // keeps track of how many lights are illuminating a parking spot
        int r = 0;

        // we start at index 1 since we are not using index 0; index 1 = lot 1, index 2 = lot 2, etc...
        for (int i = 1; i < n + 1; i++) {
            // if c[i] is +1 (start) it will add one to r, meaning that there is light over this lot
            // if c[i] is -1 (end) the value will be back to 0, meaning that there is no light over this lot
            r += c[i];

            if (r > 0) {
                // there is light on this parking space if r is +1 or higher, it can be higher than 1 since the light can overlap
                light[i] = true;
            }
        }

        for (int i = 0; i < q; i++) {
            // questionedLot = a lot index
            int questionedLot = scanner.nextInt();

            // all illuminated parking lots should equal true
            if (light[questionedLot]) {
                System.out.println("Y");
            } else {
                System.out.println("N");
            }
        }

        scanner.close();
    }
}