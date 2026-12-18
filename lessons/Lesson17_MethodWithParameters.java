// HAWKBOTS JAVA | LESSON 17: A Method With Inputs (Parameters)
//   Parameters are variables listed in the parentheses.
//   When you call the method, the values you pass in ("arguments")
//   get copied into those parameter variables.
//
//       static void printScore(String team, int points) { ... }
//
//       printScore("Hawkbots", 42);   // team = "Hawkbots", points = 42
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
