class Solution {
    public long sum(int num){
        long s = 0;
        while(num != 0){
            s += num%10;
            num = num/10;
        }
        return s;
    }
    public long countPairs(int[] nums, int d) {
        int n = nums.length;
        long[] arr = new long[n];
        for(int i=0; i<n; i++){
            arr[i] = sum(nums[i]);
        }
        HashMap<Long, Integer> map = new HashMap<>();
        long count = 0;
        for(int i=0; i<n; i++){
            if(i-d>=0){
                long sum = arr[i-d];
                map.put(sum, map.getOrDefault(sum, 0)+1);
            }
            long x = arr[i];
            count += map.getOrDefault(x, 0);
        }
        return count;
    }
}