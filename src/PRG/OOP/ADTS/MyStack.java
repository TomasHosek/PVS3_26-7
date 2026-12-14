package PRG.OOP.ADTS;

public interface MyStack<E> {

    void load(E bullet);
    E pop();
    E peek();
    boolean isEmpty();
}