import java.util.Arrays;
import java.util.Scanner;

public class CharWatch1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char c1 = sc.next().charAt(0);
        char c2 = sc.next().charAt(0);
        char c3 = sc.next().charAt(0);

        int[] counts = new int[4];
        /*
        0 = ตัวอักษรที่ 1 (c1)
        1 = ตัวอักษรที่ 1 (c2)
        2 = ตัวอักษรที่ 1 (c3)
        3 = ผิดพลาด
        */

        String text = sc.next();
        int N = sc.nextInt();
        for (int n = 0; n < N; n++) {
            int i = sc.nextInt() - 1;
            if (i < 0 || text.length() <= i) {
                counts[3]++;
                continue;
            }
            char c = text.charAt(i);
            if (c == c1) {
                counts[0]++;
            } else if (c == c2) {
                counts[1]++;
            } else if (c == c3) {
                counts[2]++;
            }
        }
        for (int i = 0; i < counts.length; i++) {
            System.out.println(counts[i]);
        }
    }
}
