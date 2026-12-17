// Last updated: 17/12/2026, 10:28:51
class Solution {
    public int minSteps(String s, String t) {
        HashMap <Character,Integer> map=new HashMap<>();
        for(int i=0;i<s.length();i++){
            char a=s.charAt(i);
            map.put(a,map.getOrDefault(a,0)+1);
        }
        for(int j=0;j<t.length();j++){
            char b=t.charAt(j);
            map.put(b,map.getOrDefault(b,0)-1);
        }
        int steps=0;
       for(int count : map.values()){
        if(count>0){
            steps+=count;
        }
       }
       return steps;

    }
}