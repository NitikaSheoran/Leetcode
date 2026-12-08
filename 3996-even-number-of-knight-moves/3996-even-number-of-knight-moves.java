class Solution {
    public boolean canReach(int[] start, int[] target) {
        int dist = Math.abs(start[0]-target[0]) + Math.abs(start[1]-target[1]);
        return dist%2 == 0;
    }
}