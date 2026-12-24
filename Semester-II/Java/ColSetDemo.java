import java.util.*;

public class ColSetDemo {

    public static void main(String[] args) {

        // Creating HashSet
        Set<Integer> set = new HashSet<>();

        // 1. add() - Add elements
        set.add(10);
        set.add(20);
        set.add(30);
        set.add(40);
        set.add(50);

        System.out.println("Original Set: " + set);

        // 2. remove() - Remove an element
        set.remove(20);
        System.out.println("After Remove: " + set);

        // 3. contains() - Check element exists
        System.out.println("Contains 30: "
                + set.contains(30));

        // 4. size() - Get number of elements
        System.out.println("Size: " + set.size());

        // 5. isEmpty() - Check whether Set is empty
        System.out.println("Is Empty: " + set.isEmpty());

        // 6. clear() - Remove all elements
        // Demonstrated at the end

        // Creating another Set
        Set<Integer> set2 = new HashSet<>();

        set2.add(30);
        set2.add(40);
        set2.add(60);
        set2.add(70);

        // 7. addAll() - Add all elements
        set.addAll(set2);
        System.out.println("After addAll: " + set);

        // 8. removeAll() - Remove common elements
        set.removeAll(set2);
        System.out.println("After removeAll: " + set);

        // 9. retainAll() - Keep only common elements
        set.addAll(set2);
        set.retainAll(set2);
        System.out.println("After retainAll: " + set);

        // 10. iterator() - Iterate elements
        System.out.println("Using Iterator:");

        Iterator<Integer> itr = set.iterator();

        while (itr.hasNext()) {
            System.out.println(itr.next());
        }

        // clear() - Remove all elements
        set.clear();

        System.out.println("After clear: " + set);
        System.out.println("Is Empty: " + set.isEmpty());
    }
}
