import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ThreeSum {

    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        if (nums.length < 3) {
            return result;
        }

        Arrays.sort(nums);

        for (int i = 0; i < nums.length - 2; i++) {
            // Пропускаем одинаковые значения первого элемента.
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            int left = i + 1;
            int right = nums.length - 1;

            while (left < right) {
                long sum = (long) nums[i] + nums[left] + nums[right];
                if (sum == 0) {
                    result.add(Arrays.asList(nums[i], nums[left], nums[right]));
                    left++;
                    right--;
                    // Пропускаем одинаковые значения, чтобы не дублировать тройки.
                    while (left < right && nums[left] == nums[left - 1]) {
                        left++;
                    }
                    while (left < right && nums[right] == nums[right + 1]) {
                        right--;
                    }
                } else if (sum < 0) {
                    left++;
                } else {
                    right--;
                }
            }
        }
        return result;
    }

    public static void main(String[] args) {
        ThreeSum solution = new ThreeSum();

        int[] t1 = {-1, 0, 1, 2, -1, -4};
        System.out.println("Тест 1: " + solution.threeSum(t1) + " (ожидается [[-1, -1, 2], [-1, 0, 1]])");

        int[] t2 = {0, 0, 0, 0};
        System.out.println("Тест 2: " + solution.threeSum(t2) + " (ожидается [[0, 0, 0]])");

        int[] t3 = {1, 2, -2, -1};
        System.out.println("Тест 3: " + solution.threeSum(t3) + " (ожидается [])");

        int[] t4 = {0};
        System.out.println("Тест 4: " + solution.threeSum(t4) + " (ожидается [])");
    }
}