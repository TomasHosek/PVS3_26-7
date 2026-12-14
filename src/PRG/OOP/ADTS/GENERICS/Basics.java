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

    static void main() {

        Integer[] array = {1, 2, 3};
        String[] stringArray = {"hruska", "Rudolf", "Diebledor Doubledoor"};
    }
}