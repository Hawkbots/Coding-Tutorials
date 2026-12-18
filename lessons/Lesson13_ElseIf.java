// HAWKBOTS JAVA | LESSON 13: if / else if / else
//   Use this when there are more than two possible paths.
//   Java checks the conditions in order, top to bottom.
//   The FIRST one that is true wins; the rest are skipped.
//   The final else catches everything that didn't match.
//
//   - You can have as many "else if" parts as you need.
//   - The final else is optional. Without it, it's possible that no block runs.
//   - ORDER MATTERS: put the most specific check first. Below, if the
//     "ballsLoaded > 0" check came first, it would win every time balls were
//     loaded, and "Firing!" could never print.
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
            // only reached when BOTH conditions above were false
            System.out.println("No balls loaded.");
        }
    }
}

// MINI TASK | Run the original first, then predict, edit, and run again.
// Change: Change ballsLoaded to 0. Leave currentRPM alone. Predict which branch runs before testing.
// Check: You should see only "No balls loaded." Why did the first two branches both get skipped?
