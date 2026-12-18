// HAWKBOTS JAVA | LESSON 03: Other Types
//   The type describes what kind of value fits in the box.
//     int     - whole numbers:   5, -12, 3000
//     double  - decimal numbers: 3.14, 0.5, 3000.0
//     boolean - only true or false
//     String  - text, in double quotes (note the capital S!)
//
//   - Use int for things you COUNT (balls, laps, buttons pressed).
//     Use double for things you MEASURE (speed, distance, angle).
//   - true and false do NOT go in quotes. They are special values, not text.
//   - Capitals matter: "string" with a lowercase s is an error.
//
//   Java checks types before it runs anything. If you put the wrong kind of
//   value in a box, like  int ballsLoaded = 2.5;  you get an error.
//

public class Lesson03_OtherTypes {
    public static void main(String[] args) {
        int ballsLoaded = 3;
        double targetRPM = 3000.5;     // RPM = revolutions (spins) per minute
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
