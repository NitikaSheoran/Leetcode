class Solution {
    public List<Integer> findValidElements(int[] nums) {
        int n = nums.length;
        boolean[] valid = new boolean[n];
        List<Integer> res = new ArrayList<>();
        int lmax = nums[0];
        int rmax = nums[n-1];
        valid[0] = true;

        for(int i=1; i<n; i++){
            if(nums[i] > lmax){
                valid[i] = true;
                lmax = nums[i];
            }
            if(nums[n-i-1] > rmax){
                valid[n-i-1] = true;
                rmax = nums[n-i-1];
            }
        }
        valid[n-1] = true;
        for(int i=0; i<n; i++){
            if(valid[i]){
                res.add(nums[i]);
            }
        }
        return res;
    }
}