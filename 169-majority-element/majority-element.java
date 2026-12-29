class Solution {
    public int majorityElement(int[] nums) {
      int n=nums.length/2;
      HashMap <Integer,Integer> rana=new HashMap<>();
      for(int i=0;i<nums.length;i++){
        int key=nums[i];
    //     if(rana.containsKey(key)){
    //         int prev=rana.get(key);
    //         rana.put(key,prev+1);
    //     }else{
    //         rana.put(key,1);
    //     }
        rana.put(key,rana.getOrDefault(key,0)+1);
      } 
      int ans=-1;
    for(int s:rana.keySet()){
        int value=rana.get(s);
        if(value>n){
            ans=s;
            break;
        }
      }
    return ans;  
        
    }
}
