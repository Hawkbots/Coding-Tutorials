// HAWKBOTS JAVA | LESSON 15: for Loop
//   A for loop is a while loop with the counter built in.
//   It's ideal when you know how many times to repeat.
//
//       for (int i = 1;   i <= 5;    i++) {
//            ^^^^^^^^^    ^^^^^^     ^^^
//            1. start     2. keep    3. after each
//            (runs once)  going if   pass, do this
//                         true
//

public class Lesson15_ForLoop {
    public static void main(String[] args) {
        // Counting up
        for (int i = 1; i <= 5; i++) {
            System.out.println("  Pass number " + i);
        }

        // The same thing written as a while loop, for comparison:
        int j = 1;
        while (j <= 5) {
            System.out.println("  Pass number " + j);
            j++;
        }

        // Counting down
        System.out.println("Countdown to launch:");
        for (int i = 5; i >= 1; i--) {
            System.out.println("  " + i);
        }
        System.out.println("  Launch!");
    }
}

// MINI TASK | Run the original first, then predict, edit, and run again.
// Change: In the first for loop only, change i <= 5 to i <= 3. Leave the while loop and countdown alone.
// Check: The first loop should print three pass numbers. The while loop below it still prints five.
