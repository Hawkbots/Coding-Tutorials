// HAWKBOTS JAVA | LESSON 19: ArrayList - create, add, size, get
//
//       ArrayList<String> targets = new ArrayList<>();
//                 ^^^^^^
//                 type of the items inside, in angle brackets
//
//   - .add(item)    puts an item at the end
//   - .size()       how many items are in the list
//   - .get(index)   the item at that position
//
//   GOTCHA: positions ("indexes") start at 0, not 1!
//           A list of 3 items has indexes 0, 1, 2.
//

import java.util.ArrayList;

public class Lesson19_ArrayListBasics {
    public static void main(String[] args) {
        ArrayList<String> targets = new ArrayList<>();   // starts empty
        System.out.println("Size: " + targets.size());   // 0

        targets.add("Speaker");
        targets.add("Amp");
        targets.add("Trap");

        System.out.println("Targets: " + targets);       // [Speaker, Amp, Trap]
        System.out.println("Size: " + targets.size());   // 3
        System.out.println("Index 0: " + targets.get(0)); // Speaker
        System.out.println("Index 2: " + targets.get(2)); // Trap
    }
}

// MINI TASK | Run the original first, then predict, edit, and run again.
// Change: Add targets.add("Park"); after the three existing adds. Change the final get(2) to get(3) and update its label to Index 3.
// Check: The second Size should be 4, and Index 3 should be Park. Why is its index 3, not 4?
