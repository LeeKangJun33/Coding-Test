import java.util.Scanner;

public class Debug {
    //디버깅 - 배열에서 주어진 범위의 합
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int testcase = sc.nextInt();
        int answer = 0;
        int A[] = new int[10001];
        int S[] = new int[10001];
        for (int i = 0; i < 10000; i++) {
            A[i] = (int)(Math.random() * Integer.MAX_VALUE);
            S[i] = S[i-1] + A[i];
        }

        for (int t =1; t < testcase; t++) {
            int query = sc.nextInt();
            for (int i =0; i<query; i++) {
                int start = sc.nextInt();
                int end = sc.nextInt();
                answer += S[end] - S[start -1];
                System.out.println(testcase + "" + answer);
            }
        }
    }
}
