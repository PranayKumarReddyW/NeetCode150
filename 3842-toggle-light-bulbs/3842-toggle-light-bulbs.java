class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Map<Integer,Integer> map = new TreeMap<>();
        for(int i:bulbs){
            map.put(i,map.getOrDefault(i,0)+1);
        } 
        List<Integer> ans = new ArrayList<>();
        for(int i:map.keySet()){
            if(map.get(i) % 2 != 0){
                ans.add(i);
            }
        }
        return ans;
    }
}