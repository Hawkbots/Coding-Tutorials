// HAWKBOTS JAVA | LESSON 03: Other Types
//   The type describes what kind of value fits in the box.
//     int     - whole numbers:   5, -12, 3000
//     double  - decimal numbers: 3.14, 0.5, 3000.0
//     boolean - only true or false
//     String  - text, in double quotes (note the capital S!)
//

public class Lesson03_OtherTypes {
    public static void main(String[] args) {
        int ballsLoaded = 3;
        double targetRPM = 3000.5;
        boolean isAutonomous = true;
        String robotName = "Hawkbot";

        System.out.println(ballsLoaded);
        System.out.println(targetRPM);
        System.out.println(isAutonomous);
        System.out.println(robotName);
    }
}

// MINI TASK | Run the original first, then predict, edit, and run again.
// Change: Change isAutonomous from true to false, and change robotName to "Practice Bot".
// Check: The last two lines should be false and Practice Bot. Notice which value needs quotes.
