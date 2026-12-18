// HAWKBOTS JAVA | LESSON 21: Looping Over an ArrayList
//   Two ways to visit every item:
//   1. A normal for loop using indexes 0 .. size()-1  (you know this already!)
//   2. A "for-each" loop - shorter, when you don't need the index:
//
//       for (String target : targets) { ... }
//       read as: "for each String target IN targets"
//
//   GOTCHA: lists of numbers use Integer / Double (capital letter), not int / double.
//           ArrayList<Integer> works.  ArrayList<int> does not.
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
            scores.add(i * 10);
        }
        System.out.println("Scores: " + scores);   // [10, 20, 30, 40, 50]
    }
}

// MINI TASK | Run the original first, then predict, edit, and run again.
// Change: In the loop that fills scores, change the stopping condition from i <= 5 to i <= 3.
// Check: The last line should say Scores: [10, 20, 30]. The loops that print target names should not change.
