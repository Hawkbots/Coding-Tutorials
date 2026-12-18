// HAWKBOTS JAVA | LESSON 21: Looping Over an ArrayList
//   Two ways to visit every item:
//   1. A normal for loop using indexes 0 .. size()-1  (you know this already!)
//   2. A "for-each" loop - shorter, when you don't need the index:
//
//       for (String target : targets) { ... }
//       read as: "for each String target IN targets"
//
//   - In Way 1, notice  i < targets.size()  uses <, not <=. The last index is
//     always one less than the size, so <= would ask for an index that
//     doesn't exist and crash.
//   - In Way 2, "target" is a new variable. Each pass, it holds the next item
//     in the list. You can pick any name for it.
//
//   GOTCHA: lists of numbers use Integer / Double (capital letter), not int / double.
//           ArrayList<Integer> works.  ArrayList<int> does not.
//           You can still add plain numbers to the list, like scores.add(10).
//

import java.util.ArrayList;

public class Lesson21_ArrayListLoops {
    public static void main(String[] args) {
        ArrayList<String> targets = new ArrayList<>();
        targets.add("Speaker");
        targets.add("Amp");
        targets.add("Trap");

        // Way 1: index-based for loop
        for (int i = 0; i < targets.size(); i++) {
            System.out.println("  Target " + i + ": " + targets.get(i));
        }

        // Way 2: for-each loop
        for (String target : targets) {
            System.out.println("  -> " + target);
        }

        // Filling a list with a loop
        ArrayList<Integer> scores = new ArrayList<>();
        for (int i = 1; i <= 5; i++) {
            scores.add(i * 10);    // adds 10, then 20, then 30...
        }
        System.out.println("Scores: " + scores);   // [10, 20, 30, 40, 50]
    }
}

// MINI TASK | Run the original first, then predict, edit, and run again.
// Change: In the loop that fills scores, change the stopping condition from i <= 5 to i <= 3.
// Check: The last line should say Scores: [10, 20, 30]. The loops that print target names should not change.
