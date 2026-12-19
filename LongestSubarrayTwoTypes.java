import java.util.HashMap;
import java.util.Map;

public class LongestSubarrayTwoTypes {

    public int totalFruit(int[] items) {
        Map<Integer, Integer> count = new HashMap<>();
        int left = 0;
        int best = 0;

        for (int right = 0; right < items.length; right++) {
            count.merge(items[right], 1, Integer::sum);

            while (count.size() > 2) {
                int leftValue = items[left];
                int newCount = count.get(leftValue) - 1;
                if (newCount == 0) {
                    count.remove(leftValue);
                } else {
                    count.put(leftValue, newCount);
                }
                left++;
            }

            best = Math.max(best, right - left + 1);
        }
        return best;
    }

    public static void main(String[] args) {
        LongestSubarrayTwoTypes solution = new LongestSubarrayTwoTypes();

        int[] t1 = {1, 2, 1};
        System.out.println("Тест 1: " + solution.totalFruit(t1) + " (ожидается 3)");

        int[] t2 = {0, 1, 2, 2};
        System.out.println("Тест 2: " + solution.totalFruit(t2) + " (ожидается 3)");

        int[] t3 = {1, 2, 3, 2, 2};
        System.out.println("Тест 3: " + solution.totalFruit(t3) + " (ожидается 4)");

        int[] t4 = {};
        System.out.println("Тест 4: " + solution.totalFruit(t4) + " (ожидается 0)");
    }
}