package Bosscoder_Module_2.Session5_8Aug.Stack;

public class StackClass {

    private int[] arr;
    private int top;

    StackClass(int capacity) {
        arr = new int[capacity];
        top = -1;
    }

    public void push(int val) {
        if (top == arr.length - 1) {
            System.out.println("Stack Overflow");
            return;
        }
        top++;
        arr[top] = val;
    }

    public int pop() {
        if (top == -1) {
            System.out.println("Stack Underflow");
            return -1;
        }
        int value = arr[top];
        top--;
        return value;
    }

    public void printStack() {
        for (int i : arr) {
            System.out.println(i);
        }
    }
    // public int isEmpty(){
    // if(arr)
    // }

    public static void main(String[] args) {
        StackClass stack = new StackClass(3);
        stack.push(10);
        stack.printStack();
        stack.push(20);
        stack.printStack();
        stack.pop();
        stack.push(30);
        stack.pop();
        stack.pop();

    }

}