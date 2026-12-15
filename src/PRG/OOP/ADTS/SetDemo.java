package PRG.OOP.ADTS;

import java.util.ArrayList;
import java.util.Collections;

public class SetDemo {

    static void main() {

        ArrayList<Integer> numbers = new ArrayList<>();

        int randomNumber = 0;

        while (numbers.contains(randomNumber)) {

            randomNumber = ((int)(Math.random()*151));
        }

        Collections.sort(numbers);
        System.out.println(numbers);
    }
}