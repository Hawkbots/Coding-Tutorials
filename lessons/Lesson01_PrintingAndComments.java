// HAWKBOTS JAVA | LESSON 01: Printing & Comments
//   A program is a list of instructions. The computer follows them in order,
//   one at a time, from top to bottom.
//
//   - System.out.println(...) prints a line of text to the console
//     (the terminal panel at the bottom of the screen).
//     "println" is short for "print line". That's a lowercase L, not a capital I.
//   - Text goes inside double quotes: "like this"
//   - Every instruction (a "statement") ends with a semicolon ;
//     If you forget one, Java shows an error and won't run your program.
//   - Anything after // is a COMMENT. Java ignores it; it's a note for humans.
//     Putting // in front of a line of code "comments it out", so it won't run.
//
//   WHAT'S ALL THE OTHER STUFF? The "public class ..." and "public static void main ..."
//   lines are setup that every Java program needs. You don't have to understand
//   them yet. Just know that your code goes between the { } braces under main.
//   Java starts running at the first line inside main.
//
//   Broke something? Type  lesson reset 1  in the terminal to get the original back.
//

public class Lesson01_PrintingAndComments {
    public static void main(String[] args) {
        System.out.println("Hello, robot!");
        System.out.println("Statements run one at a time, top to bottom.");
        // System.out.println("This line is commented out, so it never runs.");
    }
}

// MINI TASK | Run the original first, then predict, edit, and run again.
// Change: Uncomment the last println by deleting the two slashes at the start of that line.
// Check: The console now prints a third line. Add another println that says "HawkBots 4619".
