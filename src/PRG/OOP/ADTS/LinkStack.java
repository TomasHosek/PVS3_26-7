package PRG.OOP.ADTS;

public class LinkStack<T> implements MyStack<E> {

    @Override
    public void load(T bullet) {

    }

    @Override
    public T pop() {
        return "";
    }

    @Override
    public E peek() {
        return "";
    }

    @Override
    public boolean isEmpty() {
        return false;
    }
}

class MyLink {

    public String current;
    public MyLink next;

    public MyLink(String current) {

        this.current = current;
    }

    public void setNext(MyLink next) {

        this.next = next;
    }
}