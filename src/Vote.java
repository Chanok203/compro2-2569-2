import java.util.Scanner;

public class Vote {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int K = sc.nextInt();
        int[] scores = new int[N + 1];
        for (int k = 0; k < K; k++) {
            int n = sc.nextInt();
            scores[n] += 1;

            // for (int i = 1; i <= N; i++) {
            //     System.out.print(scores[i] + " ");
            // }
            // System.out.println();

        }

        int max = -1;
        int maxIdx = -1;
        for (int i = 1; i <= N; i++) {
            if (scores[i] > max) {
                max = scores[i];
                maxIdx = i;
            }
        }

        System.out.println(maxIdx);
        System.out.println(max);

    }
}
