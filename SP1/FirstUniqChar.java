package SP1;

public class FirstUniqChar {

    public static int firstUniqChar(String s) {

        int[] freq = new int[26];

        // First pass: Count character frequencies
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        // Second pass: Find first non-repeating character
        for (int i = 0; i < s.length(); i++) {
            if (freq[s.charAt(i) - 'a'] == 1) {
                return i;
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        System.out.println(firstUniqChar("leetcode"));
        // System.out.println(firstUniqChar("loveleetcode"));
        // System.out.println(firstUniqChar("aabb"));
    }
}
