// HAWKBOTS JAVA | LESSON 24: Looping Over a HashMap
//   .keySet() gives you all the keys. Loop over them with for-each,
//   then use .get(key) to look up each value.
//

import java.util.HashMap;

public class Lesson24_HashMapLoops {
    public static void main(String[] args) {
        HashMap<String, Integer> points = new HashMap<>();
        points.put("Speaker", 2);
        points.put("Amp", 1);
        points.put("Trap", 5);

        for (String zone : points.keySet()) {
            int value = points.get(zone);
            System.out.println("  " + zone + " -> " + value + " pts");
        }
    }
}

// MINI TASK | Run the original first, then predict, edit, and run again.
// Change: In the loop, change the lookup line to int value = points.get(zone) * 2;. Leave the original .put() lines alone.
// Check: The loop should print Speaker: 4, Amp: 2, and Trap: 10 using the existing -> format. The order may vary.
