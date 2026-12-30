class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character,Integer> eran=new HashMap<>();
        HashMap<Character,Integer> eran1=new HashMap<>();
        for(char i:s.toCharArray()) eran.put(i,eran.getOrDefault(i,0)+1);
        for( char i:t.toCharArray()) eran1.put(i,eran1.getOrDefault(i,0)+1);
        boolean ans=eran.equals(eran1);
        return ans;



                
        
    }
}