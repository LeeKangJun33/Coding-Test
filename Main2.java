import java.util.ArrayList;
import java.util.Collections;

public class Main2 {
    public static void main(String[] args) {
        ArrayList<Score> myarr = new ArrayList<>();
        myarr.add(new Score(80,100));
        myarr.add(new Score(100,50));
        myarr.add(new Score(70,100));
        myarr.add(new Score(80,90));

        Collections.sort(myarr,new ScoreComparator()); //수학점수 기준으로 내림차순
        Collections.sort(myarr); //영어 점수 기준으로 내림차순
        for (Score s : myarr) {
            System.out.println(s.toString());
        }
    }

    /*
    Comparalbe : 정렬 대상 클래스 내부 / 사용 유연성: 한클래당 하나의 정렬 기준만 정의 할수있음
    Comparator : 클래스 외부 별도 정의 / 한 클래스에 여러 개의 정렬 기준을 정의할수있음
     */
}
