class Solution {
    public int majorityElement(int[] nums) {
        
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int num:nums){

            map.put(num,map.getOrDefault(num,1)+1);
        }
        //find key with max count
        int maxCount=0;
        int majority=0;
        for( Map.Entry<Integer,Integer> m:map.entrySet()){
            if(m.getValue()>maxCount){
                maxCount=m.getValue();
                majority=m.getKey();
            }
        }
        return majority;
    }
}