// HAWKBOTS JAVA | LESSON 16: A Method With No Inputs
//
//       static void printSeparator() { ... }
//              ^^^^ ^^^^^^^^^^^^^^ ^^
//              |    name           no inputs
//              "void" = gives nothing back
//
//   Calling it:  printSeparator();
//

public class Lesson16_MethodNoInputs {
    public static void main(String[] args) {
        printSeparator();   // Java jumps into printSeparator() here.
        System.out.println("Between the separators");
        printSeparator();   // same code, reused - no copy/paste needed
    }

    static void printSeparator() {
        System.out.println("------------------------------------------");
    }
}

// MINI TASK | Run the original first, then predict, edit, and run again.
// Change: Inside printSeparator(), change the row of dashes to "== HawkBots ==". Do not change the calls in main().
// Check: Both separator lines should change. How many times did you have to edit the text?
