import java.util.Arrays;

public class DescendingSort2 {
    public static void main(String[] args) {
        int[] A = {5,3,2,4,1};
        negate(A);
        Arrays.sort(A);
        negate(A);
        System.out.println(Arrays.toString(A));
    }
    static void negate(int[] temp){
        for (int i = 0; i < temp.length; i++) {
            temp[i]*= -1;
        }
    }

    /**
     * 먼저 모든 데이터를 음수로 바꾼뒤 Arrays.sort()함수로 오름차순 정렬을 수행
     * 다시 부호를 되돌려 원하는 내리차순 형태로 만드는 기법
     */
}
