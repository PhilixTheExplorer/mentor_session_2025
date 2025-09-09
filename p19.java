import java.util.Scanner;

public class p19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double number = sc.nextDouble();

        // Calculate square root and absolute value
        double sqrtValue = Math.sqrt(number);
        double absValue = Math.abs(number);

        // Print the results
        System.out.println("Square root: " + sqrtValue);
        System.out.println("Absolute value: " + absValue);
        sc.close();
    }
}
