package SP1;
import java.util.Arrays;
import java.util.Scanner;

public class ValidAnagram {
    public static boolean isAnagram(String s, String t) {

        if (s.length() != t.length()) {
            return false;
        }

        char[] txt1 = s.toCharArray();
        char[] txt2 = t.toCharArray();

        Arrays.sort(txt1);
        Arrays.sort(txt2);

        return Arrays.equals(txt1, txt2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String s = sc.nextLine();

        System.out.print("Enter second string: ");
        String t = sc.nextLine();

        boolean result = isAnagram(s, t);

        System.out.println("Is Anagram: " + result);

        sc.close();
    }
}




