// HAWKBOTS JAVA | LESSON 09: Comparisons Produce Booleans
//   A comparison asks a yes/no question. The answer is a boolean.
//     >   greater than            <   less than
//     >=  greater than or equal   <=  less than or equal
//     ==  equal to                !=  not equal to
//
//   GOTCHA:  =  means "put a value in a box"
//           ==  means "are these equal?"
//

public class Lesson09_Comparisons {
    public static void main(String[] args) {
        int ballsLoaded = 3;

        boolean hasBalls = ballsLoaded > 0;
        System.out.println("Has balls: " + hasBalls);      // true

        boolean isFull = ballsLoaded == 5;
        System.out.println("Is full: " + isFull);          // false

        boolean notEmpty = ballsLoaded != 0;
        System.out.println("Not empty: " + notEmpty);      // true
    }
}

// MINI TASK | Run the original first, then predict, edit, and run again.
// Change: Change ballsLoaded from 3 to 5. Predict which comparison flips before you run.
// Check: Is full should change to true. The two other answers should stay true.
