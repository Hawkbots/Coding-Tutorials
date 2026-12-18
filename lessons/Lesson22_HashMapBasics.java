// HAWKBOTS JAVA | LESSON 22: HashMap - put, get, size
//
//       HashMap<String, Integer> points = new HashMap<>();
//               ^^^^^^  ^^^^^^^
//               key     value
//               type    type
//
//   - .put(key, value)  stores a value under that key
//   - .get(key)         looks up the value for that key
//   - .size()           how many key-value pairs there are
//
//   NOTE: a HashMap does NOT keep things in the order you added them.
//

import java.util.HashMap;

public class Lesson22_HashMapBasics {
    public static void main(String[] args) {
        HashMap<String, Integer> points = new HashMap<>();

        points.put("Speaker", 2);
        points.put("Amp", 1);
        points.put("Trap", 5);

        System.out.println("Points table: " + points);
        System.out.println("Size: " + points.size());          // 3

        int trapPoints = points.get("Trap");
        System.out.println("Trap is worth " + trapPoints);     // 5
    }
}

// MINI TASK | Run the original first, then predict, edit, and run again.
// Change: Before the first println, add points.put("Park", 3);. After the last println, print points.get("Park").
// Check: Size should be 4, and the final line should be 3. The order in the points table may vary.
