package SP1;

public class longestCommonPrefix {

    public static String findLongestCommonPrefix(String[] strs) {

        // Take the first string as reference
        String first = strs[0];

        // Check each character position
        for (int i = 0; i < first.length(); i++) {

            char current = first.charAt(i);

            // Compare with every other string
            for (int j = 1; j < strs.length; j++) {

                // If string ends or character doesn't match
                if (i >= strs[j].length() ||
                        strs[j].charAt(i) != current) {

                    return first.substring(0, i);
                }
            }
        }

        return first;
    }

    public static void main(String[] args) {

        // Example 1
        String[] strs1 = { "flower", "flow", "flight" };

        System.out.println(
                "Longest Common Prefix: " +
                        findLongestCommonPrefix(strs1));

      
        // String[] strs2 = { "dog", "racecar", "car" };

        // System.out.println(
        //         "Longest Common Prefix: " +
        //                 findLongestCommonPrefix(strs2));

    
        // String[] strs3 = { "apple", "app", "application" };

        // System.out.println(
        //         "Longest Common Prefix: " +
        //                 findLongestCommonPrefix(strs3));
    }
}
