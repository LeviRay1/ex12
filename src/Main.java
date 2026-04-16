class StackFullException extends Exception {}

class StackEmptyException extends Exception {}


class Stack<E> {
    private E[] elements;
    private int index = 0;
    private int size;

    public Stack() {
    }

    Stack(int size) {
        elements = (E[]) new Object[size];
        this.size = size;
    }

    void push(E element ) throws StackFullException {
        if (index >= size) {
            throw new StackFullException();
        }

        elements[index] = element;
        index++;
    }

    E pop () throws StackEmptyException {
        if (index == 0) {
            throw new StackEmptyException();
        }

        E returnElement = elements[index - 1];
        index--;
        return returnElement;
    }
}
class Queue<E> {
    private E[] elements;
    private int index = 0;
    private int size;


    public Queue() {
    }

    Queue(int size) {
        elements = (E[]) new Object[size];
        this.size = size;
    }

    void enqueue(E element ) {

        elements[index] = element;
        index++;
    }

    E dequeue ()  {


        E returnElement = elements[0];
        System.arraycopy(elements, 1, elements, 0, --index);
        this.elements[index] = null;
        return returnElement;
    }
}


public class Main {
    public static void main(String[] agrs) {
        Stack<String> strings = new Stack<>(2);
        Queue<Double> doubleq = new Queue<>(2);
        try {
            strings.push("Hello");
            strings.push("World");
            System.out.println(strings.pop());
            System.out.println(strings.pop());
        } catch (StackFullException | StackEmptyException e) {
            e.printStackTrace();


        }
        try {
            doubleq.enqueue(2.0);
            doubleq.enqueue(3.0);
            System.out.println(doubleq.dequeue());
            System.out.println(doubleq.dequeue());
        }catch (Exception e){
            System.out.println(e);
        }
    }
}