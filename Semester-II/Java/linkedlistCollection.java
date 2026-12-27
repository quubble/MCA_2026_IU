
import java.util.LinkedList;
import java.util.Iterator;

public class LinkedListDemo {
    public static void main(String[] args) {

        // Create a LinkedList
        LinkedList<String> list = new LinkedList<>();

        // Add elements
        list.add("Apple");
        list.add("Banana");
        list.add("Mango");
        list.add("Orange");

        // Display the LinkedList
        System.out.println("LinkedList: " + list);

        // Add element at first position
        list.addFirst("Grapes");
        System.out.println("After adding first: " + list);

        // Add element at last position
        list.addLast("Pineapple");
        System.out.println("After adding last: " + list);

        // Remove an element
        list.remove("Banana");
        System.out.println("After removing Banana: " + list);

        // Get first and last elements
        System.out.println("First Element: " + list.getFirst());
        System.out.println("Last Element: " + list.getLast());

        // Display using Iterator
        System.out.println("Elements using Iterator:");

        Iterator<String> itr = list.iterator();

        while (itr.hasNext()) {
            System.out.println(itr.next());
        }

        // Display size
        System.out.println("Size of LinkedList: " + list.size());
    }
}
