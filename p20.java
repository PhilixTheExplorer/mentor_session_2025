import java.util.Scanner;

public class p20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        System.out.println("Length: " + s.length());
        System.out.println("Length is " + (s.length() % 2 == 0 ? "even" : "odd"));
        sc.close();
    }
}
