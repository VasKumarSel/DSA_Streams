package queue;

import java.util.ArrayDeque;
import java.util.Queue;

public class ImplStackUsingQueue {
    public static void main(String[] args) {
        MyStack my = new MyStack();
    }
}

class MyStack {
    Queue<Integer> q1;
    Queue<Integer> q2;

    public MyStack() {
        q1 = new ArrayDeque<>();
        q2 = new ArrayDeque<>();
    }

    public void push(int x) {
        q1.offer(x);
    }

    public int pop() {
        while(q1.size() > 1){
            int dequeued = q1.poll();
            q2.offer(dequeued);
        }
        int popped = q1.poll();
        q1 = q2;
        return popped;
    }

    public int top() {
        while(q1.size() > 1){
            int dequeued = q1.poll();
            q2.offer(dequeued);
        }
        int popped = q1.poll();
        q2.offer(popped);
        q1 = q2;
        return popped;
    }

//    public boolean empty() {
//
//    }
}
