
import java.util.HashMap;

class FirstUniqueCharacter {

    public int firstUniqChar(String s) {

        HashMap<Character, Integer> map = new HashMap<>();

        // Step 1: Count character frequencies
        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        // Step 2: Find the first non-repeating character
        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (map.get(ch) == 1) {
                return i;
            }
        }

        // Step 3: No unique character found
        return -1;
    }

    // Main method
    public static void main(String[] args) {

        FirstUniqueCharacter obj = new FirstUniqueCharacter();

        String s = "loveleetcode";

        int result = obj.firstUniqChar(s);

        System.out.println("Input: " + s);
        System.out.println("First non-repeating character index: " + result);
    }
}
