class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        int n = s.length();

        for (int i = 0; i < n; i++) {
            char si = s.charAt(i);
            if (si == '(' || si == '{' || si == '[') {
                stack.push(si);
            } else {
                if (stack.isEmpty()) return false;
                char c = stack.pop();
                int flag = 0;

                if (si == ')' && c == '(' || si == '}' && c == '{' || si == ']' && c == '[') {
                    flag = 1;
                }

                if (flag == 0) {
                    return false;
                }    
            }
        }
        return (stack.isEmpty()) ? true : false;
    }
}