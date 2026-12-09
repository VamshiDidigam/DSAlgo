class Solution {
    public int maxArea(int[] height) {
        int left = 0;
        int right = height.length - 1;

        int maxArea = 0;

        while (left < right) {

            // Calculate area using the shorter height
            int area = Math.min(height[left], height[right])
                       * (right - left);

            maxArea = Math.max(maxArea, area);

            // Move the pointer at the shorter height
            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }

        return maxArea;
    }
}
