//JavaCollection: Linked List

import java.util.*;

public class Main {

    public static void main(String[] args) {

        // 1. Create a LinkedList
        LinkedList<String> employees = new LinkedList<>();

        // 2. add() - Add elements
        employees.add("Rahul");
        employees.add("Priya");
        employees.add("Amit");
        employees.add("Sneha");

        System.out.println("1. Original List: " + employees);

        // 3. addFirst() - Add element at beginning
        employees.addFirst("John");
        System.out.println("2. After addFirst(): " + employees);

        // 4. addLast() - Add element at end
        employees.addLast("David");
        System.out.println("3. After addLast(): " + employees);

        // 5. get() - Access element using index
        System.out.println("4. Element at index 2: "
                           + employees.get(2));

        // 6. set() - Update an element
        employees.set(1, "Kiran");
        System.out.println("5. After set(): " + employees);

        // 7. removeFirst() - Remove first element
        employees.removeFirst();
        System.out.println("6. After removeFirst(): " + employees);

        // 8. removeLast() - Remove last element
        employees.removeLast();
        System.out.println("7. After removeLast(): " + employees);

        // 9. contains() - Search an element
        System.out.println("8. Contains Amit? "
                           + employees.contains("Amit"));

        // 10. size() - Get number of elements
        System.out.println("9. List size: " + employees.size());

        // 11. Collections.sort() - Sort elements
        Collections.sort(employees);
        System.out.println("10. Sorted List: " + employees);

        // Bonus: Iterate through LinkedList
        System.out.println("Displaying employees:");

        for (String employee : employees) {
            System.out.println(employee);
        }

        // Bonus: clear() - Remove all elements
        employees.clear();
        System.out.println("After clear(): " + employees);
    }
}
