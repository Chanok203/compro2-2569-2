import java.util.Scanner;

public class Unique {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] arr = new int[N];
        int count = 0;
        for (int i = 0; i < N; i++) {
            int n = sc.nextInt();
            boolean isDup = false;
            for (int j = 0; j < count; j++) {
                if (arr[j] == n) {
                    isDup = true;
                    break;
                }
            }
            if (!isDup) {
                arr[count] = n;
                count++;
            }
        }

        for (int i = 0; i < count; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}
