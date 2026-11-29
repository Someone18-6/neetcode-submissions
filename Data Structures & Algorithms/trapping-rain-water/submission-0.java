
class Solution {

    public int[] leftmax(int[] height) {
        int n = height.length;
        int[] leftmax = new int[n];

        leftmax[0] = height[0];

        for (int i = 1; i < n; i++) {
            leftmax[i] = Math.max(leftmax[i - 1], height[i]);
        }

        return leftmax;
    }

    public int[] rightmax(int[] height) {
        int n = height.length;
        int[] rightmax = new int[n];

        rightmax[n - 1] = height[n - 1];

        for (int i = n - 2; i >= 0; i--) {
            rightmax[i] = Math.max(rightmax[i + 1], height[i]);
        }

        return rightmax;
    }

    public int trap(int[] height) {
        int n = height.length;

        if (n == 0) return 0;

        int[] leftmax = leftmax(height);
        int[] rightmax = rightmax(height);

        int sum = 0;

        for (int i = 0; i < n; i++) {
            int h = Math.min(leftmax[i], rightmax[i]) - height[i];

            sum += h;
        }

        return sum;
    }
}
