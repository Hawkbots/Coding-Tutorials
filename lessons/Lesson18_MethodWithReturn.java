// HAWKBOTS JAVA | LESSON 18: A Method That Gives Back an Answer (return)
//   Replace "void" with a type to say what kind of answer comes back.
//   "return" sends that answer back to the line that called the method,
//   and the method stops right there.
//
//       static int add(int a, int b) { return a + b; }
//              ^^^
//              gives back an int
//
//       int total = add(10, 2);   // total = 12
//

public class Lesson18_MethodWithReturn {
    public static void main(String[] args) {
        int total = add(10, 2);
        System.out.println("add(10, 2) = " + total);           // 12

        double speed = clamp(1.5, 0.0, 1.0);
        System.out.println("clamp(1.5, 0, 1) = " + speed);     // 1.0

        // You can use a returned value directly, without a variable:
        System.out.println("clamp(-3, 0, 1) = " + clamp(-3.0, 0.0, 1.0)); // 0.0
    }

    static int add(int a, int b) {
        int result = a + b;
        return result;
    }

    // Keeps a value between min and max. Motor speeds must stay between -1.0 and 1.0,
    // so this kind of method is common in robot code.
    static double clamp(double value, double min, double max) {
        if (value < min) {
            return min;
        } else if (value > max) {
            return max;
        } else {
            return value;
        }
    }
}

// MINI TASK | Run the original first, then predict, edit, and run again.
// Change: In the line that assigns speed, change the first argument to clamp from 1.5 to 0.6. Update the label in the next println to match.
// Check: The clamp(0.6, 0, 1) line should end with 0.6. Why did clamp return the original value this time?
