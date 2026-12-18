class Solution {
    public int minPairSum(int[] nums) {
        int len = nums.length;
        Arrays.sort(nums);
        int i = 0;
        int j = len-1;
        int max = 0;
        while(i<j){
            max=Math.max(nums[i]+nums[j],max);
            i++;
            j--;
        }
        return max;
    }
}