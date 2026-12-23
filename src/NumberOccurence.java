import java.util.Scanner;

public class NumberOccurence {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] arr = new int[N+1]; // ช่อง 0 ไม่ใช้
        for (int i = 1; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        // ...
    }
}
