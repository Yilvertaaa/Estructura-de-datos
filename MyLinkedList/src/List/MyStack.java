package List;

public class MyStack<T> {

    private MyLinkedList<T> list;
    private int capacity;

    public MyStack(int capacity) {
        this.capacity = capacity;
        this.list = new MyLinkedList<>();
    }

    // push
    public void push(T data) {
        if (isFull()) {
            System.out.println("Pila llena");
            return;
        }
        list.addFirst(data);
    }

    // pop
    public T pop() {
        if (isEmpty()) {
            System.out.println("Pila vacía");
            return null;
        }

        T top = list.getFirst();
        list.removeFirst();
        return top;
    }

    // peek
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
