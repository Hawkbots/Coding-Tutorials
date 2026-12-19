# HawkBots Java Tutorial

24 short, hands-on lessons that teach the Java you need before writing robot code.
Each lesson is one small program. You run it, read it, change it with a **mini task** at the
bottom of the file, and run it again.

No installs needed: everything runs in your browser with **GitHub Codespaces**.

## Getting started

**New here? Watch the walk-through video first:** [Setting up and getting started in Codespaces](https://youtu.be/ut9P-Ckt_AU)

Click this button to launch your own codespace (you need to be signed in to GitHub):

[![Open in GitHub Codespaces](https://github.com/codespaces/badge.svg)](https://codespaces.new/Hawkbots/Coding-Tutorials?quickstart=1)

1. Click **Create new codespace** (or **Resume** if you already have one).
2. Wait a minute or two while it sets up. When it's ready, this README and Lesson 01 open automatically.
3. Wait until the Java status in the bottom bar says it's ready (the first load takes a little while).

Button not working? On this repository's GitHub page, click the green **Code** button, open the
**Codespaces** tab, and click **Create codespace on main**.

Next time, go back to **Code → Codespaces** and reopen your existing codespace. Your changes are still there.

## Doing a lesson

Do the lessons in order, one at a time:

1. **Open the lesson.** Open the `lessons` folder in the file explorer on the left and click the lesson, or type this in the terminal:
   ```
   lesson 1
   ```
2. **Read the comments at the top.** They explain the idea the lesson teaches.
3. **Run it.** Click the small **Run** link just above `public static void main`, or type:
   ```
   lesson run 1
   ```
   The output appears in the terminal at the bottom of the screen.
4. **Do the mini task** at the bottom of the file: predict what will happen, make the change, then run it again and check.

### Terminal commands

| Command | What it does |
|---|---|
| `lesson` | List all the lessons |
| `lesson 5` | Open lesson 5 in the editor |
| `lesson run 5` | Run lesson 5 |
| `lesson reset 5` | Throw away your changes to lesson 5 and get the original back |

No terminal open? Use the menu **Terminal → New Terminal**, or press ``Ctrl+` ``.

## Lessons

| # | Topic | File |
|---|---|---|
| 01 | Printing & comments | `Lesson01_PrintingAndComments.java` |
| 02 | Your first variable | `Lesson02_FirstVariable.java` |
| 03 | Other types | `Lesson03_OtherTypes.java` |
| 04 | Changing a variable (re-assignment) | `Lesson04_Reassignment.java` |
| 05 | Arithmetic | `Lesson05_Arithmetic.java` |
| 06 | Integer division & remainder | `Lesson06_IntegerDivisionAndRemainder.java` |
| 07 | Joining text together (concatenation) | `Lesson07_Concatenation.java` |
| 08 | Shortcuts | `Lesson08_Shortcuts.java` |
| 09 | Comparisons produce booleans | `Lesson09_Comparisons.java` |
| 10 | Combining booleans | `Lesson10_CombiningBooleans.java` |
| 11 | `if` | `Lesson11_If.java` |
| 12 | `if` / `else` | `Lesson12_IfElse.java` |
| 13 | `if` / `else if` / `else` | `Lesson13_ElseIf.java` |
| 14 | `while` loop | `Lesson14_WhileLoop.java` |
| 15 | `for` loop | `Lesson15_ForLoop.java` |
| 16 | A method with no inputs | `Lesson16_MethodNoInputs.java` |
| 17 | A method with inputs (parameters) | `Lesson17_MethodWithParameters.java` |
| 18 | A method that gives back an answer (`return`) | `Lesson18_MethodWithReturn.java` |
| 19 | ArrayList: create, add, size, get | `Lesson19_ArrayListBasics.java` |
| 20 | ArrayList: set, remove, contains | `Lesson20_ArrayListChanges.java` |
| 21 | Looping over an ArrayList | `Lesson21_ArrayListLoops.java` |
| 22 | HashMap: put, get, size | `Lesson22_HashMapBasics.java` |
| 23 | HashMap: update, containsKey, remove | `Lesson23_HashMapChanges.java` |
| 24 | Looping over a HashMap | `Lesson24_HashMapLoops.java` |

## Troubleshooting

- **There's no "Run" link above `main`.** Java is still loading. Wait for the bottom status bar to finish, or use `lesson run N` in the terminal instead.
- **Red squiggly lines or an error when I run.** Read the error message. It usually names the line number. Look for a missing `;`, `"` or `}`.
- **I broke a lesson and want to start over.** Run `lesson reset N`.
- **`lesson: command not found`.** Run `./bin/lesson` from the main folder instead, or rebuild the codespace.

## For mentors

- The dev container (`.devcontainer/devcontainer.json`) uses the Microsoft Java 21 image with the VS Code Java Extension Pack.
- Every lesson is a stand-alone file with its own `main`. The class name matches the file name (`LessonNN_Name`), so all lessons can sit in one folder.
- `lesson run` uses Java's single-file launcher (`java File.java`). A mistake in one lesson never stops another from running.
- To add a lesson, create `lessons/LessonNN_Name.java` with `public class LessonNN_Name` and a first line of `// HAWKBOTS JAVA | LESSON NN: Title`. The `lesson` command picks it up automatically.
