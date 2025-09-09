import java.util.Scanner;

public class p17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a = 0;
        int b = 1;
        if (n >= 0) {
            System.out.print(a + " ");
        }
        while (b <= n) {
            System.out.print(b + " ");
            int next = a + b;
            a = b;
            b = next;
        }
        sc.close();
    }
}
