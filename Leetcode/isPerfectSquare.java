class Solution {
    public boolean isPerfectSquare(int num) {
        
        int d = (int) Math.sqrt(num);

        int r = d * d;

        if (r == num) return true;
        else return false;
    }
}