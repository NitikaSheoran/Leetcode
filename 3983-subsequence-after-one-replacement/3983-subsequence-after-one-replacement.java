class Solution {
    // public void f(String s, int i, StringBuilder sub, int n){
    //     if(sub.length() == n){
    //         // check
    //         boolean x = check(sub, t);


    //     }
    //     if(i == s.length()) return;

    //     for(int idx = i; idx<=s.length()-(n - sub.length()); idx++){
    //         sub.append(s.charAt(i));
    //         f(s, idx+1, sub, n);
    //         sub.deleteChart(sub.length()-1);
    //     }
    // }
    public boolean isSub(String s, String t){
        int i=0;
        int j=0;
        while(i<s.length() && j<t.length()){
            if(s.charAt(i) == t.charAt(j)){
                i++;
            }
            j++;
        }
        return i==s.length();
    }
    public boolean canMakeSubsequence(String s, String t) {
        // find sub of t of length s.length with atmost one char not matching
        int n = s.length();
        int m = t.length();
        if(n>m) return false;

        int i=-1;
        int j=-1;
        for(char ch: s.toCharArray()){
            while(j+1<m && t.charAt(j+1) != ch){
                j++;
            }
            j = Math.min(i+1, j+1);

            while(i+1<m && t.charAt(i+1) != ch){
                i++;
            }
            i++;

            if(j>=m) return false;

        }
        return true;

    }
}