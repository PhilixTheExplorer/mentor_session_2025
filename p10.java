import java.util.Scanner;

public class p10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String str1 = sc.nextLine().trim();

        String str2 = sc.nextLine().trim();

        boolean isEqual = str1.equals(str2);

        System.out.println(isEqual);

        sc.close();
    }
}
