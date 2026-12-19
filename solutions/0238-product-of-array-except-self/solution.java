class Solution {
    public int[] productExceptSelf(int[] nums) {
        int total = 1;
        int ind = 0;
        for(int i = 0; i< nums.length; i++){
            if(nums[i] != 0){
                total *= nums[i];
            }else{
                ind++;
            }
        }
        if(ind == 1){
            for(int i = 0; i < nums.length; i++){
                if(nums[i] == 0){
                    nums[i] = total;
                }else{
                    nums[i] = 0;
                }
            }
        }else if(ind>1){
            for(int i = 0; i < nums.length; i++){
                nums[i] = 0;
            }
        }else{
            for(int i = 0; i < nums.length; i++){
                nums[i] = total/ nums[i];
            }
        }
        return nums;
    }
}
