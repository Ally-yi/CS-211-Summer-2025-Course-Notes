package CS211.week4;
import java.util.ArrayList;

public class SerachingBigOExample {
    public static void main(String[] args) {
        ArrayList<Integer> AL = new ArrayList<>();
        int n = 10000000;
        for (int i = 0; i < n; i++) {
            AL.add(i);
        }

        // 删除中间元素
        int index2remove = n / 2;

        double startTime = System.currentTimeMillis();
        AL.remove(index2remove);
        double endTime = System.currentTimeMillis();

        System.out.println("Time to remove element: " + (endTime - startTime) + " ms");
    }
}
