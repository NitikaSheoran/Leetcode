class Solution {
    public String resultingString(String str) {
        Stack<Character> s = new Stack<>();
        int n = str.length();
        for(int i=0; i<n; i++){
            if((!s.isEmpty() && Math.abs((s.peek()-'a')-(str.charAt(i)-'a'))==1) || (!s.isEmpty() && Math.abs((s.peek()-'a')-(str.charAt(i)-'a'))==25)){
                s.pop();
            }else{
                s.push(str.charAt(i));
            }
        }
        StringBuilder sb = new StringBuilder();
        while(!s.isEmpty()){
            sb.append(s.pop());
        }
        sb.reverse();
        return sb.toString();
    }
}