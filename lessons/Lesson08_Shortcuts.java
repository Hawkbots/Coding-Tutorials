// HAWKBOTS JAVA | LESSON 08: Shortcuts
//   Programmers update variables so often that Java has shortcuts:
//     x += 5;   is the same as   x = x + 5;
//     x -= 5;   is the same as   x = x - 5;
//     x++;      is the same as   x = x + 1;
//     x--;      is the same as   x = x - 1;
//
//   How to read  x = x + 5:  "take what's in x, add 5, and put the answer
//   back in x." Java does the right side first, then stores it on the left.
//   That's why it isn't nonsense, even though it looks wrong in math class.
//
//   x++ is said "x plus plus". It's used for counting up by one.
//   You'll see these shortcuts all the time in loops (Lessons 14 and 15).
//

public class Lesson08_Shortcuts {
    public static void main(String[] args) {
        int score = 0;

        score = score + 5;                       // the long way
        System.out.println("Score: " + score);   // 5

        score += 5;                              // the shortcut
        System.out.println("Score: " + score);   // 10

        score++;
        System.out.println("Score: " + score);   // 11

        score--;
        System.out.println("Score: " + score);   // 10
    }
}

// MINI TASK | Run the original first, then predict, edit, and run again.
// Change: Replace score-- with score -= 3. Predict the last score before you run.
// Check: The last line should say Score: 8. Rewrite that shortcut the long way and check it gives the same result.
