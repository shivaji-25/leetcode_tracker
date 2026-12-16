// Last updated: 16/12/2026, 09:42:30
class Solution {
    public String largestNumber(int[] nums) {
       String arr[]=new String [nums.length];
       for(int i=0;i<nums.length;i++){
        arr[i]=String.valueOf(nums[i]);
       }
       for(int i=0;i<arr.length;i++){
        for(int j=0;j<arr.length-1-i;j++){
            String o1=arr[j]+arr[j+1];
            String o2=arr[j+1]+arr[j];
            if(o2.compareTo(o1)>0){
                String temp=arr[j];
                arr[j]=arr[j+1];
                arr[j+1]=temp;

            }
        }
       }
       if(arr[0].equals("0"))return "0";
       StringBuilder res=new StringBuilder();
       for(int i=0;i<arr.length;i++){
        res.append(arr[i]);
       }
      return res.toString();
    }
}