// HAWKBOTS JAVA | LESSON 12: if / else
//   else gives a second path that runs when the condition is FALSE.
//   Exactly one of the two blocks will run - never both, never neither.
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
