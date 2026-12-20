package SP1;
import java.util.HashMap;
import java.util.Map;

public class Isomorphic {
    public static boolean isIsomorphic(String s, String t) {
        // base condition
        if (s.length() != t.length()) {
            return false;
        }
        Map<Character, Character> sToT = new HashMap<>();
        Map<Character, Character> tToS = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {

            char a = s.charAt(i);
            char b = t.charAt(i);

            // Check mapping from s to t
            if (sToT.containsKey(a) && sToT.get(a) != b) {
                return false;
            }

            // Check mapping from t to s
            if (tToS.containsKey(b) && tToS.get(b) != a) {
                return false;
            }

            // Store both mappings
            sToT.put(a, b);
            tToS.put(b, a);

        }
        return true;
    }

    public static void main(String[] args) {
        String s = "f11";
        String t = "b23";

        boolean result = isIsomorphic(s, t);

        System.out.println("String s: " + s);
        System.out.println("String t: " + t);
        System.out.println("Isomorphic: " + result);
    }
}
