// Last updated: 04/12/2026, 19:57:54
1class Solution {
2    public int[][] flipAndInvertImage(int[][] image) {
3        int res[][]=new int[image.length][image[0].length];
4        for(int i=0;i<image.length;i++){
5           for(int j=0;j<image[0].length;j++){
6            res[i][j]=image[i][image[0].length-1-j];
7           }
8        }
9        for(int i=0;i<res.length;i++){
10            for(int j=0;j<res[0].length;j++){
11                if(res[i][j]==0){
12                    res[i][j]=1;
13                }
14                else{
15                    res[i][j]=0;
16                }
17            }
18        }
19        return res;
20        
21    }
22}