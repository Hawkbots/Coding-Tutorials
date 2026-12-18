// HAWKBOTS JAVA | LESSON 20: ArrayList - set, remove, contains
//   - .set(index, item)  replaces the item at that position
//   - .remove(item)      deletes that item; everything after slides down
//   - .contains(item)    true if the item is in the list
//

import java.util.ArrayList;

public class Lesson20_ArrayListChanges {
    public static void main(String[] args) {
        ArrayList<String> targets = new ArrayList<>();
        targets.add("Speaker");
        targets.add("Amp");
        targets.add("Trap");

        targets.set(0, "Source");
        System.out.println("After set: " + targets);         // [Source, Amp, Trap]

        targets.remove("Amp");
        System.out.println("After remove: " + targets);      // [Source, Trap]

        boolean hasTrap = targets.contains("Trap");
        System.out.println("Has Trap: " + hasTrap);          // true
    }
}

// MINI TASK | Run the original first, then predict, edit, and run again.
// Change: At the end of main(), print targets.get(1) after "New index 1: " using +.
// Check: It should say "New index 1: Trap". Which item moved when Amp was removed?
