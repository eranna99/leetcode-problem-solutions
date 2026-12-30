class Solution {
    public String kthDistinct(String[] arr, int k) {
        if(arr.length<k) return "";
        HashMap<String,Integer> eran=new LinkedHashMap<>();
        for(String s:arr){
            eran.put(s,eran.getOrDefault(s,0)+1);
        }
        int count=0;
        String ans="";
        for(String s:eran.keySet()){
           if(eran.get(s)==1){
            count++;
            if(count==k){
                
                return s;
            }

           }
        //    count++;
        }
        //  return "";
        // System.out.println(ans);
        return "";
    }
}