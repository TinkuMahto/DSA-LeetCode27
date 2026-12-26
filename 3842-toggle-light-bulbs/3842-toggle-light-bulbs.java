class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        boolean[] status = new boolean[101];
        for(int bulb : bulbs) {
            if(status[bulb]) {
                status[bulb] = false;
            }else{
                status[bulb] = true;
            }
        }
        List<Integer> list = new ArrayList<>();
        for(int i=0; i<101; i++){
            if(status[i]) {
                list.add(i);
            }
        }
        return list;

    }

}