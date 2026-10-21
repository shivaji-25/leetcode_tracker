// Last updated: 21/10/2026, 09:21:12
1class Solution {
2    public void moveZeroes(int[] nums) {
3      ArrayList<Integer> zero=new ArrayList<>();
4      ArrayList<Integer> non_zero=new ArrayList<>();
5      for(int i=0;i<nums.length;i++){
6        if(nums[i]==0){
7            zero.add(nums[i]);
8        }
9        else{
10            non_zero.add(nums[i]);
11        }
12      }
13      non_zero.addAll(zero);
14     for(int i=0;i<non_zero.size();i++){
15        nums[i]=non_zero.get(i);
16     }
17    }
18}