class Solution {
    public int[] pivotArray(int[] nums, int pivot) {
        int len = nums.length;
        int[] ans = new int[len];
        int k = 0;
        for(int i = 0; i < len; i++) {
            if(nums[i] < pivot) {
                ans[k] = nums[i];
                k++;
            }
        }
        for(int i = 0; i < len; i++) {
            if(nums[i] == pivot) {
                ans[k] = nums[i];
                k++;
            }
        }
        for(int i = 0; i < len; i++) {
            if(nums[i] > pivot) {
                ans[k] = nums[i];
                k++;
            }
        }

        return ans;
    }
}
