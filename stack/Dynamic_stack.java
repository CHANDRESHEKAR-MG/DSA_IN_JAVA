public class  Dynamic_stack {
    int[] arr;
    int top;

    Dynamic_stack(int size) {
        arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = 0;
        }
        top = -1;
    }

    void push(int x) {
        if (top == arr.length - 1) {
            System.out.println("Stack Overflow, expanding stack...");
            expand();
        }
        arr[++top] = x;
    }

void expand() {
        int[] newArr = new int[arr.length * 2];
        for (int i = 0; i < arr.length; i++) {
            newArr[i] = arr[i];
        }
        arr = newArr; //copying the elements of the old array to the new array
    }

    int pop() {
        if (top == -1) {
            System.out.println("Stack Underflow");
            return -1;
        }
        else if (top < arr.length / 4) {
            System.out.println("Stack Underflow, shrinking stack...");
            shrink();
        }
        return arr[top--];
    }
    void shrink() {
        int newSize = Math.max(arr.length / 2, 1);
        int[] newArr = new int[newSize];
        for (int i = 0; i <= top; i++) {
            newArr[i] = arr[i];
        }
        arr = newArr;
    }

    int peek() {
        if (top == -1) {
            System.out.println("Stack is empty");
            return -1;
        }
        return arr[top];
    }

    boolean isEmpty() {
        return top == -1;
    }

    void display() {
        if (top == -1) {
            System.out.println("Stack is empty");
            return;
        }
        for (int i = top; i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Dynamic_stack stack = new Dynamic_stack(5);
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.display();
        stack.push(40);
        stack.push(50);
        stack.push(60); // This will cause the stack to expand
        stack.display();
        stack.pop();
        stack.pop();
        stack.display();
        stack.pop();
        stack.pop();
        stack.pop(); // This will cause the stack to shrink
        stack.display();    
    }

}