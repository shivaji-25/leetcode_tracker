// Last updated: 18/12/2026, 15:04:33
1class Solution {
2    public int[] topKFrequent(int[] nums, int k) {
3        HashMap <Integer,Integer> map=new HashMap<>();
4        for(int i=0;i<nums.length;i++){
5            int a=nums[i];
6            map.put(a,map.getOrDefault(a,0)+1);
7        }
8        ArrayList<Integer> list=new ArrayList<>(map.keySet());
9        list.sort((a,b)-> map.get(b)-map.get(a));
10        int res[]=new int [k];
11        for(int i=0;i<k;i++){
12            res[i]=list.get(i);
13        }
14        return res;
15    }
16}