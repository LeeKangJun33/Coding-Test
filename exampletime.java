public class exampletime {
    public static void main(String[] args) {

      /* 연산횟수 = N
      *  int N = 100000;
        int cnt = 0;
        for (int i = 0; i < N; i++) {
            System.out.println("연산횟수:"+ cnt ++);
        }
       **/

        /* 연산횟수 = 3N
        int N = 10000;
        int cnt = 0;
        for (int i = 0; i < N; i++) {
            System.out.println("연산횟수:" + cnt++);
        }
        for (int i = 0; i < N; i++) {
            System.out.println("연산횟수:" + cnt++);
        }
        for (int i = 0; i < N; i++) {
            System.out.println("연산횟수:" + cnt++);
        }
        두 코드 모두 시간복잡도는 O(n) 으로 같음
         */

        int N = 10000;
        int cnt = 0;
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                System.out.println("연산횟수:" + cnt++);
            }
        }
    }
}
