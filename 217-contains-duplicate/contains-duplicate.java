class Solution {
    public boolean containsDuplicate(int[] nums) {
        int n=nums.length;
        HashMap <Integer,Integer> rana=new HashMap<>();

        // for(int i=0;i<n;i++){
        //     int key=nums[i];
        //     Rana.put(key,Rana.getOrDefault(key,0)+1);


        // }
        // int ans=0;
        // for(int a:Rana.keySet()){
        //     int b=Rana.get(a);
        //     if(b>1){
        //         ans+=1;
        //         break;
                
        //     }

        // }
        // if(ans>0) return true;
        // else return false;
        for(int i:nums){
            rana.put(i,rana.getOrDefault(i,0)+1);

        }
        for(int a: rana.keySet()){
            if(rana.get(a)>1) return true;
        }
        return false;
    }
}