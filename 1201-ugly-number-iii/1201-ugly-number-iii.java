class Solution {
    public long lcm(long a, long b){
        return (a/gcd(a,b))*b;
    }
    public long gcd(long a, long b){
        if(b == 0) return a;
        return gcd(b, a%b);
    }
    public long count(long x, long a, long b, long c, long ab, long ac, long bc, long abc){
        return x / a + x / b + x / c - x / ab - x / ac - x / bc + x / abc;
    }
    public int nthUglyNumber(int n, int a, int b, int c) {
        long ab = lcm(a, b);
        long bc = lcm(b, c);
        long ac = lcm(a, c);
        long abc = lcm(ab, c);

        long l = 1;
        long h = 2000000000L;
        while(l<h){
            long mid = (l+h)/2;
            if(count(mid, a, b, c, ab, ac, bc, abc)>=n){
                h = mid;
            }else{
                l = mid+1;
            }
        }
        return (int)l;
    }
}