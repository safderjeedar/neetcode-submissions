class Solution {
    public int findDuplicate(int[] nums) {
        Map<Integer,Integer> mp = new HashMap<>();
        for(int i:nums){
            if(mp.containsKey(i)){
                return i;
            }
            mp.put(i,mp.getOrDefault(i,0)+1);
        }
        return -1;
    }
}
