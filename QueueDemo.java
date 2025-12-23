import java.util.ArrayList;

class MyQueue {
    private ArrayList<Integer> list = new ArrayList<>();

    public void enqueue(int value) {
        list.add(value); // add at end
    }

    public int dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return -1; // or throw exception
        }
        return list.remove(0); // remove first
    }

    public int front() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return -1;
        }
        return list.get(0); // first element
    }

    // check empty
    public boolean isEmpty() {
        return list.isEmpty();
    }

    // size of queue
    public int size() {
        return list.size();
    }
}

public class QueueDemo {
    public static void main(String[] args) {
        MyQueue queue = new MyQueue();
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);

        System.out.println("Front = " + queue.front());
        System.out.println("Dequeued = " + queue.dequeue());
        System.out.println("Front after dequeue = " + queue.front());
    }
}
