// HAWKBOTS JAVA | LESSON 14: while Loop
//   A while loop is like an if that keeps repeating:
//   it checks the condition, runs the block, then checks again...
//   until the condition becomes false.
//
//       while (condition) {
//           // repeats while condition is true
//       }
//
//   Here's how the loop below starts and ends:
//       Is 0.0 < 3000.0?     yes -> run the block (RPM becomes 500.0)
//       Is 500.0 < 3000.0?   yes -> run the block (RPM becomes 1000.0)
//       ...
//       Is 3000.0 < 3000.0?  no  -> skip to the first line after the loop
//   One trip through the block is called a "pass" (or an "iteration").
//
//   GOTCHA: if nothing inside the loop ever makes the condition false,
//           it loops forever!
//   STUCK? If your program never stops, click in the terminal and press
//   Ctrl+C to stop it.
//

public class Lesson14_WhileLoop {
    public static void main(String[] args) {
        double currentRPM = 0.0;
        int steps = 0;

        while (currentRPM < 3000.0) {
            currentRPM += 500.0;    // this line is what lets the loop end
            steps++;                // count how many passes we've made
            System.out.println("  Spinning up: " + currentRPM);
        }

        System.out.println("Reached " + currentRPM + " RPM in " + steps + " steps.");
    }
}

// MINI TASK | Run the original first, then predict, edit, and run again.
// Change: Change the increment in currentRPM += 500.0 to 700.0. Predict how many times the loop runs.
// Check: The last line should report 3500.0 RPM in 5 steps. Why did it stop above 3000?
