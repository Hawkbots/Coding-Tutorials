// HAWKBOTS JAVA | LESSON 23: HashMap - update, containsKey, remove
//   - .put() on a key that already exists REPLACES the old value
//     (keys are unique - one key can only have one value)
//   - .containsKey(key)  true if that key is in the map
//   - .remove(key)       deletes the key and its value
//
//   - There's no separate "update" command. Using .put again IS the update.
//   - Use .containsKey before .get when a key might be missing. That avoids
//     the null crash from Lesson 22.
//   - Removing a key that isn't in the map does nothing. It doesn't crash.
//

import java.util.HashMap;

public class Lesson23_HashMapChanges {
    public static void main(String[] args) {
        HashMap<String, Integer> points = new HashMap<>();
        points.put("Speaker", 2);
        points.put("Amp", 1);
        points.put("Trap", 5);

        points.put("Amp", 2);   // rule change: Amp is now worth 2
        System.out.println("Amp is now worth " + points.get("Amp"));  // 2

        points.remove("Trap");
        System.out.println("After remove: " + points);

        if (points.containsKey("Trap")) {      // check first, so .get is safe
            System.out.println("Trap is worth " + points.get("Trap"));
        } else {
            System.out.println("No Trap entry.");
        }
    }
}

// MINI TASK | Run the original first, then predict, edit, and run again.
// Change: Change points.remove("Trap") to points.remove("Amp"). Leave the containsKey check for Trap alone.
// Check: The last line should now say "Trap is worth 5". Which key is missing from the map instead?
