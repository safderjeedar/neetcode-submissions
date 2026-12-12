class Solution {
    public int longestConsecutive(int[] nums) {
       Map<Integer,Integer> mp = new TreeMap<>();
       for(int it:nums){
           mp.put(it,mp.getOrDefault(it,0)+1);
       } 
       int ans = 0;
       int prev = -1;
       int cnt = 0;
       for(Map.Entry<Integer,Integer> entry: mp.entrySet()){
           int key = entry.getKey();
           int value = entry.getValue();
           if(key-prev==1){
              cnt++;
              ans = Math.max(ans,cnt);
           }else{
            cnt = 1;
           }
           prev = key;
       }
       ans = Math.max(ans,cnt);
       return ans;
    }
}

