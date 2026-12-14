class Solution {
    public void nextPermutation(int[] nums) {
        int idx = -1;

        for(int i = nums.length - 1; i > 0; i--) {
            if(nums[i] > nums[i-1]) {
                idx = i-1;
                break;
            }
        }

        if(idx != -1) {
            for(int j = nums.length-1; j > idx; j--) {
                if(nums[j] > nums[idx]) {
                    int temp = nums[j];
                    nums[j] = nums[idx];
                    nums[idx] = temp;
                    break;
                }
            }
        }

        int left = idx + 1;
        int right = nums.length - 1;

        while(left < right) {
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;

            left++;
            right--;
        }
    }
}