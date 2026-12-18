// HAWKBOTS JAVA | LESSON 02: Your First Variable
//   A variable is a named box that holds a value.
//
//       int  teamNumber  =  5000;
//       ^^^  ^^^^^^^^^^  ^  ^^^^
//       type    name     |  value
//                        "put this value into the box"
//
//   - "int" means the box holds a whole number (an integer).
//   - To print a variable, use its name WITHOUT quotes.
//

public class Lesson02_FirstVariable {
    public static void main(String[] args) {
        int teamNumber = 5000;

        System.out.println(teamNumber);    // prints the VALUE in the box: 5000
        System.out.println("teamNumber");  // with quotes, it's just text: teamNumber
    }
}

// MINI TASK | Run the original first, then predict, edit, and run again.
// Change: Change the value of teamNumber from 5000 to 4619.
// Check: The first line changes to 4619. Why does the second line still say teamNumber?
