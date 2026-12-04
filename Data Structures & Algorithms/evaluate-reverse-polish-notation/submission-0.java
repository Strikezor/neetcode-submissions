class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st = new Stack<>();
        for (String s : tokens) {
            if (s.equals("+") || s.equals("-") || s.equals("*") || s.equals("/")) {
                Integer b = st.pop();
                Integer a = st.pop();
                String sign = s;
                Integer res = 0;
                switch (sign) {
                    case "+":
                        res = a + b;
                        break;
                    case "-":
                        res = a - b;
                        break;
                    case "*":
                        res = a * b;
                        break;
                    case "/":
                        res = a / b;
                        break;
                }
                st.push(res);
            } else {
                st.push(Integer.parseInt(s));
            }
        }
        return st.peek();
    }
}