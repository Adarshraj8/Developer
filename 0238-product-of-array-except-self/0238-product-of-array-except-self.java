class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] arr = new int[n];
        
        // Pass 1: Store products of all elements to the left of i
        int prefix = 1;
        for (int i = 0; i < n; i++) {
            arr[i] = prefix;
            prefix *= nums[i];
        }
        
        // Pass 2: Multiply by products of all elements to the right of i
        int suffix = 1;
        for (int i = n - 1; i >= 0; i--) {
            arr[i] *= suffix;
            suffix *= nums[i];
        }
        
        return arr;
    }
}
