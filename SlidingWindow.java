import java.util.HashMap;
import java.util.Map;

public class SlidingWindow {
    static long maxWindowSum(int[] values, int width) {
        if (width < 1 || width > values.length) {
            throw new IllegalArgumentException("Width must be between 1 and the array length");
        }
        long sum = 0;
        for (int i = 0; i < width; i++) {
            sum += values[i];
        }
        long best = sum;
        for (int right = width; right < values.length; right++) {
            sum -= values[right - width];
            sum += values[right];
            best = Math.max(best, sum);
        }
        return best;
    }

    static int longestUniqueSubstringLength(String text) {
        Map<Integer, Integer> lastSeen = new HashMap<>();
        int left = 0;
        int right = 0;
        int best = 0;
        for (int offset = 0; offset < text.length(); right++) {
            int symbol = text.codePointAt(offset);
            offset += Character.charCount(symbol);
            Integer previous = lastSeen.put(symbol, right);
            if (previous != null && previous >= left) {
                left = previous + 1;
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(maxWindowSum(new int[] {2, 1, 5, 1, 3, 2}, 3));
        System.out.println(longestUniqueSubstringLength("abba"));
    }
}
