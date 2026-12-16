class Solution {
    public int longestSubarray(int[] nums) {
        int l = 0;
        int r = 0;
        int n = nums.length;
        int prev = 0;
        int res = 1;
        while(l<n){
            r = l;
            while(r+1<n && nums[r]<=nums[r+1]){
                ++r;
            }
            int len = r-l+1;
            res = Math.max(res, Math.min(len+1, n));
            if(l>0 && (prev == 1 || len == 1 || nums[l-2]<=nums[l] || nums[l-1]<=nums[l+1])){
                res = Math.max(res, prev+len);

            }
            prev = len;
            l = r+1;
        }
        return res;
    }
}