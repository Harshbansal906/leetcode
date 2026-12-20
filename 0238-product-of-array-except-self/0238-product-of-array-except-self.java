class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] arr = new int[n];

        int mul = 1;
        for(int i = 0; i < n; i++) {
            arr[i] = mul;
            mul = mul * nums[i];
        }
        mul = 1;

        for(int i = n - 1; i >= 0; i--) {
            arr[i] = arr[i] * mul;
            mul = mul * nums[i];
        }

        return arr;
    }
}