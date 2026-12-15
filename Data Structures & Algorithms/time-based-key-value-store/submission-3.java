class TimeMap {

    private record MapEntry(String val,
                         int timeStamp
    ){}
    private final Map<String, TreeSet<MapEntry>> map;

    public TimeMap() {
       this.map = new HashMap<>();
    }
    public void set(String key, String value, int timestamp) {
        if(map.containsKey(key)) {
            map.get(key).add(new MapEntry(value, timestamp));
        } else {
            map.put(key, new TreeSet<>((a,b) ->
                    a.timeStamp - b.timeStamp));
            map.get(key).add(new MapEntry(value, timestamp));
        }
    }

    public String get(String key, int timestamp) {
        if(!map.containsKey(key)) {
            return "";
        }
        var setToSearch = map.get(key);
        var entru = setToSearch.floor(new MapEntry("", timestamp));
        return entru == null ? "" : entru.val;
    }

}