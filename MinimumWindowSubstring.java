
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class MinimumWindowSubstring {

    public static String minWindow(String s, String t) {

        if (t.length() > s.length()) {
            return "";
        }

        Map<Character, Integer> need = new HashMap<>();
        Map<Character, Integer> window = new HashMap<>();

        // Count required character frequencies
        for (char c : t.toCharArray()) {
            need.put(c, need.getOrDefault(c, 0) + 1);
        }

        int left = 0;
        int minLength = Integer.MAX_VALUE;
        int minStart = 0;

        int required = need.size();
        int formed = 0;

        for (int right = 0; right < s.length(); right++) {

            char c = s.charAt(right);

            // Expand the window
            window.put(c, window.getOrDefault(c, 0) + 1);

            // Check required frequency
            if (need.containsKey(c) &&
                    window.get(c).intValue() == need.get(c).intValue()) {
                formed++;
            }

            // Shrink the window while valid
            while (formed == required) {

                int currentLength = right - left + 1;

                // Update minimum window
                if (currentLength < minLength) {
                    minLength = currentLength;
                    minStart = left;
                }

                char leftChar = s.charAt(left);

                window.put(leftChar, window.get(leftChar) - 1);

                if (need.containsKey(leftChar) &&
                        window.get(leftChar) < need.get(leftChar)) {
                    formed--;
                }

                left++;
            }
        }

        return minLength == Integer.MAX_VALUE
                ? ""
                : s.substring(minStart, minStart + minLength);
    }

    public static void main(String[] args) {

        String s = "ADOBECODEBANC";
        String t = "ABC";

        String result = minWindow(s, t);

        System.out.println("String s: " + s);
        System.out.println("String t: " + t);
        System.out.println("Minimum Window Substring: " + result);
    }
}
