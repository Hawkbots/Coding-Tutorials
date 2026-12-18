// HAWKBOTS JAVA | LESSON 09: Comparisons Produce Booleans
//   A comparison asks a yes/no question. The answer is a boolean:
//   true means "yes" and false means "no".
//     >   greater than            <   less than
//     >=  greater than or equal   <=  less than or equal
//     ==  equal to                !=  not equal to
//
//   GOTCHA:  =  means "put a value in a box"
//           ==  means "are these equal?"
//
//   - Two-symbol comparisons like >= and != have no space in the middle.
//   - You can store the answer in a boolean variable, like below. Soon you'll
//     use comparisons to make decisions (Lesson 11).
//   - == works for numbers and booleans. To check if two Strings hold the
//     same text, use .equals(...) instead:   robotName.equals("Hawkbot")
//

public class Lesson09_Comparisons {
    public static void main(String[] args) {
        int ballsLoaded = 3;

        boolean hasBalls = ballsLoaded > 0;                // "is 3 greater than 0?"
        System.out.println("Has balls: " + hasBalls);      // true

        boolean isFull = ballsLoaded == 5;                 // "is 3 equal to 5?"
        System.out.println("Is full: " + isFull);          // false

        boolean notEmpty = ballsLoaded != 0;               // "is 3 not equal to 0?"
        System.out.println("Not empty: " + notEmpty);      // true
    }
}

// MINI TASK | Run the original first, then predict, edit, and run again.
// Change: Change ballsLoaded from 3 to 5. Predict which comparison flips before you run.
// Check: Is full should change to true. The two other answers should stay true.
