import java.util.Arrays;

class PlusOneArray {

    public static int[] plusOne(int[] digits) {
        if (digits == null || digits.length == 0) {
            return new int[] {1};
        }

        int[] result = Arrays.copyOf(digits, digits.length);
        for (int i = result.length - 1; i >= 0; i--) {
            if (result[i] < 9) {
                result[i]++;
                return result;
            }
            result[i] = 0;
        }

        int[] extended = new int[result.length + 1];
        extended[0] = 1;
        return extended;
    }

    private static int[] fromStringNumber(String s) {
        int[] out = new int[s.length()];
        for (int i = 0; i < s.length(); i++) {
            out[i] = s.charAt(i) - '0';
        }
        return out;
    }

    public static void main(String[] args) {
        int[] a = {1, 2, 3};
        int[] b = {9};
        int[] c = {9, 9, 9};
        int[] d = {1, 9, 9};

        System.out.println("[1,2,3] + 1 = " + Arrays.toString(plusOne(a)));
        System.out.println("[9] + 1 = " + Arrays.toString(plusOne(b)));
        System.out.println("[9,9,9] + 1 = " + Arrays.toString(plusOne(c)));
        System.out.println("[1,9,9] + 1 = " + Arrays.toString(plusOne(d)));

    }
}


