import java.util.Arrays;
import java.util.Scanner;

public class CharWatch1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char char1 = sc.next().charAt(0);
        char char2 = sc.next().charAt(0);
        char char3 = sc.next().charAt(0);
        sc.nextLine();
        String msg = sc.nextLine();

        int[] counts = new int[4];
        /*
        0 = char1
        1 = char2
        2 = char3
        3 = invalid
        */

        int N = sc.nextInt();
        for (int n = 0; n < N; n++) {
            int idx = sc.nextInt() - 1;
            if (idx < 0 || msg.length() <= idx) {
                counts[3]++;
                System.out.println("invalid"); // debug
                System.out.println(Arrays.toString(counts)); // debug
                continue;
            }
            int thisChar = msg.charAt(idx);
            if (thisChar == char1) {
                counts[0]++;
                System.out.println(thisChar + " char1"); // debug
            } else if (thisChar == char2) {
                counts[1]++;
                System.out.println(thisChar + " char2"); // debug
            } else if (thisChar == char3) {
                counts[2]++;
                System.out.println(thisChar + " char3"); // debug
            }
            System.out.println(Arrays.toString(counts)); // debug
        }
        for (int i = 0; i < counts.length; i++) {
            System.out.println(counts[i]);
        }
    }
}
