class Solution {
    public int[] productExceptSelf(int[] nums) {
        if(nums == null || nums.length == 0){
            return new int[0];
        }
        int n = nums.length;
        int product = 1;
        int[] result = new int[n];
        for(int i = 0; i < n; i++){
            result[i] = product;
            product *= nums[i];
        }
        product = 1;
        for(int i = n - 1; i >= 0; i--){
            result[i] *= product;
            product *= nums[i];  
        }
        return result;
    }
}  
