//WAP in java to uses of try catch finally to handle exceptions when converting a string to an integer.
public class exp17 {
    public static void main(String[] args) {
        String str = "123a"; // This string contains a non-numeric character
        int number = 0;

        try {
            // Attempt to convert the string to an integer
            number = Integer.parseInt(str);
            System.out.println("The converted number is: " + number);
        } catch (NumberFormatException e) {
            // Handle the exception if the string is not a valid integer
            System.out.println("Error: The string \"" + str + "\" is not a valid integer.");
        } finally {
            // This block will always execute
            System.out.println("Execution of try-catch block is complete.");
        }
    }
}