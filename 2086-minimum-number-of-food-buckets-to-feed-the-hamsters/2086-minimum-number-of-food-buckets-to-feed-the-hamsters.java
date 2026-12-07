class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        
        boolean[] bucket = new boolean[n];
        if(n==1 && hamsters.charAt(0)=='H') return -1;
        if(n==1 && hamsters.charAt(0)=='.') return 0;

        if(hamsters.charAt(0) == 'H'){
            if(hamsters.charAt(1) == '.') bucket[1] = true;
            else return -1;
        }

        for(int i=1; i<n-1; i++){
            char ch = hamsters.charAt(i);
            if(ch == 'H'){
                if(!bucket[i-1]){
                    if(hamsters.charAt(i+1) == '.') bucket[i+1] = true;
                    else if(hamsters.charAt(i-1) == '.') bucket[i-1] = true;
                    else return -1;
                }
            }
        }

        if(hamsters.charAt(n-1) == 'H'){
            if(hamsters.charAt(n-2) == '.') bucket[n-2] = true;
            else return -1;
        }

        int count = 0;
        for(boolean flag: bucket) if(flag) count++;
        return count;
    }
}