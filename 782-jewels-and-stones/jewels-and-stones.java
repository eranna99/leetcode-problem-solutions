class Solution {
    public int numJewelsInStones(String jewels, String stones) {
        HashMap<Character,Integer> eran=new HashMap<>();
        for(int i=0;i<stones.length();i++){
            char ch=stones.charAt(i);
          eran.put(ch,eran.getOrDefault(ch,0)+1);
        } 
        int ans=0;
        for(int i=0;i<jewels.length();i++){
            char ch=jewels.charAt(i);
                if(eran.containsKey(ch)){
                    ans+=eran.get(ch);
                }
        }
        return ans;

        
    }
}