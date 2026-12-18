// HAWKBOTS JAVA | LESSON 12: if / else
//   else gives a second path that runs when the condition is FALSE.
//   Exactly one of the two blocks will run - never both, never neither.
//
//       if (condition) {
//           // runs when condition is true
//       } else {
//           // runs when condition is false
//       }
//
//   - else has no condition of its own. It just means "otherwise."
//   - A boolean variable can be the whole condition. if (isEnabled) means
//     the same thing as if (isEnabled == true), but it's shorter.
//

public class Lesson12_IfElse {
    public static void main(String[] args) {
        boolean isEnabled = true;

        if (isEnabled) {
            System.out.println("Robot running.");
        } else {
            System.out.println("Robot disabled.");
        }
    }
}

// MINI TASK | Run the original first, then predict, edit, and run again.
// Change: Change isEnabled from true to false.
// Check: You should see only "Robot disabled." Switch it back and watch which branch runs.
