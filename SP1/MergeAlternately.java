package SP1;
public class MergeAlternately {

    public String mergeAlternately(String word1, String word2) {

        StringBuilder result = new StringBuilder();

        int i = 0;
        int j = 0;

        while (i < word1.length() || j < word2.length()) {

            if (i < word1.length()) {
                result.append(word1.charAt(i));
                i++;
            }

            if (j < word2.length()) {
                result.append(word2.charAt(j));
                j++;
            }
        }

        return result.toString();
    }

    public static void main(String[] args) {

        MergeAlternately solution = new MergeAlternately();

        // Test Case 1
        String word1 = "abc";
        String word2 = "pqrty";

        System.out.println("Output 1: " +
                solution.mergeAlternately(word1, word2));

        // // Test Case 2
        // String word3 = "ab";
        // String word4 = "pqrs";

        // System.out.println("Output 2: " +
        // solution.mergeAlternately(word3, word4));

        // // Test Case 3
        // String word5 = "abcd";
        // String word6 = "pq";

        // System.out.println("Output 3: " +
        // solution.mergeAlternately(word5, word6));
    }
}