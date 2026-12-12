class Solution {
    long mod = (long)1e5;
    public long maxProduct(int[] nums) {
        int max1 = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;

        int n = nums.length;
        if(n<3) return 0;

        Arrays.sort(nums);
        if(Math.abs(nums[0]) >= Math.abs(nums[n-1])){
            max1 = Math.abs(nums[0]);
            max2 = Math.max(Math.abs(nums[1]), Math.abs(nums[n-1]));
        }else{
            max1 = nums[n-1];
            max2 = Math.max(Math.abs(nums[0]), Math.abs(nums[n-2]));
        }

        return (long)max1*max2*mod;
    }
}