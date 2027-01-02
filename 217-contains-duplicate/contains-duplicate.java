class Solution {
    public boolean containsDuplicate(int[] nums) {
        int n=nums.length;
        HashMap <Integer,Integer> eran=new HashMap<>();
        for(int i: nums){
            eran.put(i,eran.getOrDefault(i,0)+1);

        }
        for(int i:eran.keySet()){
            if(eran.get(i)>1){
                return true;
            }
        }
        return false;
        
       
    }
}