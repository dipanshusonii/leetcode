class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int ans = 0;
        HashMap<Character,Integer> map = new HashMap<>();
        for(int i = 0 ; i<word.length(); i++){
            map.put(word.charAt(i),map.getOrDefault(word.charAt(i),0)+1);
        }
        for(int i=0 ; i<chars.length() ; i++){
            if(map.containsKey(chars.charAt(i))){
                if(map.get(chars.charAt(i))>limits[i])
                ans+=limits[i];
                else
                ans+=map.get(chars.charAt(i));
            }
        }
        return ans;
    }
}