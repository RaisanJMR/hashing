package SP1;

public class CompareVersionNumbers {

    public static int compareVersion(String version1, String version2) {

        int i = 0;
        int j = 0;

        int m = version1.length();
        int n = version2.length();

        while (i < m || j < n) {

            int value1 = 0;
            int value2 = 0;

            // Read revision from version1
            while (i < m && version1.charAt(i) != '.') {

                value1 = value1 * 10 + (version1.charAt(i) - '0');

                i++;
            }

            // Read revision from version2
            while (j < n && version2.charAt(j) != '.') {

                value2 = value2 * 10 + (version2.charAt(j) - '0');

                j++;
            }

            // Compare revisions
            if (value1 < value2) {
                return -1;
            }

            if (value1 > value2) {
                return 1;
            }

            // Skip the dot
            i++;
            j++;
        }

        return 0;
    }

    public static void main(String[] args) {

        String version1 = "1.2";
        String version2 = "1.10";

        int result = compareVersion(version1, version2);

        System.out.println("Version 1: " + version1);
        System.out.println("Version 2: " + version2);
        System.out.println("Comparison: " + result);
    }
}
