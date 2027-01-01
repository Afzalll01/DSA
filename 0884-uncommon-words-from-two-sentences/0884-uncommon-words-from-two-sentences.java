class Solution {
    public String[] uncommonFromSentences(String s1, String s2) {
        String[] arr1=s1.split(" ");
         String[] arr2=s2.split(" ");
        ArrayList<String> list= new ArrayList<>();
        HashMap<String,Integer> map=new HashMap<>();
        for(int i=0;i<arr1.length;i++){
            map.put(arr1[i],map.getOrDefault(arr1[i],0)+1);
        }
        HashMap<String,Integer> map2=new HashMap<>();
        for(int i=0;i<arr2.length;i++){
            map2.put(arr2[i],map2.getOrDefault(arr2[i],0)+1);
        }
        for(int i=0;i<arr1.length;i++){
            if(!map2.containsKey(arr1[i]) && map.get(arr1[i])==1){
                list.add(arr1[i]);
            }
        }
        for(int i=0;i<arr2.length;i++){
            if(!map.containsKey(arr2[i]) && map2.get(arr2[i])==1){
                list.add(arr2[i]);
            }
        }
        return list.toArray(new String[0]);
    }
}