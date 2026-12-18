// HAWKBOTS JAVA | LESSON 17: A Method With Inputs (Parameters)
//   Parameters let you hand a method some values to work with, so it can do
//   something a little different each time you call it.
//
//   Parameters are variables listed in the parentheses.
//   When you call the method, the values you pass in ("arguments")
//   get copied into those parameter variables.
//
//       static void printScore(String team, int points) { ... }
//
//       printScore("Hawkbots", 42);   // team = "Hawkbots", points = 42
//
//   - Each parameter needs a type and a name. Separate them with commas.
//   - Arguments are matched by ORDER, not by name. The first argument goes
//     into the first parameter, the second into the second, and so on.
//   - The types must match: printScore(42, "Hawkbots") is an error.
//   - Parameters only exist inside their method. main can't use "team".
//

public class Lesson17_MethodWithParameters {
    public static void main(String[] args) {
        printScore("Hawkbots", 42);
        printScore("Rivals", 38);
    }

    static void printScore(String team, int points) {
        System.out.println(team + " scored " + points + " points");
    }
}

// MINI TASK | Run the original first, then predict, edit, and run again.
// Change: Add one more call to printScore inside main(). Pass "Rookies" first and 27 second.
// Check: A third line should say "Rookies scored 27 points". Leave the method definition alone.
