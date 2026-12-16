class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b)->b-a);
        for(int i:stones){
            pq.add(i);
        }
        while(pq.size() > 1){
            int temp1 = pq.poll();
            int temp2 = pq.poll();
            if(temp1 != temp2){
                pq.add(Math.abs(temp1-temp2));
            }
        }
        return pq.size() == 0 ? 0 : pq.poll();
    }
}