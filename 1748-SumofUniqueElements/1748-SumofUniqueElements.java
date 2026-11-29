// Last updated: 29/11/2026, 19:26:20
1class Solution {
2    public int sumOfUnique(int[] nums) {
3        ArrayList <Integer> map=new ArrayList<>();
4        for(int i=0;i<nums.length;i++){
5            map.add(nums[i]);
6        }
7        int sum=0;
8        for(int i=0;i<map.size();i++){
9            int count=0;
10            for(int j=0;j<map.size();j++){
11                if(map.get(i).equals(map.get(j))){
12                    count++;
13                }
14            }
15            if(count==1){
16                sum+=map.get(i);
17            }
18        }
19        return sum;
20    }
21}