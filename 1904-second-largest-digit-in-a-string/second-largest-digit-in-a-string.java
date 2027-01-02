class Solution {
    public int secondHighest(String s) {
        TreeMap<Integer,Integer> eran=new TreeMap<>();
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)>47 & s.charAt(i)<58){
             int value=s.charAt(i)-'0';
             eran.put(value,eran.getOrDefault(value,0)+1);

            }
        }
        int l=(eran.size())-2;
        int a=0;
        for(int i:eran.keySet()){
            if(a==l){
                return i;
            }
            a++;
        }
        return -1;
    }
}