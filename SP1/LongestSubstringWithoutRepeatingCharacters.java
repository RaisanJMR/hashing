package SP1;
import java.util.HashMap;

public class LongestSubstringWithoutRepeatingCharacters {

    public int lengthOfLongestSubstring(String s) {
        HashMap<Character, Integer> map = new HashMap<>();

        int left = 0;
        int maxLength = 0;

        for (int right = 0; right < s.length(); right++) {
            char current = s.charAt(right);

            if (map.containsKey(current)) {
                left = Math.max(left, map.get(current) + 1);
            }

            map.put(current, right);

            int currentLength = right - left + 1;
            maxLength = Math.max(maxLength, currentLength);
        }

        return maxLength;
    }
    public static void main(String[] args) {
        LongestSubstringWithoutRepeatingCharacters solution = new LongestSubstringWithoutRepeatingCharacters();

        // Test cases
        String test1 = "abcabcbb";
        // String test2 = "bbbbb";
        // String test3 = "pwwkew";
        // String test4 = "abba";

        System.out.println("Input: \"" + test1 + "\" -> Output: " + solution.lengthOfLongestSubstring(test1));
        // System.out.println("Input: \"" + test2 + "\" -> Output: " + solution.lengthOfLongestSubstring(test2)); 
        // System.out.println("Input: \"" + test3 + "\" -> Output: " + solution.lengthOfLongestSubstring(test3)); 
        // System.out.println("Input: \"" + test4 + "\" -> Output: " + solution.lengthOfLongestSubstring(test4)); 
    }
}
