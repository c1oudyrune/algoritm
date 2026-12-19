public class MaxAreaContainer {

    public long maxArea(int[] height) {
        int left = 0;
        int right = height.length - 1;
        long best = 0;

        while (left < right) {
            long width = right - left;
            long current = width * Math.min(height[left], height[right]);
            best = Math.max(best, current);

            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }
        return best;
    }

    public static void main(String[] args) {
        MaxAreaContainer solution = new MaxAreaContainer();

        int[] t1 = {1, 8, 6, 2, 5, 4, 8, 3, 7};
        System.out.println("Тест 1: " + solution.maxArea(t1) + " (ожидается 49)");

        int[] t2 = {1, 1};
        System.out.println("Тест 2: " + solution.maxArea(t2) + " (ожидается 1)");

        int[] t3 = {4, 3, 2, 1, 4};
        System.out.println("Тест 3: " + solution.maxArea(t3) + " (ожидается 16)");

        int[] t4 = {1, 2, 1};
        System.out.println("Тест 4: " + solution.maxArea(t4) + " (ожидается 2)");
    }
}