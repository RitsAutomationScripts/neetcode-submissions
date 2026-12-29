class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> map = new HashMap<>();
        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b) -> map.get(a) - map.get(b));
        for(int i: nums){
            map.put(i,map.getOrDefault(i,0)+1);
        }
        
        for(int i : map.keySet()){
                pq.offer(i);

                if( pq.size() >k){
                    pq.poll();
                }
        }
       int[] arr = new int[k];
       int count=0;
       for(int i: pq){
        arr[count++] = i;
       } 
return arr;

    }
}
