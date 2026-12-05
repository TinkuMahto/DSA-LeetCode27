class Solution {
    public String resultingString(String s) {
        Stack<Character> stack = new Stack<>();

        for(int i=0; i<s.length(); i++) {
            char ch = s.charAt(i);
            if(!stack.isEmpty()) {
                char c = stack.peek();
               
                if(c == (char)('a' + (ch - 'a' + 1) % 26) || ch == (char)('a' + (c - 'a' + 1) % 26) ){
                    stack.pop();
                    continue;
                }
            }
            stack.push(ch);
        }
        StringBuilder str = new StringBuilder();
        while(!stack.isEmpty()){
            str.insert(0,stack.pop());
        }
        return str.toString();
    }
}