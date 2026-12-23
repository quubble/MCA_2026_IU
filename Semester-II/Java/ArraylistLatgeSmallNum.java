// find the smallest and the lasgest numbers in java collections using arraylist

import java.util.*;

public class ArraylistLatgeSmallNum{
    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();

        list.add(45);
        list.add(12);
        list.add(89);
        list.add(5);
        list.add(67);
        list.add(23);

        System.out.println("ArrayList: " + list);

        int smallest = Collections.min(list);
        int largest = Collections.max(list);

        System.out.println("Smallest number: " + smallest);
        System.out.println("Largest number: " + largest);
    }
}
