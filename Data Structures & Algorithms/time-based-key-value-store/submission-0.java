class TimeMap {

    HashMap<String, TreeMap<Integer, String>> mp;
    public TimeMap() {
        mp = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        if(!mp.containsKey(key)){
            mp.put(key,new TreeMap<>());
        }
        mp.get(key).put(timestamp,value);
    }
    
    public String get(String key, int timestamp) {
        if(!mp.containsKey(key))
          return "";
        TreeMap<Integer, String> value = mp.get(key);
        Map.Entry<Integer, String> entry = value.floorEntry(timestamp);
        if(entry==null)
         return "";
        return entry.getValue();
        
    }
}

