import java.util.Scanner;

public class p21 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int decimal = sc.nextInt();
        sc.close();

        // Edge case: if input is 0
        if (decimal == 0) {
            System.out.println("0");
            return;
        }

        String binary = "";
        while (decimal > 0) {
            int remainder = decimal % 2;
            binary = remainder + binary; // Prepend remainder to binary string
            decimal = decimal / 2;
        }

        System.out.println(binary);
    }
}
