class Solution {
    public String replaceDigits(String s) {
        StringBuffer sb = new StringBuffer();
        int n = s.length();
        for(int i=1; i<n; i=i+2){
            char ch = s.charAt(i-1);
            char digit = s.charAt(i);
            char shiftedChar = (char)(ch + digit + 1 - '1');
            sb.append(ch);
            sb.append(shiftedChar);
        }
        if(n%2 == 1){
            sb.append(s.charAt(n-1));
        }
        return sb.toString();
    }
}