import java.util.ArrayList;
import java.util.List;

class Solution {

    public static List<String> generateAll(int n) {
        List<String> results = new ArrayList<>();
        if (n <= 0) {
            results.add("");
            return results;
        }
        backtrack(new StringBuilder(), 0, 0, n, results);
        return results;
    }

    public static void printAll(int n) {
        List<String> results = generateAll(n);
        for (String s : results) {
            System.out.println(s);
        }
    }
    private static void backtrack(StringBuilder cur, int open, int close, int n, List<String> res) {
        if (cur.length() == 2 * n) {
            res.add(cur.toString());
            return;
        }

        if (open < n) {
            cur.append('{');
            backtrack(cur, open + 1, close, n, res);
            cur.deleteCharAt(cur.length() - 1);
        }

        if (close < open) {
            cur.append('}');
            backtrack(cur, open, close + 1, n, res);
            cur.deleteCharAt(cur.length() - 1);
        }
    }

    public static void main(String[] args) {
        int n = 2;
        printAll(n);
    }
}
