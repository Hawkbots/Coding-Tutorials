// HAWKBOTS JAVA | LESSON 13: if / else if / else
//   Checks conditions in order, top to bottom.
//   The FIRST one that is true wins; the rest are skipped.
//   The final else catches everything that didn't match.
//

public class Lesson13_ElseIf {
    public static void main(String[] args) {
        int ballsLoaded = 3;
        double currentRPM = 2500.0;

        if (ballsLoaded > 0 && currentRPM >= 3000.0) {
            System.out.println("Firing!");
        } else if (ballsLoaded > 0) {
            // only reached when the first condition was false
            System.out.println("Balls loaded but RPM too low, spinning up...");
        } else {
            System.out.println("No balls loaded.");
        }
    }
}

// MINI TASK | Run the original first, then predict, edit, and run again.
// Change: Change ballsLoaded to 0. Leave currentRPM alone. Predict which branch runs before testing.
// Check: You should see only "No balls loaded." Why did the first two branches both get skipped?
