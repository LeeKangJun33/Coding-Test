import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;

public class DescendingSort {
    //내림차순 정렬(배열을 클래스 형으로 선언)
    public static void main(String[] args) {
        Integer[] A = {5,3,2,4,1};
        Arrays.sort(A, Collections.reverseOrder());
        System.out.println(Arrays.toString(A));
    }
}
