import java.util.Arrays; // used just to reduce error in this compiler.

class Solution {
    public boolean isAnagram(String s, String t) {

     char[] arra = s.toCharArray();
        char[] arrb = t.toCharArray();   

        Arrays.sort(arra);
        String a = new String(arra);

        Arrays.sort(arrb);
        String b = new String(arrb);

        if (a.equals(b)) return true;
        else return false;
    }
}