class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;

        int product [] = new int[n];

            int pl = 1;
            int pr = 1;

            for (int j = 0; j < n; j++) {
                product[j] = pl;
                pl *= nums[j];
            }

            for (int k = n - 1; k >= 0; k--) {
                product[k] *= pr;
                pr *= nums[k];
            }

    return product;
    }
}