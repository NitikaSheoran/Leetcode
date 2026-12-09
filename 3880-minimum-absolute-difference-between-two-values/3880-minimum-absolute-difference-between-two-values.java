class Solution {
    public int minAbsoluteDifference(int[] nums) {
        int diff = Integer.MAX_VALUE;
        int n = nums.length;
        for(int i=0; i<n; i++){
            int idxI = -1;
            int idxJ = -1;
            if(nums[i] == 1) idxI = i;
            if(nums[i] == 2) idxJ = i;
            for(int j=i+1; j<n; j++){
                if(nums[j] == 2) idxJ = j;
                if(nums[j] == 1) idxI = j;

                if(idxI != -1 && idxJ != -1){
                    diff = Math.min(diff, Math.abs(idxI-idxJ));
                }

            }
        }
        return diff==Integer.MAX_VALUE? -1: diff;
    }
}