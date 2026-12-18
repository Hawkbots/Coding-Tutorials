// HAWKBOTS JAVA | LESSON 07: Joining Text Together (Concatenation)
//   When + has a String on either side, it GLUES text together instead of adding.
//   Numbers and booleans get turned into text automatically.
//
//   Java does NOT add spaces for you. Put them inside the quotes yourself:
//       "Balls: " + 3   gives  Balls: 3
//       "Balls:" + 3    gives  Balls:3
//
//   Java works through the + signs from left to right. Once it has made
//   some text, every + after that glues instead of adding:
//       "Sum: " + 2 + 3
//       "Sum: 2" + 3       (text + number = text)
//       "Sum: 23"
//   Parentheses fix this, because Java does what's inside them first.
//

public class Lesson07_Concatenation {
    public static void main(String[] args) {
        String robotName = "Hawkbot";
        int ballsLoaded = 3;

        String greeting = "Hello, " + robotName;
        System.out.println(greeting);                       // Hello, Hawkbot

        System.out.println("Balls loaded: " + ballsLoaded); // Balls loaded: 3

        System.out.println("No" + "space");                 // Nospace  (oops!)

        // GOTCHA: once Java sees a String, the rest of the +'s become gluing.
        System.out.println("Sum: " + 2 + 3);                // Sum: 23
        System.out.println("Sum: " + (2 + 3));              // Sum: 5   (parentheses do math first)
    }
}

// MINI TASK | Run the original first, then predict, edit, and run again.
// Change: Change "No" + "space" so it prints two words with a space between them.
// Check: Look for No space on its own line. If the words still touch, check inside the quotes.
