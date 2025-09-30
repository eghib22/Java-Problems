class Solution {
    public boolean validPalindrome(String s) {
        int left = 0, right = s.length() - 1;
        String result = "YES";
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                if(isPalindrome(s, left + 1, right) || isPalindrome(s, left, right - 1))
                    result = "NO";
            }
            left++;
            right--;
        }
        return result;
    }

    private boolean isPalindrome(String s, int left, int right) {
        while (left < right) {
            if (s.charAt(left++) != s.charAt(right--)) return false;
        }
        return true;
    }
}