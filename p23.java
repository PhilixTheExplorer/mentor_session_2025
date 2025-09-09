import java.util.Scanner;

public class p23 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int year = sc.nextInt();
        sc.close();

        int century = (year + 99) / 100;

        String suffix = switch (century % 100) {
            case 11, 12, 13 -> "th"; // special cases
            default -> switch (century % 10) {
                case 1 -> "st";
                case 2 -> "nd";
                case 3 -> "rd";
                default -> "th";
            };
        };

        System.out.println(century + suffix);
    }
}
