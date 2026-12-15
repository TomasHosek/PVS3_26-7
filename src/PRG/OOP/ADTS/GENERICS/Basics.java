package PRG.OOP.ADTS.GENERICS;

public class Basics {

    public static <T> void printArray(T[] arr) {

        for (T prvek : arr) {

            System.out.println(prvek.toString());
        }
    }

    public static <E> E lastElement(E[] arr) {

        E lastElement= arr[arr.length -1];

        return lastElement;
    }

    public static <M extends Comparable<M>> M maxElements(M[] arr) {

        M max = arr[0];

        for (M prvek : arr) {

            if (max.compareTo(prvek) < 0) {

                max = prvek;
            }
        }

        return max;
    }

    public int add(int a, int b) { return a + b; }

    void swap(int[] arr, int index1, int index2) {

        for (int i = 0; i < arr.length; i++) {

            int temp = arr[index1];
            arr[index1] = arr[index2];
            arr[index2] = temp;
        }
    }

    <T> void genericSwap(T[] arr, int index1, int index2) {

        T temp = arr[index1];
        arr[index1] = arr[index2];
        arr[index2] = temp;
    }

    <T extends Comparable<T>> T getMaxValue(T x, T y, T z) {

        if (x.compareTo(y) > 0 && x.compareTo(z) > 0) return x;

        else if (y.compareTo(z) > 0) return y;

        else return z;
    }

    static void main() {

        Integer[] array = {1, 2, 3};
        String[] stringArray = {"hruska", "Rudolf", "Diebledor Doubledoor"};
    }
}