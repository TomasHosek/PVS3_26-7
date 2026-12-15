package PRG.OOP.ADTS;

public class GenericStack<T> implements MyStack<T> {

    T[] data;
    int stackTop;

    private static final int BASE_SIZE = 17;

    public GenericStack() {

        data = (T[]) new Object[BASE_SIZE];
        stackTop = 0;
    }

    private void expandArray() {

        T[] newStack = (T[]) new Object[(int) (data.length * 1.5)];

        for (int i = 0; i < data.length; i++) {

            newStack[i] = data[i];
        }

        data = newStack;
    }

    @Override
    public void load(T bullet) {

        data[stackTop] = bullet;
        stackTop++;
    }

    @Override
    public T pop() {

        if (stackTop == 0) {

            return null;
        }

        T casing = data[stackTop-1];
        stackTop--;
        return casing;
    }

    @Override
    public T peek() {

        if (isEmpty()) {

            return null;
        }

        return data[stackTop - 1];
    }

    @Override
    public boolean isEmpty() {

        return stackTop == 0;
    }

    static void main() {

        GenericStack stack = new GenericStack();
        stack.load("1");
        stack.load("2");
        System.out.println(stack.peek());
        stack.load("3");
        stack.load("4");
        stack.load("5");
        System.out.println(stack.peek());
        stack.pop();
        stack.pop();
        System.out.println(stack.peek());
    }
}