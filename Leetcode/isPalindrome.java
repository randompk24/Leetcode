class Solution {
    public boolean isPalindrome(int x) {
        
        int org = x;
        boolean palin = false;
        int rev = 0;
        while (x > 0) {
            int d = x % 10;
            rev = rev * 10 + d;
            x /= 10;
        }

        if (org == rev) {
            palin = true;
        }

        return palin;
    }
}