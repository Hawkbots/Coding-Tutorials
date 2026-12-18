// HAWKBOTS JAVA | LESSON 11: if
//   An if statement runs a block of code ONLY when its condition is true.
//   The block is everything between the curly braces { }.
//
//       if (condition) {
//           // runs only when condition is true
//       }
//

public class Lesson11_If {
    public static void main(String[] args) {
        int ballsLoaded = 3;

        if (ballsLoaded > 0) {
            System.out.println("We have balls to shoot!");
        }

        System.out.println("This line always runs.");
    }
}

// MINI TASK | Run the original first, then predict, edit, and run again.
// Change: Change ballsLoaded from 3 to 0 and run again.
// Check: Only "This line always runs." should appear. Which println is inside the braces?
