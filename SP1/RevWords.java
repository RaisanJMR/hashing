package SP1;

public class RevWords {
    public static String reverseWords(String s) {

        // Remove leading and trailing spaces
        s = s.trim();

        // Split the string by one or more spaces
        String[] words = s.split("\\s+");

        // Reverse the order of words
        StringBuilder result = new StringBuilder();

        for (int i = words.length - 1; i >= 0; i--) {
            result.append(words[i]);

            if (i != 0) {
                result.append(" ");
            }
        }

        return result.toString();
    }

    public static void main(String[] args) {

        String s1 = "the sky is blue";
        // String s2 = "  hello world  ";
        // String s3 = "a good   example";

        System.out.println(reverseWords(s1));
        // System.out.println(reverseWords(s2));
        // System.out.println(reverseWords(s3));
    }
}
