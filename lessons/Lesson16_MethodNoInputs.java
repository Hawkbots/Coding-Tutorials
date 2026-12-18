// HAWKBOTS JAVA | LESSON 16: A Method With No Inputs
//   A method is a named group of instructions. You write the steps once, then
//   "call" the method by name whenever you want those steps to run.
//   main is a method too. It's the one Java runs first.
//
//       static void printSeparator() { ... }
//              ^^^^ ^^^^^^^^^^^^^^ ^^
//              |    name           no inputs
//              "void" = gives nothing back
//
//   Calling it:  printSeparator();
//
//   - When Java reaches a call, it jumps into the method, runs every line in
//     it, then comes back and continues with the line after the call.
//   - Write the method inside the class's braces, but OUTSIDE main's braces.
//   - For now, start every method with "static". You'll learn why later.
//   - Method names use camelCase, like variables. Most start with a verb,
//     because a method does something.
//

public class Lesson16_MethodNoInputs {
    public static void main(String[] args) {
        printSeparator();   // Java jumps into printSeparator() here.
        System.out.println("Between the separators");
        printSeparator();   // same code, reused - no copy/paste needed
    }

    // This method sits outside main, but main can still call it.
    static void printSeparator() {
        System.out.println("------------------------------------------");
    }
}

// MINI TASK | Run the original first, then predict, edit, and run again.
// Change: Inside printSeparator(), change the row of dashes to "== HawkBots ==". Do not change the calls in main().
// Check: Both separator lines should change. How many times did you have to edit the text?
