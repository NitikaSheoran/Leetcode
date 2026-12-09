class Solution {
    public boolean isMiddleElementUnique(int[] nums) {
        int n = nums.length;
        int element = nums[n/2];
        for(int i=0; i<n; i++){
            if(nums[i] == element && i!=n/2){
                return false;
            }
        }
        return true;
    }
}