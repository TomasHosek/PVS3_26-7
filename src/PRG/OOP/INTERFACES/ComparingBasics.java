package PRG.OOP.INTERFACES;
import PRG.OOP.ADTS.GENERICS.Basics;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

class Item implements Comparable<Item> {

    String name;
    int quantity;
    double price;

    public static final Comparator<Item> BY_PRICE = new Comparator<Item>() {

        @Override
        public int compare(Item o1, Item o2) {

            if (o1.price > o2.price) {

                return 1;
            }

            else if (o1.price < o2.price) {

                return -1;
            }

            else return 0;
        }
    };

    public static final Comparator<Item> BY_NAME = new Comparator<Item>() {

        @Override
        public int compare(Item o1, Item o2) {

            return o1.name.toLowerCase().compareTo(o2.name.toLowerCase());
        }
    };

    public Item(String name, int quantity, double price) {

        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }

    @Override
    public String toString() {

        return name + ", " + quantity + "×, " + price + "$";
    }

    @Override
    public int compareTo(Item o) {

        return Double.compare(this.price, o.price);
    }
}

public class ComparingBasics {

    public static <M extends Comparable<M>> M maxElements(M[] arr) {

        M max = arr[0];

        for (M prvek : arr) {

            if (max.compareTo(prvek) < 0) {

                max = prvek;
            }
        }

        return max;
    }

    static void printList(ArrayList<Item> items) {

        for (Item i : items){

            System.out.println(i);
        }
    }

    static void main() {

        ArrayList<Item> items = new ArrayList<>();

        items.add(new Item("Oříšky", 500, 2));
        items.add(new Item("Hrušky", 100, 0.33));
        items.add(new Item("Kuře na Habiře", 5, 8));
        items.add(new Item("Ruby fantasy Monster", 10000, 1.5));

        Item[] itemsArray = {items.get(0), items.get(1), items.get(2), items.get(3)};

        System.out.println(maxElements(itemsArray));
    }
}