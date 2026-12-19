class Solution {
    public int longestConsecutive(int[] nums) {
        
       Set<Integer> set = new HashSet<>();

        if(nums==null||nums.length==0) return 0;
        for(int num:nums){
            set.add(num);
        }
             int maxLength=0;

             for(int n:set)
            if(!set.contains(n-1)){

               int currentsum=n;
                int  maxcount=1;
                 while(set.contains(currentsum+1)){
                    currentsum+=1;
                    maxcount++;
                 }
                 maxLength=Math.max(maxLength,maxcount);
            }
           
        
        return maxLength;
    }
}