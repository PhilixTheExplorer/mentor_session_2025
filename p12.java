import java.util.Scanner;

public class p12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String input = sc.nextLine();

        char ch = sc.next().charAt(0);

        int firstIndex = input.indexOf(ch);
        int lastIndex = input.lastIndexOf(ch);

        if (firstIndex != -1) {
            System.out.println("First occurrence: " + firstIndex);
            System.out.println("Last occurrence: " + lastIndex);
        } else {
            System.out.println("Character not found.");
        }

        sc.close();
    }
}
