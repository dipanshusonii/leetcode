class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character, Integer> map = new HashMap<>();
        for(int i = 0 ;i<s.length();i++){
            map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
        }
        int ans = 0;
        if(map.size()>k){
            int val = map.size()-k;
            while(val>0){
                int min = Integer.MAX_VALUE;
                char ch = 'a';
                for (Map.Entry<Character, Integer> entry : map.entrySet()) {
                   if(entry.getValue() < min){
                    min = entry.getValue();
                    ch = entry.getKey();
                   }
                }
                map.remove(ch);
                ans += min;
            val--;
            }
        }
        return ans;
    }
}