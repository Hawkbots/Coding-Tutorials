// HAWKBOTS JAVA | LESSON 24: Looping Over a HashMap
//   .keySet() gives you all the keys. Loop over them with for-each,
//   then use .get(key) to look up each value.
//
//       for (String zone : points.keySet()) { ... }
//       read as: "for each key (call it zone) in the points map"
//
//   - The loop variable must match the KEY type. These keys are Strings,
//     so the loop uses "String zone".
//   - Each pass, zone holds a different key. Every key is visited once.
//   - Remember, a HashMap has no set order, so the keys may not come out in
//     the order you put them in.
//

import java.util.HashMap;

public class Lesson24_HashMapLoops {
    public static void main(String[] args) {
        HashMap<String, Integer> points = new HashMap<>();
        points.put("Speaker", 2);
        points.put("Amp", 1);
        points.put("Trap", 5);

        for (String zone : points.keySet()) {
            int value = points.get(zone);    // look up the value for this key
            System.out.println("  " + zone + " -> " + value + " pts");
        }
    }
}

// MINI TASK | Run the original first, then predict, edit, and run again.
// Change: In the loop, change the lookup line to int value = points.get(zone) * 2;. Leave the original .put() lines alone.
// Check: The loop should print Speaker -> 4 pts, Amp -> 2 pts, and Trap -> 10 pts. The order may vary.
