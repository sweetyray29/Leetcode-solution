
class Solution {
    public int maxAbsoluteSum(int[] nums) {

        int sum = 0;
        int max = 0;
        int min = 0;

        for(int i = 0; i < nums.length; i++) {

            sum = sum + nums[i];

            if(sum > max) {
                max = sum;
            }

            if(sum < min) {
                min = sum;
            }
        }

        return max - min;
    }
}
