class Solution {
    public int minDeletion(String s, int k) {
        int n = s.length();
        HashMap<Character, Integer> map = new HashMap<>();

        for(char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch,0)+1);
        }

        List<Map.Entry<Character,Integer>> list = new ArrayList<>(map.entrySet());

        list.sort(Map.Entry.comparingByValue());

        int d = list.size() - k;

        if(d <= 0) return 0;
        int result = 0;
        for(int i = 0; i<d; i++){
            result += list.get(i).getValue();
        }
        return result;

    }
}