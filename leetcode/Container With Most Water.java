class Solution {
    public int maxArea(int[] height) {
        int n = height.length;
        int left = 0;
        int right = n-1;
        int currarea = 0;

        while(left<right){
            int wid = right-left;
            int hei = Math.min(height[left],height[right]);
            int tarea = wid*hei;

            currarea = Math.max(currarea,tarea);

            if(height[left]<height[right]){
                left++;
            }else{
                right--;
            }
        }
        return currarea;       
    }
}
