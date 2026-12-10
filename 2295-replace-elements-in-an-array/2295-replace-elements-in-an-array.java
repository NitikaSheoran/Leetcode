class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> map = new HashMap<>();
        int n = nums.length;
        for(int i=0; i<n; i++){
            map.put(nums[i], i);
        }
        for(int[] op: operations){
            int num = op[0];
            int newNum = op[1];
            int idx = map.get(num);
            nums[idx] = newNum;
            map.remove(num);
            map.put(newNum, idx);
        }
        return nums;
    }
}