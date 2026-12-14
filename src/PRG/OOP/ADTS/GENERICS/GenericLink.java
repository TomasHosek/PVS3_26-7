package PRG.OOP.ADTS.GENERICS;

public class GenericLink<T> {

    T data;
    GenericLink<T> next;

    void printLink() {

        GenericLink<T> curr = this;

        while (curr.next != null) {

            System.out.printf("|data: %s| ->", curr.data.toString());
            curr = curr.next;
        }
    }
}

class MyQueue<E> {

    GenericLink<E> first, last;

    void enqueue(E toAdd) {

        GenericLink<E> link = new GenericLink<>();
        link.data = toAdd;

        if (first == null) {

            first = link;
        }

        else {

            last.next = link;
        }

        last = link;
    }

    E dequeue() {

        if (first == null) {

            return null;
        }

        E toReturn = first.data;
        first = first.next;

        return toReturn;
    }

    int getSize() {

        int sizeCounter = 1;
        GenericLink<E> helper = first;

        if (helper == null) {

            return 0;
        }

        while (helper.next != null){
            sizeCounter++;
            helper = helper.next;
        }
        return sizeCounter;
    }

    boolean isEmpty(){
        return first == null;
    }

    E peek() {

        if (first == null) {

            return null;
        }

        return first.data;
    }

    static void main() {

        MyQueue<Integer> integerQueue = new MyQueue<>();

        integerQueue.enqueue(4);
        integerQueue.enqueue(6);
        integerQueue.enqueue(7);
        integerQueue.enqueue(1);

        System.out.println(integerQueue.peek());
    }
}