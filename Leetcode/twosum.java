class Solution {
    public int[] twoSum(int[] nums, int target) {

        int n = nums.length;

        int r1 = 0;
        int r2 = 1;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (target == nums[i] + nums[j]) {
                    r1 = i;
                    r2 = j;
                    break;
                }

            }
        }

        return new int[] { r1, r2 };
    }
}