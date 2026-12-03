class Solution {
    public boolean isVowel(char ch){
        return ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u';
    }
    public String sortVowels(String s) {
        Map<Character, int[]> map = new HashMap<>();
        int n = s.length();
        for(int i=0; i<n; i++){
            char ch = s.charAt(i);
            if(isVowel(ch)){
                map.putIfAbsent(ch, new int[]{0, i});
                map.get(ch)[0]++;
            }
        }

        PriorityQueue<Character> pq = new PriorityQueue<>((a,b)->{
            int[] f1 = map.get(a);
            int[] f2 = map.get(b);
            if(f1[0] != f2[0]){
                return f2[0]-f1[0];
            }else{
                return f1[1]-f2[1];
            }
        });
        pq.addAll(map.keySet());

        List<Character> res = new ArrayList<>();
        while(!pq.isEmpty()){
            char ch = pq.poll();
            int count = map.get(ch)[0];
            for(int i=0; i<count; i++){
                res.add(ch);
            }
        }

        StringBuilder sb = new StringBuilder();
        int i=0;
        for(char ch: s.toCharArray()){
            if(isVowel(ch)){
                sb.append(res.get(i++));
            }else{
                sb.append(ch);
            }
        }
        return sb.toString();
    }
}