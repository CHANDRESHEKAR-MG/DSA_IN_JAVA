
public class Basic_queue {

    int queue[];
    int front;
    int rear;
    int capacity;
    int count;

    Basic_queue(int size) {
        queue = new int[size];
        capacity = size;
        front = 0;
        rear = 0;
        count = 0;//count is used to keep track of the number of elements in the queue
    }

    // Insertion
    public void enqueue(int item) {
        if (isFull()) {
            System.out.println("Overflow");
            return;
        }

        System.out.println("Inserting " + item);
        queue[rear] = item;
        rear = (rear + 1) % capacity;//5th values inserted at 0th index of the array bcz 5%5=0 so 
        // why capacity is used to wrap around the rear index when it reaches the end of the array
        //capacity giving circular array 
        // if 1st index is empty then it will be filled with new element

        //capacity is used to wrap around the rear index when it reaches the end of the array
        count++;
    }

    // Deletion
    public int dequeue() {
        if (isEmpty()) {
            System.out.println("Underflow");
            return -1;
        }

        int x = queue[front];
        System.out.println("Removing " + x);

        front = (front + 1) % capacity;
        count--;

        return x;
    }

    // Get front element
    public int peek() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return -1;
        }

        return queue[front];
    }

    // Get size
    public int size() {
        return count;
    }

    // Check empty
    public boolean isEmpty() {
        return count == 0;
    }

    // Check full
    public boolean isFull() {
        return count == capacity;
    }

    // Display queue
    public void show() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return;
        }

        System.out.print("Queue elements: ");

        for (int i = 0; i < count; i++) {
            int index = (front + i) % capacity;
            System.out.print(queue[index] + " ");
        }

        System.out.println();
    }

    public static void main(String[] args) {

        Basic_queue q = new Basic_queue(5);

        q.enqueue(1);
        q.enqueue(2);
        q.enqueue(3);

        q.show();

        q.dequeue();

        q.show();

        q.enqueue(4);
        q.enqueue(5);
        q.enqueue(8);
        q.show();
        q.dequeue();

        q.show();
        System.out.println("Queue capacity: " + q.capacity);
    }
}
