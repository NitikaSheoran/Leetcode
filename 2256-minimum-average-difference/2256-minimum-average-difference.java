class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        
        long[] pref = new long[n];
        pref[0] = nums[0];
        for(int i=1; i<n; i++){
            pref[i] = pref[i-1]+nums[i];
        }

        long min = Integer.MAX_VALUE;
        int res = -1;
        for(int i=0; i<n; i++){
            long avgF = Math.round(pref[i]/(i+1));
            long avgL = i<n-1 ? Math.round((pref[n-1]-pref[i])/(n-i-1)): 0;
            long avgD = Math.abs(avgF-avgL);
            if(min > avgD){
                min = avgD;
                res = i;
            }
        }
        return res;
    }
}