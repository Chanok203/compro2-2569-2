import java.util.Scanner;

public class CharCount1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String msg = sc.next();
        int[] counts = new int[100];
        for (int i = 0; i < msg.length(); i++) {
            char c = msg.charAt(i);
            int code = (int) c;
            System.out.println(c + " " + code); // debug
            counts[code]++;
        }

        // ----- debug ----- 
        for (int i = 'A'; i <= 'Z'; i++) {
            System.out.print( (char) i  + " ");
        }
        System.out.println();
        for (int i = 'A'; i <= 'Z'; i++) {
            System.out.print( counts[i]  + " ");
        }
        System.out.println();
        // ------ end debug ----- 

        for (int i = 'A'; i <= 'Z'; i++) {
            if (counts[i] > 0) {
                String line = (char) i + " " + counts[i];
                System.out.println(line);
            }
        }
    }
}
