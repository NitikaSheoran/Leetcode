class Solution {
    public int maxValidPairSum(int[] nums, int k) {
        int n = nums.length;
        if(k>=n) return -1;

        int res = Integer.MIN_VALUE;
        int[] maxP = new int[n];
        maxP[n-1] = nums[n-1];
        for(int i=n-2; i>=0; i--){
            maxP[i] = Math.max(nums[i], maxP[i+1]);
        }
        for(int i=0; i<n-k; i++){
            res = Math.max(res, nums[i]+maxP[i+k]);
        }
        return res;
    }
}