class Solution {
    public int rev(int num){
        int temp = 0;
        while(num !=0){
            int d = num%10;
            temp = temp*10+d;
            num = num/10;
        }
        return temp;
    }
    public int findMirrorException(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for(int num: nums){
            set.add(num);
        }
        for(int num: set){
            if(!set.contains(rev(num))){
                return num;
            }
        }
        return -1;
    }
}