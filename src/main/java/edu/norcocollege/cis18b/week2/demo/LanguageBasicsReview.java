package edu.norcocollege.cis18b.week2.demo;

/**
 * This class is a review of basic Java language features. It’s not
 * meant to be comprehensive, but it should cover the basics and provide
 * a refresher on syntax and concepts.
 *
 * TODO:
 *  - Demonstrate variable declarations and types
 *  - Demonstrate control flow (if, switch, loops)
 *  - Demonstrate methods and parameters
 *  - Demonstrate basic OOP concepts (classes, objects, inheritance)
 */
public class LanguageBasicsReview {

    public void demonstrate() {


    // Standard Instance Method
    public int totalSum(int x, int y) {
        return x + y;
    }


    // Overloaded Method
    public int totalSum(int x, int y, int z) {
        return x + y + z;
    }

    // Static Method
    public static void printMessage() {
        System.out.println("This is a static message.");
    }


 


    // Try/ Catch block


    // Custom Exception class


    // Use of Var




    public void demonstrate() {
        int x = 2;
        int y = 3;
        int z = 6;

        // List using List.of()
        List<String> names = List.of("Daniel, Gabbi, Reb, Andy");
        for (String name : names) {
            System.out.println(name);
        }

        System.out.println(totalSum(x, y));
        System.out.println(totalSum(x,y,z));

        // Control Flow - Modern Switch Expression
        String fruitColor = "Yellow";
        String fruit = switch (fruitColor) {
            case "Green" -> "Grapes!";
            case "Red" -> "Apples!";
            case "Yellow" -> "Banana!";
            default -> "I don't like fruits.";
        };

        System.out.println("What fruit do you like? " + fruit);
        


        // TODO: Implement demonstration of basic Java features
        // NOTE: Remove the exception below when you've implemented your code
        throw new UnsupportedOperationException("Not implemented yet");
    }
}