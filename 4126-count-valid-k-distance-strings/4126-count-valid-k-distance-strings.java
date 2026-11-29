class Solution {
    int mod = 1000000007;
    public long pow(long b, long p){
        long ans = 1;
        while(p>0){
            if(p%2==1){
                ans = (ans*b)%mod;
            }
            b = (b*b)%mod;
            p = p/2;
        }
        return ans;
    }
    public int countValidStrings(int n, int k) {
        // n = 5 k = 1   _26 _25 _25 _25 _25  
        // m = 5 k = 2   _26 _26 _25 _25 _25
        // m = 5 k = 3   _26 _26 _26 _25 _25
    
        long a = pow(26, k);
        long b = pow(25, n - k);

        return (int) ((a * b) % mod);
    }
}