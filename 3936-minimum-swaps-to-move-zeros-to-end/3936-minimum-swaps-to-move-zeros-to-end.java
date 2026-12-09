class Solution {
    public int minimumSwaps(int[] nums) {
        int zero = 0;
        int n = nums.length;
        for(int num: nums) if(num == 0) zero++;
        if(zero == 0) return 0;
        int res = 0;
        for(int i=n-zero; i<n; i++){
            if(nums[i] != 0) res++;
        }
        return res;
    }
}