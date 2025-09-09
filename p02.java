import java.util.Scanner;

public class p02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int input = sc.nextInt();
        sc.close();

        for (int i = input; i >= 1; i--) {
            System.out.print(i + " ");
        }

    }
}
