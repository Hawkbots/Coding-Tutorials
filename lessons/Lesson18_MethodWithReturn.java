// HAWKBOTS JAVA | LESSON 18: A Method That Gives Back an Answer (return)
//   A void method DOES something (like printing). A method with a return type
//   ANSWERS something, and hands the answer back to you.
//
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
//   - Think of the call add(10, 2) as being replaced by its answer, 12.
//   - The answer must match the type: a method marked int must return an int.
//   - Every possible path through the method must reach a return. In clamp()
//     below, each of the three branches has its own return.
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
            return min;        // too low: give back the lowest allowed value
        } else if (value > max) {
            return max;        // too high: give back the highest allowed value
        } else {
            return value;      // already in range: give it back unchanged
        }
    }
}

// MINI TASK | Run the original first, then predict, edit, and run again.
// Change: In the line that assigns speed, change the first argument to clamp from 1.5 to 0.6. Update the label in the next println to match.
// Check: The clamp(0.6, 0, 1) line should end with 0.6. Why did clamp return the original value this time?
