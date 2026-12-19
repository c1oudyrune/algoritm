import java.util.HashMap;
import java.util.Map;

public class SubarraySumEqualsK {

    public int subarraySum(int[] nums, long k) {
        Map<Long, Integer> prefixCount = new HashMap<>();
        prefixCount.put(0L, 1);

        long prefix = 0;
        int answer = 0;

        for (int num : nums) {
            prefix += num;
            answer += prefixCount.getOrDefault(prefix - k, 0);
            prefixCount.merge(prefix, 1, Integer::sum);
        }
        return answer;
    }

    public static void main(String[] args) {
        SubarraySumEqualsK solution = new SubarraySumEqualsK();

        int[] t1 = {1, 1, 1};
        System.out.println("Тест 1: " + solution.subarraySum(t1, 2) + " (ожидается 2)");

        int[] t2 = {1, -1, 0};
        System.out.println("Тест 2: " + solution.subarraySum(t2, 0) + " (ожидается 3)");

        int[] t3 = {3, 4, 7, 2, -3, 1, 4, 2};
        System.out.println("Тест 3: " + solution.subarraySum(t3, 7) + " (ожидается 4)");

        int[] t4 = {1};
        System.out.println("Тест 4: " + solution.subarraySum(t4, 0) + " (ожидается 0)");
    }
}