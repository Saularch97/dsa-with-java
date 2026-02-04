package queues.leetcode;

import java.util.Stack;

public class QueueUsingStacks {
    // queue is FIFO
    // stack is LIFO

    // if we push 1, 2, 3, 4
    //  when whe push is to the back, but when we pop is from the front
}

class MyQueue {

    // 1, 2, 3, 4, 5
    Stack<Integer> input = new Stack<>();
    Stack<Integer> output = new Stack<>();

    public void push(int x) {
        input.push(x);
        // 1, 2
    }

    public void pop() {
        if (output.empty())
            while (!input.empty())
                output.push(input.pop());

        output.pop();
    }

    public int peek() {
        if (output.empty())
            while (!input.empty())
                output.push(input.pop());
        return output.peek();
    }

    public boolean empty() {
        return input.empty() && output.empty();
    }
}