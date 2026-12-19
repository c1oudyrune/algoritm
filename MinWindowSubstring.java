import java.util.HashMap;
import java.util.Map;

public class MinWindowSubstring {

    public String minWindow(String source, String target) {
        if (source.isEmpty() || target.isEmpty() || source.length() < target.length()) {
            return "";
        }

        int[] need = new int[128];
        for (int i = 0; i < target.length(); i++) {
            need[target.charAt(i)]++;
        }

        int required = 0;
        for (int count : need) {
            if (count > 0) {
                required++;
            }
        }

        int[] have = new int[128];
        int matched = 0;
        int left = 0;
        int bestLeft = 0;
        int bestLen = Integer.MAX_VALUE;

        for (int right = 0; right < source.length(); right++) {
            char c = source.charAt(right);
            have[c]++;
            if (need[c] > 0 && have[c] == need[c]) {
                matched++;
            }

            while (matched == required) {
                int currentLen = right - left + 1;
                if (currentLen < bestLen) {
                    bestLen = currentLen;
                    bestLeft = left;
                }

                char popped = source.charAt(left);
                have[popped]--;
                if (need[popped] > 0 && have[popped] < need[popped]) {
                    matched--;
                }
                left++;
            }
        }

        return bestLen == Integer.MAX_VALUE ? "" : source.substring(bestLeft, bestLeft + bestLen);
    }

    public static void main(String[] args) {
        MinWindowSubstring solution = new MinWindowSubstring();

        System.out.println("Тест 1: \"" + solution.minWindow("ADOBECODEBANC", "ABC") + "\" (ожидается \"BANC\")");

        System.out.println("Тест 2: \"" + solution.minWindow("a", "aa") + "\" (ожидается \"\")");

        System.out.println("Тест 3: \"" + solution.minWindow("AAABBC", "AABC") + "\" (ожидается \"AABBC\")");

        System.out.println("Тест 4: \"" + solution.minWindow("a", "a") + "\" (ожидается \"a\")");

        System.out.println("Тест 5: \"" + solution.minWindow("aa", "aa") + "\" (ожидается \"aa\")");
    }
}