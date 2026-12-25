import java.util.Scanner;

public class HowToUseNextLine {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        sc.nextLine();
        for (int i = 1; i <= n; i++) {
            String msg = sc.nextLine();
            System.out.printf("round %d: msg = %s, length: %d\n", i, msg, msg.length());
        }
    }
}
