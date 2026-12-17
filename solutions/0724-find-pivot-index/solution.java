class Solution {
    public int pivotIndex(int[] nums) {
        int sum1 = 0;
        for(int i = 0; i < nums.length; i++){
            sum1 = nums[i] + sum1;
        }
        int sum2 = 0;
        for(int i = 0; i < nums.length; i++){
            sum1 = sum1 - nums[i];

            if(sum1 == sum2){
                return i + 0;
            }else{
                sum2 = nums[i] + sum2; 
            }
        }
        return -1;
    }
}
