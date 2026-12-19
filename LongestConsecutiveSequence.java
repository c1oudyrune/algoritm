import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class LongestConsecutiveSequence {

    public int longestConsecutive(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }

        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }

        int best = 0;
        for (int num : nums) {
            // Начинаем считать только от начала последовательности.
            if (set.contains(num - 1)) {
                continue;
            }
            int current = num;
            int length = 1;
            while (set.contains(current + 1)) {
                current++;
                length++;
            }
            if (length > best) {
                best = length;
            }
        }
        return best;
    }

    public static void main(String[] args) {
        LongestConsecutiveSequence solution = new LongestConsecutiveSequence();

        int[] t1 = {100, 4, 200, 1, 3, 2};
        System.out.println("Тест 1: " + solution.longestConsecutive(t1) + " (ожидается 4)");

        int[] t2 = {0, 3, 7, 2, 5, 8, 4, 6, 0, 1};
        System.out.println("Тест 2: " + solution.longestConsecutive(t2) + " (ожидается 9)");

        int[] t3 = {};
        System.out.println("Тест 3: " + solution.longestConsecutive(t3) + " (ожидается 0)");

        int[] t4 = {1, 2, 0, 1};
        System.out.println("Тест 4: " + solution.longestConsecutive(t4) + " (ожидается 3)");
    }
}