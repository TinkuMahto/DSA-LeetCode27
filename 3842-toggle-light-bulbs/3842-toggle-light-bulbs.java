class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int n = bulbs.size();
        Map<Integer, Integer> map = new HashMap<>();
        for(int bulb : bulbs) {
            if(map.containsKey(bulb)){
                if(map.get(bulb) == 1){
                    map.put(bulb,0);
                }else{
                    map.put(bulb,1);
                }
                    
            }else{
                map.put(bulb,1);
            }
        }

        List<Integer> list = new ArrayList<>();
        map.forEach((key,value)->{
            if(map.get(key) == 1) {
                list.add(key);
            }
        });
        Collections.sort(list);
        return list;
    }
}