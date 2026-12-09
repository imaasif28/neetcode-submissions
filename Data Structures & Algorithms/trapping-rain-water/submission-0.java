class Solution {
    public int trap(int[] height) {
        int[] leftMax = new int[height.length];
        int[] rightMax = new int[height.length];

        int maxWater = 0;

        for(int i=0; i<height.length; i++){
            leftMax[i] = Math.max(height[i], i==0 ? 0: leftMax[i-1]);
        }

        for(int i=height.length -1; i>=0; i--){
            rightMax[i] = Math.max(height[i], i==height.length -1 ? 0: rightMax[i+1]);
        }

        for(int i=0; i<height.length; i++){
            maxWater += Math.min(leftMax[i], rightMax[i]) - height[i];
        }
        return maxWater;
    }
}
