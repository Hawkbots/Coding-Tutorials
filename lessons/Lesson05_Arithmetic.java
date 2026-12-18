// HAWKBOTS JAVA | LESSON 05: Arithmetic
//   +  add      -  subtract      *  multiply      /  divide
//
//   - Multiply is * (Shift+8), not x.
//   - You can do math with variables, not just with plain numbers.
//     Java looks up the value in each box, then does the math.
//   - Java follows normal math order: * and / happen before + and -.
//     Use parentheses ( ) to control the order, just like in math class.
//
//   Dividing two whole numbers has a surprise. You'll see it in the next lesson.
//

public class Lesson05_Arithmetic {
    public static void main(String[] args) {
        int scored = 10;
        int penalties = 2;

        int finalScore = scored - penalties;   // Java uses 10 - 2
        System.out.println(finalScore);   // 8

        int doubled = scored * 2;
        System.out.println(doubled);      // 20

        double targetRPM = 3500.0;
        double halfSpeed = targetRPM / 2;
        System.out.println(halfSpeed);    // 1750.0

        int noParens = 2 + 3 * 4;         // multiply first: 2 + 12
        int withParens = (2 + 3) * 4;     // parentheses first: 5 * 4
        System.out.println(noParens);     // 14
        System.out.println(withParens);   // 20
    }
}

// MINI TASK | Run the original first, then predict, edit, and run again.
// Change: In both noParens and withParens, change the 4 to a 5. Predict both results before running.
// Check: The last two lines should be 17 and 25. Which operation happened first in each one?
