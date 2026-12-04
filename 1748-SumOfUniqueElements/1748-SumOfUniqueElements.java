// Last updated: 04/12/2026, 19:07:07
class Solution {
    public int sumOfUnique(int[] nums) {
        ArrayList <Integer> map=new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            map.add(nums[i]);
        }
        int sum=0;
        for(int i=0;i<map.size();i++){
            int count=0;
            for(int j=0;j<map.size();j++){
                if(map.get(i).equals(map.get(j))){
                    count++;
                }
            }
            if(count==1){
                sum+=map.get(i);
            }
        }
        return sum;
    }
}