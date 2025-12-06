import java.util.Scanner;
import java.util.InputMismatchException;

public class lt112 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int arr[] = new int[10];

        System.out.println("Enter 10 integer values:");

        for (int i = 0; i < arr.length; i++) {
            while (true) {
                try {
                    System.out.print("Element #" + (i + 1) + ": ");
                    arr[i] = input.nextInt();
                    break; 

                } catch (InputMismatchException e) {
                    System.out.println("Invalid input! Enter integers only.");
                    input.nextLine();
                }
            }
        }

        char choice;
        do {
            int index = -1;

            while (true) {

                try {
                    System.out.print("\nEnter an index to access (0 to 9): ");
                    index = input.nextInt();
                    System.out.println("Value at index " + index + " is: " + arr[index]);
                    break;

                } catch (ArrayIndexOutOfBoundsException e) {
                    System.out.println("Invalid index! Enter a number between 0 and 9.");

                } catch (InputMismatchException e) {
                    System.out.println("Invalid input! Enter integers only.");
                    input.nextLine();
                }
            }

            while (true) {
                System.out.print("Do you want to find another value? (y/n): ");
                String userInput = input.next();
                if (userInput.length() > 0) {
                    choice = Character.toLowerCase(userInput.charAt(0));
                    if (choice == 'y' || choice == 'n') {
                        break; 
                    }
                }
                System.out.println("Invalid input! Please enter 'y' or 'n'.");
            }

        } while (choice == 'y');

        input.close();
        System.out.println("Exiting the program...");
    }
}

