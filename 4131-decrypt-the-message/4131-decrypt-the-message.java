class Solution {
    public String rotate(String str, int key){
        key = key%26;
        StringBuilder sb = new StringBuilder();
        for(char ch: str.toCharArray()){
            sb.append((char) ('a' + (ch - 'a' - key + 26) % 26));
        }
        return sb.toString();
    }
    public String decryptMessage(String s) {
        String[] encrt = s.split("#| ");
        StringBuffer sb = new StringBuffer();
        int n = encrt.length;

        for(int i=0; i<n-1; i=i+2){
            String str = encrt[i];
            int key = Integer.parseInt(encrt[i+1]);
            String decrt = rotate(str, key);
            sb.append(decrt);
            if(i<n-2) sb.append(" ");
        }
        
        return sb.toString();
    }
}