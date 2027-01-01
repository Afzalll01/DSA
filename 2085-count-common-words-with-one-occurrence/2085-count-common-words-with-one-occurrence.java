class Solution {
    public int countWords(String[] arr1, String[] arr2) {
        int count=0;
        HashMap<String,Integer> map=new HashMap<>();
        for(int i=0;i<arr1.length;i++){
            map.put(arr1[i],map.getOrDefault(arr1[i],0)+1);
        }
        HashMap<String,Integer> map2=new HashMap<>();
        for(int i=0;i<arr2.length;i++){
            map2.put(arr2[i],map2.getOrDefault(arr2[i],0)+1);
        }
        for(int i=0;i<arr1.length;i++){
            if(map.containsKey(arr1[i]) && map2.containsKey(arr1[i])){
                if(map.get(arr1[i])==1 && map2.get(arr1[i])==1) count++;
            }
        }
        return count;

    }
}