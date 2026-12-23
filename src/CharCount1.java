import java.util.Scanner;

public class CharCount1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String msg = sc.next();
        int[] counts = new int[26];
        for (int i = 0; i < msg.length(); i++) {
            char c = msg.charAt(i);
            int code = (int) c;
            counts[code - 'A'] += 1;
        }
        for (int i = 0; i < counts.length; i++) {
            if (counts[i] > 0) {
                char c = (char) (i + 'A');
                System.out.println(c + " " + counts[i]);
            }
        }
    }
}