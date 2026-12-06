class Solution {
    public int candyDistribution(int numAdults, int numChildren) {
        // numAdults/4
        // numChildren/8
        // t=0 -> numAdults-4, numChildren-8
        // t=5 -> numAdults-4-4, numChildren-8-8 if numAdults-4<4 -> remaining go to children
        int t = 0;
        while(numChildren >= 0){
            int extraCandies = 0;

            if(numAdults < 4){
                extraCandies = 4 - numAdults;
                numAdults = 0;
            }
            if(numChildren < 8+extraCandies){
                return t;
            }
            numAdults = numAdults<=0 ? 0 : numAdults - 4;
            numChildren = numChildren - 8 - extraCandies;

            if(numChildren < 0) return t;

            t=t+5;
        }
        return 0;

    }
}