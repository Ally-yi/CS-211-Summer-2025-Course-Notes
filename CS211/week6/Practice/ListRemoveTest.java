package CS211.week6.Practice;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Random;

public class ListRemoveTest {

    static int howManyTests = 5;
    static int howManyData = 80000;

    static ArrayList<String> AL = new ArrayList<>();
    static LinkedList<String> LL = new LinkedList<>();
    static Random rand = new Random();

    public static void initialization() {
        AL.clear();
        LL.clear();
        for (int i = 0; i < howManyData; i++) {
            String value = Integer.toString(i);
            AL.add(value);
            LL.add(value);
        }
    }


    public static void remove() {
        double TimeRemove_ArrayList = 0.0;
        double TimeRemove_LinkedList = 0.0;

        for (int i = 0; i < howManyData; i++) {
            int size = howManyData - i;
            int index2remove = rand.nextInt(size);

            double startTime = System.currentTimeMillis();
            AL.remove(index2remove);
            double endTime = System.currentTimeMillis();
            TimeRemove_ArrayList += (endTime - startTime);

            startTime = System.currentTimeMillis();
            LL.remove(index2remove);
            endTime = System.currentTimeMillis();
            TimeRemove_LinkedList += (endTime - startTime);
        }


        System.out.println("Removed: "+howManyData);
        System.out.printf("ArrayList: %.3f Sec\n",TimeRemove_ArrayList / 1000.0);
        System.out.printf("LinkedList: %.3f Sec\n", TimeRemove_LinkedList / 1000.0);
        System.out.printf("ArrayList's processing time is %.1f%% of LinkedList\n",
                (TimeRemove_ArrayList / TimeRemove_LinkedList) * 100);
    }

    public static void main(String[] args) {
        for (int i = 1; i <= howManyTests; i++) {
            initialization();
            System.out.printf("\nTest: %d\n", i);
            remove();
        }
    }
}
