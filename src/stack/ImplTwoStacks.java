package stack;

public class ImplTwoStacks {

    public static void main(String[] args) {
        twoStacks ts = new twoStacks(5);
        ts.push1(2);
        ts.push1(3);
        ts.push1(1);
        ts.push2(10);
        ts.push2(20);
        ts.push2(30);
        ts.pop1();
        ts.pop1();
        ts.pop1();
        ts.pop1();
    }
}

//{ Driver Code Starts


// } Driver Code Ends



class twoStacks {
    int[] arr;
    int top1;
    int top2;
    int size;
    twoStacks() {}

    public twoStacks(int size) {
        this.size = size;
        top1 = -1;
        top2 = size;
        arr = new int[size];
    }

    // Function to push an integer into the stack1.
    void push1(int x) {
        // code here
        if(top1<top2-1){
            top1++;
            arr[top1] = x;
        }else {
            System.out.println("Over flow");
        }

    }

    // Function to push an integer into the stack2.
    void push2(int x) {
        // code here
        if(top1<top2-1){
            top2--;
            arr[top2] = x;
        }else {
            System.out.println("Over flow");
        }

    }

    // Function to remove an element from top of the stack1.
    int pop1() {
        // code here
        if(top1>=0){
            int popped = arr[top1];
            top1--;
            return popped;
        }else {
            // top1 = -1;
            System.out.println("Under flow");
            return 0;
        }

    }

    // Function to remove an element from top of the stack2.
    int pop2() {
        // code here
        if(top2 <= size-1){
            int popped = arr[top2];
            top2++;
            return popped;
        }else {
            // top2 = size;
            System.out.println("Under flow");
            return 0;
        }

    }
}

