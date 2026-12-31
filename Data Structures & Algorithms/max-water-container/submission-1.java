class Solution {
    public int maxArea(int[] heights) 
    {
        int area = 0,max_area = 0,l= 0,r = heights.length -1;
        while(l < r){
            int width = r - l;
            int min_height = Math.min(heights[l],heights[r]);
            area = width * min_height;
            max_area = Math.max(area,max_area);
            if(heights[l] < heights[r]) l++;
            else r --;
        }
        return max_area;
    }
}
