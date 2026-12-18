// HAWKBOTS JAVA | LESSON 10: Combining Booleans
//   &&  AND - true only if BOTH sides are true
//   ||  OR  - true if AT LEAST ONE side is true
//   !   NOT - flips true to false, and false to true
//
//   Typing them: & is Shift+7. | is Shift+\ (the key above Enter).
//   AND and OR always use TWO symbols: && and ||.
//
//   Every possible answer:
//       a       b       a && b    a || b
//       true    true    true      true
//       true    false   false     true
//       false   true    false     true
//       false   false   false     false
//
//   You can combine comparisons too:   ballsLoaded > 0 && ballsLoaded < 5
//   But each side must be a full comparison. Writing  ballsLoaded > 0 && < 5
//   is an error.
//

public class Lesson10_CombiningBooleans {
    public static void main(String[] args) {
        boolean hasBalls = true;
        boolean atTargetRPM = false;

        boolean canShoot = hasBalls && atTargetRPM;
        System.out.println("Can shoot: " + canShoot);          // false (RPM not ready)

        boolean doingSomething = hasBalls || atTargetRPM;
        System.out.println("Doing something: " + doingSomething); // true (one is enough)

        boolean needsToSpinUp = !atTargetRPM;
        System.out.println("Needs to spin up: " + needsToSpinUp); // true
    }
}

// MINI TASK | Run the original first, then predict, edit, and run again.
// Change: In the line that defines doingSomething, replace || with &&. Leave the two inputs alone.
// Check: Doing something should change from true to false. Which input prevented both from being true?
