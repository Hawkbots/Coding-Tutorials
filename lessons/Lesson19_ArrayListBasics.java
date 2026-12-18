// HAWKBOTS JAVA | LESSON 19: ArrayList - create, add, size, get
//   An ArrayList holds many values, in order, under one name. It grows as you
//   add items, so you don't need to know ahead of time how many there will be.
//
//       ArrayList<String> targets = new ArrayList<>();
//                 ^^^^^^
//                 type of the items inside, in angle brackets
//
//   - "new ArrayList<>()" builds a new, empty list and puts it in the box.
//   - The dot in targets.add(...) means "ask the targets list to do this."
//
//   - .add(item)    puts an item at the end
//   - .size()       how many items are in the list
//   - .get(index)   the item at that position
//
//   GOTCHA: positions ("indexes") start at 0, not 1!
//           A list of 3 items has indexes 0, 1, 2.
//           Asking for an index that doesn't exist, like get(3) on that list,
//           crashes the program with an "IndexOutOfBoundsException" error.
//
//   The "import" line at the top tells Java where to find ArrayList.
//   Without it, Java doesn't know what ArrayList means.
//

import java.util.ArrayList;

public class Lesson19_ArrayListBasics {
    public static void main(String[] args) {
        ArrayList<String> targets = new ArrayList<>();   // starts empty
        System.out.println("Size: " + targets.size());   // 0

        targets.add("Speaker");    // index 0
        targets.add("Amp");        // index 1
        targets.add("Trap");       // index 2

        System.out.println("Targets: " + targets);       // [Speaker, Amp, Trap]
        System.out.println("Size: " + targets.size());   // 3
        System.out.println("Index 0: " + targets.get(0)); // Speaker
        System.out.println("Index 2: " + targets.get(2)); // Trap
    }
}

// MINI TASK | Run the original first, then predict, edit, and run again.
// Change: Add targets.add("Park"); after the three existing adds. Change the final get(2) to get(3) and update its label to Index 3.
// Check: The second Size should be 4, and Index 3 should be Park. Why is its index 3, not 4?
