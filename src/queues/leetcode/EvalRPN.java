package queues.leetcode;

import java.util.Stack;

public class EvalRPN {
   
    public int evalRPN(String[] tokens) {
        // use the stack to store the numbers and each time we see an operator, pop the top two numbers and apply the operator
        // ["2","1","-","3","*"]
        // ((2 + 1) * 3) = 9
        
        Stack<Integer> stack = new Stack<>();

        for (String token : tokens) {
            if (token.equals("+")) {
                stack.push(stack.pop() + stack.pop());
            } else if (token.equals("-")) {
                int b = stack.pop();
                int a = stack.pop();
                stack.push(a - b);
            } else if (token.equals("*")) {
                stack.push(stack.pop() * stack.pop());
            } else if (token.equals("/")) {
                int b = stack.pop();
                int a = stack.pop();
                stack.push(a / b);
            } else {
                stack.push(Integer.parseInt(token));
            }
        }

        return stack.pop();
    }

}
