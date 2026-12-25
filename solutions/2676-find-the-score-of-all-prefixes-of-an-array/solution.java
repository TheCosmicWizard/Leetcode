class Solution {
    public long[] findPrefixScore(int[] nums) {
        long[] ans = new long[nums.length];
        long sum = 0;
        long max = 0;
        for(int i = 0; i < nums.length; i++){
            if(max < nums[i]){
                max = nums[i];
            }
            sum += nums[i] + max;
            ans[i] = sum;
        }
        return ans;
    }
}
