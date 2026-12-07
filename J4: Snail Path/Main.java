// https://cccgrader.com/getproblem.php?fid=1408918&authcode=647834afef2893b9303027584199765b

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int movements = scanner.nextInt();

        // HashSet will help up keep track of x and y values
        HashSet<String> grid = new HashSet<>();
        // coordinates starting at x: 0 y: 0
        grid.add("0_0");

        int visited = 0;
        int x = 0;
        int y = 0;

        for (int i = 0; i < movements; i++) {
            String input = scanner.next();

            char direction = input.charAt(0);
            int steps = Integer.parseInt(input.substring(1));

            for (int j = 0; j < steps; j++) {
                switch (direction) {
                    case 'N':
                        y++;
                        break;
                    case 'S':
                        y--;
                        break;
                    case 'E':
                        x++;
                        break;
                    case 'W':
                        x--;
                        break;
                }

                String position = x + "_" + y;

                // checks if this position is already in the HashSet
                if (grid.contains(position)) {
                    visited++;
                } else {
                    // adds the new position to the HashSet
                    grid.add(position);
                }
            }
        }

        System.out.println(visited);
        
        scanner.close();
    }
}
