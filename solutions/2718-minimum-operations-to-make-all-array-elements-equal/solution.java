import java.util.*;

class Solution {
    public List<Long> minOperations(int[] nums, int[] queries) {

        Arrays.sort(nums);

        int n = nums.length;

        long[] prefix = new long[n + 1];

        // Calculate prefix sum
        for(int i = 0; i < n; i++){
            prefix[i + 1] = prefix[i] + nums[i];
        }

        List<Long> ans = new ArrayList<>();

        for(int q : queries){

            // Binary Search
            int low = 0;
            int high = n;

            while(low < high){

                int mid = low + (high - low) / 2;

                if(nums[mid] < q){
                    low = mid + 1;
                }else{
                    high = mid;
                }
            }

            int idx = low;

            // Operations for elements smaller than q
            long left = (long) q * idx - prefix[idx];

            // Operations for elements greater than or equal to q
            long right = (prefix[n] - prefix[idx])
                         - (long) q * (n - idx);

            ans.add(left + right);
        }

        return ans;
    }
}
