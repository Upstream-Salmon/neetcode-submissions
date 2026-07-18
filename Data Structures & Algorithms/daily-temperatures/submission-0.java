class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int[] result = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();
        for(int i = 0; i < n ; i++){
            while(!stack.isEmpty() && temperatures[i] > temperatures[stack.peek()]){
                int curr = stack.pop();
                result[curr] = i - curr;
            }
            stack.push(i);
        }
        while(!stack.isEmpty()){
            int curr = stack.poll();
            result[curr] = 0;
        }
        return result;
    }
}
