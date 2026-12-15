class Solution {
    public boolean isValid(String s) {
       Deque<Character> stack = new ArrayDeque<>();

       for (Character c: s.toCharArray()){
        if(c == '(' || c == '{' || c == '['){
            stack.push(c);
        }
        else{
            if(stack.isEmpty()) return false;

            char opening = stack.pop();

            if (opening == '(' && c == ')') {
                    // valid
                } else if (opening == '{' && c == '}') {
                    // valid
                } else if (opening == '[' && c == ']') {
                    // valid
                } else {
                    return false;
                }
        }

       }
       return stack.isEmpty(); 
    }
}
