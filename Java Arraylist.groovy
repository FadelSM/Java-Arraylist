import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read number of lines
        int n = sc.nextInt();
        sc.nextLine(); // consume the rest of the line

        // Create dynamic 2D ArrayList
        ArrayList<ArrayList<Integer>> list = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String line = sc.nextLine();
            String[] parts = line.trim().split(" ");
            int d = Integer.parseInt(parts[0]); // number of integers in this line
            ArrayList<Integer> row = new ArrayList<>();

            for (int j = 1; j <= d; j++) {
                row.add(Integer.parseInt(parts[j]));
            }

            list.add(row);
        }

        // Read number of queries
        int q = sc.nextInt();

        for (int i = 0; i < q; i++) {
            int x = sc.nextInt(); // line number
            int y = sc.nextInt(); // position in line

            // Check bounds
            if (x <= list.size() && x > 0) {
                ArrayList<Integer> row = list.get(x - 1);
                if (y <= row.size() && y > 0) {
                    System.out.println(row.get(y - 1));
                } else {
                    System.out.println("ERROR!");
                }
            } else {
                System.out.println("ERROR!");
            }
        }

        sc.close();
    }
}
