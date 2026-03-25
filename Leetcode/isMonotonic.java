class Solution {
    public boolean isMonotonic(int[] nums) {
        
        if (nums.length == 1) return true;
        for (int i = 1; i < nums.length; i++) {

            if (i == nums.length - 1) return true;
            
            if (nums[i -1] == nums[i]) continue;

            if (nums[i - 1] < nums[i]) return isInc(nums);

            if (nums[i - 1] > nums[i]) return isDec(nums);
        }
        return false;
    }

    public boolean isInc(int[] arr) {
            for (int i = 1; i < arr.length; i++) {
                if (arr[i] < arr[i - 1]) return false;
            }
            return true;
        }

    public boolean isDec(int[] arr) {
            for (int i = 1; i < arr.length; i++) {
                if (arr[i] > arr[i - 1]) return false;
            }
            return true;
    }
}