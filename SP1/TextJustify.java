
import java.util.*;

public class TextJustify {

    public List<String> fullJustify(String[] words, int maxWidth) {

        List<String> result = new ArrayList<>();

        int i = 0;
        int n = words.length;

        while (i < n) {

            int j = i;
            int totalLetters = 0;

            // Step 1: Greedily select words for the current line
            while (j < n &&
                   totalLetters + words[j].length() + (j - i) <= maxWidth) {

                totalLetters += words[j].length();
                j++;
            }

            int numberOfWords = j - i;
            int totalSpaces = maxWidth - totalLetters;

            StringBuilder line = new StringBuilder();

            // Step 2: Last line or single-word line
            if (j == n || numberOfWords == 1) {

                for (int k = i; k < j; k++) {

                    line.append(words[k]);

                    if (k < j - 1) {
                        line.append(" ");
                    }
                }

                // Pad remaining spaces at the end
                while (line.length() < maxWidth) {
                    line.append(" ");
                }

            } else {

                // Step 3: Calculate space distribution
                int gaps = numberOfWords - 1;

                int spacesPerGap = totalSpaces / gaps;
                int extraSpaces = totalSpaces % gaps;

                for (int k = i; k < j; k++) {

                    line.append(words[k]);

                    if (k < j - 1) {

                        int spaces = spacesPerGap;

                        // Give extra spaces to leftmost gaps
                        if (k - i < extraSpaces) {
                            spaces++;
                        }

                        for (int s = 0; s < spaces; s++) {
                            line.append(" ");
                        }
                    }
                }
            }

            result.add(line.toString());

            // Step 4: Move to the next line
            i = j;
        }

        return result;
    }

    public static void main(String[] args) {

        String[] words = {
            "This", "is", "an", "example",
            "of", "text", "justification."
        };

        int maxWidth = 16;

        TextJustify solution = new TextJustify();

        List<String> result = solution.fullJustify(words, maxWidth);

        System.out.println("Formatted Text:");

        for (String line : result) {
            System.out.println("\"" + line + "\"");
            System.out.println("Length: " + line.length());
        }
    }
}
