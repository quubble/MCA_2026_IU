import java.util.TreeSet;
import java.util.Iterator;

public class TreeSetExample {

    public static void main(String[] args) {

        // 1. Create a TreeSet
        TreeSet<Integer> set = new TreeSet<>();

        // 2. Add elements
        set.add(10);
        set.add(30);
        set.add(20);
        set.add(50);
        set.add(40);
        set.add(20); // Duplicate elements are ignored

        System.out.println("TreeSet: " + set);

        // 3. Add multiple elements
        set.addAll(java.util.Arrays.asList(60, 70, 80));
        System.out.println("After addAll: " + set);

        // 4. Get first and last elements
        System.out.println("First Element: " + set.first());
        System.out.println("Last Element: " + set.last());

        // 5. Remove an element
        set.remove(30);
        System.out.println("After remove: " + set);

        // 6. Check whether element exists
        System.out.println("Contains 20: " + set.contains(20));

        // 7. Check if set is empty
        System.out.println("Is Empty: " + set.isEmpty());

        // 8. Get higher element (next greater)
        System.out.println("Higher than 40: " + set.higher(40));

        // 9. Get lower element (next smaller)
        System.out.println("Lower than 40: " + set.lower(40));

        // 10. Get ceiling element (greater than or equal)
        System.out.println("Ceiling of 45: " + set.ceiling(45));

        // 11. Get floor element (less than or equal)
        System.out.println("Floor of 45: " + set.floor(45));

        // 12. Get elements less than 60
        System.out.println("HeadSet: " + set.headSet(60));

        // 13. Get elements greater than or equal to 40
        System.out.println("TailSet: " + set.tailSet(40));

        // 14. Get elements within a range
        System.out.println("SubSet: " + set.subSet(20, 70));

        // 15. Iterate using for-each
        System.out.println("Using for-each:");
        for (Integer num : set) {
            System.out.println(num);
        }

        // 16. Iterate using Iterator
        System.out.println("Using Iterator:");
        Iterator<Integer> itr = set.iterator();

        while (itr.hasNext()) {
            System.out.println(itr.next());
        }

        // 17. Descending order
        System.out.println("Descending Set: " + set.descendingSet());

        // 18. Get size
        System.out.println("Size: " + set.size());

        // 19. Remove first and last elements
        set.pollFirst();
        set.pollLast();
        System.out.println("After pollFirst and pollLast: " + set);

        // 20. Clear all elements
        set.clear();
        System.out.println("After clear: " + set);
    }
}
