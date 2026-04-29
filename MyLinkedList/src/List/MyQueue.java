package List;

public class MyQueue<T> {

    private MyLinkedList<T> list;
    private int capacity;

    public MyQueue(int capacity) {
        this.capacity = capacity;
        this.list = new MyLinkedList<>();
    }

    public void push(T data) {
        if (isFull()) {
            System.out.println("Cola llena");
            return;
        }
        list.addLast(data);
    }

    public T pop() {
        if (isEmpty()) {
            System.out.println("Cola vacía");
            return null;
        }

        T first = list.getFirst();
        list.removeFirst();
        return first;
    }

    public T peek() {
        return list.getFirst();
    }

    public boolean isEmpty() {
        return list.size() == 0;
    }

    public boolean isFull() {
        return list.size() >= capacity;
    }

    public void clear() {
        list = new MyLinkedList<>();
    }

    public int size() {
        return list.size();
    }

    public int getCapacity() {
        return capacity;
    }
}