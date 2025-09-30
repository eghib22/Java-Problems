import java.util.Arrays;

class ContainerWithMostWater {

    public static int maxArea(int[] height) {
        if (height == null || height.length < 2) {
            return 0;
        }
        
        int left = 0;
        int right = height.length - 1;
        int maxArea = 0;
        
        while (left < right) {
            int width = right - left;
            int currentHeight = Math.min(height[left], height[right]);
            int currentArea = width * currentHeight;
            maxArea = Math.max(maxArea, currentArea);
            
            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }
        
        return maxArea;
    }

    public static void main(String[] args) {
        int[] heights1 = {1, 8, 6, 2, 5, 4, 8, 3, 7};
        int[] heights2 = {1, 1};
        int[] heights3 = {4, 3, 2, 1, 4};
        int[] heights4 = {1, 2, 1};
        
        System.out.println("Heights: " + Arrays.toString(heights1) + " -> Max Area: " + maxArea(heights1));
        System.out.println("Heights: " + Arrays.toString(heights2) + " -> Max Area: " + maxArea(heights2));
        System.out.println("Heights: " + Arrays.toString(heights3) + " -> Max Area: " + maxArea(heights3));
        System.out.println("Heights: " + Arrays.toString(heights4) + " -> Max Area: " + maxArea(heights4));
    }
}
