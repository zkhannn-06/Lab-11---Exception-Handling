import java.util.Scanner;
import java.util.InputMismatchException;

public class lt111 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int num1 = 0, num2 = 0;
        int validInput = 0;

        while (validInput == 0) {
            try {
                System.out.print("Enter the first integer: ");
                num1 = input.nextInt();

                System.out.print("Enter the second integer: ");
                num2 = input.nextInt();

                validInput = 1;
            } catch (InputMismatchException e) {
                System.out.println("You have entered an invalid input, type integers only.");
                input.nextLine();
            }
        }

        int sum = num1 + num2;
        System.out.println("The sum of the two integers is: " + sum);

        input.close();
    }
}
