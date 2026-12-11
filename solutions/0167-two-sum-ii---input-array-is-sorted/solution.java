class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int p = 0;
        int q = numbers.length -1;
        while(p < q ){
            int total = numbers[p] + numbers[q];
            if(total == target){
                return new int[] {p+1, q+1};
            }else if(total > target){
                q--;
            }else{
                p++;
            }
        }
        return new int[] {p+1, q+1};
    }
}
