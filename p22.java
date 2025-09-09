import java.util.Scanner;

public class p22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        String s = input.replace(" ", "");
        if (s.length() <= 5) {
            System.out.println("Lower: " + s.toLowerCase());
        } else if (s.length() <= 10) {
            System.out.println("Upper: " + s.toUpperCase());
        } else {
            System.out.println("Substring: " + s.substring(10));
        }
        System.out.println("Before: " + input);
        sc.close();
    }
}
