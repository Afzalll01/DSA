class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        HashMap<Character,Integer> map=new HashMap<>();
        for(int i=0;i<word.length();i++){
            map.put(word.charAt(i),map.getOrDefault(word.charAt(i),0)+1);
        }
        int ans=0;
        for(int i=0;i<chars.length();i++){
            if(map.containsKey(chars.charAt(i))){
                ans+=Math.min(map.get(chars.charAt(i)),limits[i]);
            }
        }
        return ans;
    }
}