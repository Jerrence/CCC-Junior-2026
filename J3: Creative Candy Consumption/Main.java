// https://cccgrader.com/getproblem.php?fid=1408917&authcode=80bbebd12d7cec9917eda7268a5671c6

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        String ngoc = scanner.nextLine();
        String minh = scanner.nextLine();

        int ngocIndex = 0;
        int minhIndex = 0;

        int ngocTotal = 0;
        int minhTotal = 0;

        while (ngocIndex != ngoc.length() && minhIndex != minh.length()) {
            if (ngoc.charAt(ngocIndex) == minh.charAt(minhIndex)) {
                ngocTotal++;
                minhTotal++;
                ngocIndex++;
                minhIndex++;
            } else {
                if (ngoc.charAt(ngocIndex) == 'R' && minh.charAt(minhIndex) == 'G' ||
                    ngoc.charAt(ngocIndex) == 'G' && minh.charAt(minhIndex) == 'B' ||
                    ngoc.charAt(ngocIndex) == 'B' && minh.charAt(minhIndex) == 'R') {
                        ngocTotal++;
                        
                        minhIndex++;
                } else {
                    minhTotal++;
                    
                    ngocIndex++;
                }
            }
        }

        int ngocLeftover = 0;
        int minhLeftover = 0;

        while (ngocIndex != ngoc.length()) {
            ngocLeftover++;
            ngocIndex++;
        }

        while (minhIndex != minh.length()) {
            minhLeftover++;
            minhIndex++;
        }

        System.out.println(ngocTotal + ngocLeftover);
        System.out.println(minhTotal + minhLeftover);

        scanner.close();
    }
}