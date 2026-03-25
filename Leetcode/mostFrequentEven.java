class Solution {
    public int mostFrequentEven(int[] nums) {

        int max = 0;
        for (int num : nums) {
            if (num > max) {
                max = num;
            }
        }   

        int freq [] = new int[max + 1];
        for (int num : nums) {
            if (num % 2 == 0) {
                freq[num]++;
            }
        }

        int result = -1;
        int maxfreq = 0;
        for (int i = 0; i <= max; i++) {
            if (freq[i] > 0) {
                if (freq[i] > maxfreq || freq[i] == maxfreq && i < result) {
                    maxfreq = freq[i];
                    result = i;
                }
            }
        } 
        return result;
    }
}