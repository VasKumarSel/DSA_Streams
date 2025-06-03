package stack;
import java.util.*;
public class StackImpl {

    public static void main(String[] args) {
        Stack stack = new Stack(2);
        stack.push(2);
        stack.push(4);


        System.out.println(stack.peek());

//        System.out.println(stack.pop());
//
//        System.out.println(stack.peek());
//
//        System.out.println(stack.pop());
//
//        System.out.println(stack.pop());
    }
}

class Stack{
    int[] arr;
    int size;
    int top;

    public Stack(int size) {
        this.size = size;
        this.arr = new int[size];
        top = -1;
    }

    boolean push(int val){
        top++;
        if(top > size-1){
            System.out.println("Stack Over Flow");
            top--;
            return false;
        }
        arr[top] = val;
        return true;
    }

    int pop(){
        if(top < 0){
            System.out.println("Stack under Flow");
            return -1;
        }
        int val = arr[top];
        top--;
        return val;
    }

    int peek(){
        for(int i=0;i<arr.length;i++){
            System.out.println(i+" "+arr[i]);
        }
        return arr[top];
    }
}
