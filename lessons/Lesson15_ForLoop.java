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
//   The order is: 1, then check 2, run the block, do 3, check 2, run the block,
//   do 3, ... until 2 is false. The three parts are split by semicolons.
//
//   - "i" is just a variable name. Programmers use i for counters out of habit.
//   - A variable made in the for line only exists inside that loop. That's why
//     the countdown below can make its own new "int i".
//

public class Lesson15_ForLoop {
    public static void main(String[] args) {
        // Counting up
        for (int i = 1; i <= 5; i++) {
            System.out.println("  Pass number " + i);
        }

        // The same thing written as a while loop, for comparison:
        int j = 1;              // 1. start
        while (j <= 5) {        // 2. keep going if true
            System.out.println("  Pass number " + j);
            j++;                // 3. after each pass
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
