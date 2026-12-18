// HAWKBOTS JAVA | LESSON 11: if
//   An if statement runs a block of code ONLY when its condition is true.
//   The block is everything between the curly braces { }.
//
//       if (condition) {
//           // runs only when condition is true
//       }
//
//   - The condition goes inside parentheses ( ). It must be something that is
//     true or false, like a boolean variable or a comparison (Lesson 09).
//   - If the condition is false, Java skips the whole block and keeps going
//     after the closing brace }.
//   - Don't put a semicolon right after  if (condition)  . That ends the if
//     early, and the block below it will ALWAYS run.
//   - Code inside the braces is indented (pushed to the right). Java doesn't
//     need this, but it lets people see at a glance what's inside the block.
//

public class Lesson11_If {
    public static void main(String[] args) {
        int ballsLoaded = 3;

        if (ballsLoaded > 0) {
            System.out.println("We have balls to shoot!");   // inside the block
        }

        System.out.println("This line always runs.");         // outside the block
    }
}

// MINI TASK | Run the original first, then predict, edit, and run again.
// Change: Change ballsLoaded from 3 to 0 and run again.
// Check: Only "This line always runs." should appear. Which println is inside the braces?
