import java.util.Scanner;

public class Unique {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] arr = new int[10]; // new int[N] ::: 1 <= N <= 10
        int count = 0; // จำนวน ของเลขที่ไม่ซ้ำ ณ ปัจจุบัน
        for (int i = 0; i < N; i++) {
            int x = sc.nextInt();

            boolean isDup = false;
            for (int j = 0; j < count; j++) {
                if (arr[j] == x) {
                    isDup = true;
                    break;
                }
            }
            if (!isDup) {
                arr[count] = x;
                count++;
            }

            // System.out.print("arr: ");
            // for (int j = 0; j < count; j++) {
            // System.out.print(arr[j] + " ");
            // }
            // System.out.println();
        
        }
        for (int j = 0; j < count; j++) {
            System.out.print(arr[j] + " ");
        }
    }
}