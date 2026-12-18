class Solution {
    public int largestRectangleArea(int[] heights) {
        Deque<Integer> stack = new ArrayDeque<>();
        int length = heights.length;
        int maxArea = 0;

        for (int i = 0; i <= length; i++) {
            // 1. Safely get currentHeight first (0 acts as a sentinel to flush the stack at the end)
            int currentHeight = (i == length) ? 0 : heights[i];

            // 2. Check !stack.isEmpty() and use a while loop to process all taller bars
            while (!stack.isEmpty() && currentHeight < heights[stack.peek()]) {
                // 3. Pop the bar being evaluated; its height forms the rectangle
                int height = heights[stack.pop()];
                
                // The new top of the stack is the first bar to the left that is shorter
                int leftBoundary = stack.isEmpty() ? -1 : stack.peek();
                int rightBoundary = i;
                
                int width = rightBoundary - leftBoundary - 1;
                int area = height * width;
                maxArea = Math.max(area, maxArea);
            }

            if (i < length) {
                stack.push(i);
            }
        }

        return maxArea;
    }
}
