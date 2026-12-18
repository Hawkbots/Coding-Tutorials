// HAWKBOTS JAVA | LESSON 06: Integer Division & Remainder
//   GOTCHA: when you divide an int by an int, Java throws away the decimal part.
//       7 / 2   gives 3    (not 3.5!)
//       7.0 / 2 gives 3.5  (a double is involved, so the decimal is kept)
//
//   %  ("modulo") gives the REMAINDER left over after dividing.
//       7 % 2   gives 1    (7 = 2*3 + 1)
//

public class Lesson06_IntegerDivisionAndRemainder {
    public static void main(String[] args) {
        int intResult = 7 / 2;
        System.out.println(intResult);       // 3

        double doubleResult = 7.0 / 2;
        System.out.println(doubleResult);    // 3.5

        int remainder = 7 % 2;
        System.out.println(remainder);       // 1
    }
}

// MINI TASK | Run the original first, then predict, edit, and run again.
// Change: Try 17 / 5, 17.0 / 5, and 17 % 5 in place of the three expressions. Keep the decimal point in 17.0.
// Check: The results should be 3, 3.4, and 2. Which one is the remainder?
