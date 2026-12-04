class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int[] res = new int[n];
        Stack<int[]> st = new Stack<>();
        
        for(int i = 0; i < n; i++){
            int curr = temperatures[i];
            while(!st.empty() && curr > st.peek()[0]){
                int[] pair = st.pop();
                res[pair[1]] = i - pair[1];
            }
            st.push(new int[]{curr,i});
        }
        return res;
    }
}
