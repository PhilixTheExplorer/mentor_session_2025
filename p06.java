import java.util.Scanner;

public class p06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == 0 // First Row
                        || j == 0 // First Column
                        || i == j // Main Diagonal
                        || i == n - 1 // Last Row
                        || j == n - 1 // Last Column
                        || i + j == n - 1 // Second Diagonal
                )
                    System.out.print("*");
                else
                    System.out.print("-");
            }
            System.out.println();
        }
        sc.close();
    }
}