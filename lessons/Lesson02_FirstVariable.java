// HAWKBOTS JAVA | LESSON 02: Your First Variable
//   A variable is a named box that holds a value. Once a value is in the box,
//   you can use the name anywhere you need that value.
//
//       int  teamNumber  =  5000;
//       ^^^  ^^^^^^^^^^  ^  ^^^^
//       type    name     |  value
//                        "put this value into the box"
//
//   - "int" means the box holds a whole number (an integer).
//   - The = sign does NOT mean "equals" like in math class. It means
//     "store the value on the right in the box on the left."
//   - To print a variable, use its name WITHOUT quotes.
//     With quotes, Java sees plain text and prints the letters themselves.
//
//   NAMING RULES: no spaces, and a name can't start with a number.
//   Java programmers start names lowercase and capitalize each new word,
//   like teamNumber. This style is called "camelCase."
//   Capital letters matter: teamNumber and TeamNumber are two different names.
//
//   TIP: A comment at the end of a line, like  // 5000, tells you what that
//   line should print. Run the program and compare.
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
