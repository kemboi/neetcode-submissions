class Solution {
    public int[] dailyTemperatures(int[] temperatures) {

        int[] result = new int[temperatures.length];

        Deque<Integer> stack = new ArrayDeque<Integer>();
        int previousTemp = -1;

        for(int i = 0; i< temperatures.length; i++){
            int currentTemp = temperatures[i];
            while (!stack.isEmpty() && currentTemp > temperatures[stack.peek()]){

                int prev= stack.pop();
                result[prev] = i - prev; 

            }
            stack.push(i);
        }
        return result; 
        
    }
}
