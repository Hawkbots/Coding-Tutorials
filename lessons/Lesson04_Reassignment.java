// HAWKBOTS JAVA | LESSON 04: Changing a Variable (Re-assignment)
//   You can put a new value in an existing box. The old value is gone.
//
//   - Only write the type the FIRST time (when you create the variable).
//     If you write the type again, Java thinks you're making a second box
//     with the same name, and shows an error.
//   - The new value must be the same type: ballsLoaded can't become "three".
//   - A println shows what's in the box AT THAT MOMENT. Changing the box
//     later doesn't change lines that were already printed.
//

public class Lesson04_Reassignment {
    public static void main(String[] args) {
        int ballsLoaded = 3;
        System.out.println(ballsLoaded);  // 3

        ballsLoaded = 1;                  // no "int" here - the box already exists
        System.out.println(ballsLoaded);  // 1

        String robotName = "Hawkbot";
        System.out.println(robotName);
    }
}

// MINI TASK | Run the original first, then predict, edit, and run again.
// Change: After the last println, reassign robotName to "Hawkbot 2" without writing String again. Print it again.
// Check: You should see Hawkbot followed by Hawkbot 2 on the next line.
