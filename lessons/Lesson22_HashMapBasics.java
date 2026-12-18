// HAWKBOTS JAVA | LESSON 22: HashMap - put, get, size
//   A HashMap is a lookup table. You store each value under a "key", then use
//   the key to find the value again. It's like a dictionary: you look up a
//   word (the key) to find its meaning (the value).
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
//   - Like ArrayList, number types use a capital letter: Integer, not int.
//   - Printing a whole map shows each pair as key=value, like {Amp=1, Trap=5}.
//
//   NOTE: a HashMap does NOT keep things in the order you added them.
//   GOTCHA: .get on a key that isn't in the map gives back null, which means
//   "nothing." Putting null into an int box crashes the program with a
//   "NullPointerException" error. Lesson 23 shows how to check first.
//

import java.util.HashMap;

public class Lesson22_HashMapBasics {
    public static void main(String[] args) {
        HashMap<String, Integer> points = new HashMap<>();

        points.put("Speaker", 2);   // key "Speaker" -> value 2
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
