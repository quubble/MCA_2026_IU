//Java collections: ArrayList

import java.util.*;

public class Main {

    public static void main(String[] args) {

        // 1. Creating an ArrayList
        ArrayList<String> fruits = new ArrayList<>();

        // 2. add() - Add elements
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Mango");
        fruits.add("Orange");
        fruits.add("Banana");

        System.out.println("1. Original List: " + fruits);

        // 3. get() - Access element using index
        System.out.println("2. Element at index 2: "
                           + fruits.get(2));

        // 4. set() - Update an element
        fruits.set(1, "Grapes");
        System.out.println("3. After update: " + fruits);

        // 5. remove() - Remove element
        fruits.remove("Orange");
        System.out.println("4. After removing Orange: " + fruits);

        // 6. size() - Get number of elements
        System.out.println("5. List size: " + fruits.size());

        // 7. contains() - Check element availability
        System.out.println("6. Contains Mango? "
                           + fruits.contains("Mango"));

        // 8. indexOf() - Find element position
        System.out.println("7. Index of Banana: "
                           + fruits.indexOf("Banana"));

        // 9. isEmpty() - Check whether list is empty
        System.out.println("8. Is list empty? "
                           + fruits.isEmpty());

        // 10. Collections.sort() - Sort elements
        Collections.sort(fruits);
        System.out.println("9. Sorted List: " + fruits);

        // Bonus: Loop through ArrayList
        System.out.println("10. Displaying all elements:");

        for (String fruit : fruits) {
            System.out.println(fruit);
        }

        // Bonus: clear() - Remove all elements
        fruits.clear();
        System.out.println("After clear(): " + fruits);
    }
}
