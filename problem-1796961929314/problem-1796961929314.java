// Last updated: 11/12/2026, 09:35:29
1class Solution {
2    public int missingNumber(int[] nums) {
3       ArrayList<Integer> data=new ArrayList<>();
4       for(int i=0;i<nums.length;i++){
5        data.add(nums[i]);
6       }
7       Collections.sort(data);
8       if(data.get(0)!=0){
9        return 0;
10       }
11       for(int i=0;i<data.size()-1;i++){
12        int cur=data.get(i);
13        int next=data.get(i+1);
14        if(next!=cur+1){
15         return cur+1;
16        }
17       }
18       return data.get(data.size()-1)+1;
19       
20    }
21}
22
23
24
25
26
27
28