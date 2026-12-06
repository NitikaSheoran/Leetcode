class Solution {
    public int[] rearrangeArray(int[] nums, long k) {
        int n = nums.length;
        long sum = 0;
        for(int num: nums) sum+=num;

        if(sum == k) return new int[]{};

        long pref = 0;
        Arrays.sort(nums);

        for(int i=0; i<n; i++){
            pref += nums[i];

            if(pref == k){
                if(nums[i]!=nums[n-1]){
                    int temp = nums[i];
                    nums[i] = nums[n-1];
                    nums[n-1] = temp;
                }

                else if(nums[0] != nums[n-1]){
                    int temp = nums[0];
                    nums[0] = nums[n-1];
                    nums[n-1] = temp;
                }else{
                    return new int[]{};
                }
                break;
            }
        }
        return nums;
    }
}