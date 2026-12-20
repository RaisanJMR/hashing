package SP1;

public class MultiplyStrings {

    public static String multiply(String num1, String num2) {

        if (num1.equals("0") || num2.equals("0")) {
            return "0";
        }

        int m = num1.length();
        int n = num2.length();

        int[] result = new int[m + n];

        for (int i = m - 1; i >= 0; i--) {

            for (int j = n - 1; j >= 0; j--) {

                int digit1 = num1.charAt(i) - '0';
                int digit2 = num2.charAt(j) - '0';

                int p1 = i + j;
                int p2 = i + j + 1;

                int sum = digit1 * digit2 + result[p2];

                result[p1] += sum / 10;
                result[p2] = sum % 10;
            }
        }

        StringBuilder answer = new StringBuilder();

        for (int digit : result) {
            if (answer.length() == 0 && digit == 0) {
                continue;
            }

            answer.append(digit);
        }

        return answer.toString();
    }

    public static void main(String[] args) {

        String num1 = "123";
        String num2 = "456";

        String output = multiply(num1, num2);

        System.out.println("First Number: " + num1);
        System.out.println("Second Number: " + num2);
        System.out.println("Product: " + output);
    }
}
