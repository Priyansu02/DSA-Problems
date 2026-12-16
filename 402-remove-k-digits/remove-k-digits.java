
class Solution {
    public String removeKdigits(String num, int k) {

        Stack<Character> st = new Stack<>();

        for (int i = 0; i < num.length(); i++) {

            char a = num.charAt(i);

            // Remove larger digits from the stack
            while (!st.isEmpty() && k > 0 && st.peek() > a) {
                st.pop();
                k--;
            }

            st.push(a);
        }

        // If k digits are still remaining
        while (k > 0 && !st.isEmpty()) {
            st.pop();
            k--;
        }

        // Construct the answer
        StringBuilder s = new StringBuilder();

        while (!st.isEmpty()) {
            s.append(st.pop());
        }

        s.reverse();

        // Remove leading zeros
        while (s.length() > 0 && s.charAt(0) == '0') {
            s.deleteCharAt(0);
        }

        if (s.length() == 0) {
            return "0";
        }

        return s.toString();
    }
}
