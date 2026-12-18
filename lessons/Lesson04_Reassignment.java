// HAWKBOTS JAVA | LESSON 04: Changing a Variable (Re-assignment)
//   You can put a new value in an existing box. The old value is gone.
//   Only write the type the FIRST time (when you create the variable).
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
