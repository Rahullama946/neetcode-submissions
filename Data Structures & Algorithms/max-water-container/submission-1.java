class Solution {
    public int maxArea(int[] heights) {
        int l  = 0;
        int r = heights.length-1;
        int maxArea = 0;
        while(l<r){
              int width = r-l;
                int height = Math.min(heights[r],heights[l]);
                int area = width * height;
                if(area>maxArea){
                    maxArea = area;
                }
                if(heights[l] > heights[r]){
                    r--;
                }else{
                    l++;
                }
        }
        return maxArea;


        // int maxArea = 0;
        // for(int i=0;i<heights.length;i++){
        //     for(int j =i+1;j<heights.length;j++){
        //         int width = j-i;
        //         int height = Math.min(heights[i],heights[j]);
        //         int area = width * height;
        //         if(area>maxArea){
        //             maxArea= area;
        //         }
        //     }
        // }
        // return maxArea;


    }
}
