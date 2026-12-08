class Solution {
    public int maxArea(int[] heights) {

        int i = 0;
        int j = heights.length - 1;
        int max = 0, curr;

        while( i < j){

            if( heights[i] < heights[j]) {
                curr = heights[i] * ( j - i);
                i++;
            } else if (  heights[i] > heights[j] ){
                curr = heights[j] * ( j - i);
                j--;
            } else {
                curr = heights[j] * ( j - i);
                i++;
            }

            if( curr > max) max = curr;

        }

        return max;
        
    }
}
