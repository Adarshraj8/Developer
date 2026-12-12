class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        
        Map<Integer,Integer> countMap = new HashMap<>();
        // Count the frequency of each number
       for(int num:nums){
          countMap.put(num,countMap.getOrDefault(num,0)+1);
        }
         //Create a Min-Heap ordered by frequency (smallest frequency at the top)
         // Define the rulebook (Min-Heap by frequency)
        PriorityQueue<Integer> pq = new PriorityQueue<>(
            (a,b)->countMap.get(a)-countMap.get(b)
        );
         
        // Sorting happens HERE automatically during offer() and poll()
        for(int key:countMap.keySet()){
            pq.offer(key);

            if(pq.size()>k){
                pq.poll();
            }
        }
      
      //build result array
      int array[] = new int[k];
      for(int i=0;i<k;i++){
        array[i]=pq.poll();
      }
      return array;
    }
}