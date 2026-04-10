import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int userChoice = 0;
        System.out.println("\nSimple Calculator");
        System.out.println("\nChoose a function.");
        System.out.println("1 - Addition");
        System.out.println("2 - Subtraction");
        System.out.println("3 - Multiplication");
        System.out.println("4 - Division");
        
        while ( userChoice > 4 || userChoice < 1) {
            System.out.println("Enter a number ( 1 - 4 ):");
            userChoice = scan.nextInt();
        }
        
        System.out.println("\nEnter 1st number: ");
        double firstNumber = scan.nextDouble();
        
        System.out.println("\nEnter 2nd number: ");
        double secondNumber = scan.nextDouble();
        
        switch (userChoice) {
            case 1:
                System.out.println("\nAddition:");
                System.out.println(firstNumber + " + " + secondNumber + " = " + addition(firstNumber, secondNumber));
                break;
            case 2:
                System.out.println("\nSubtraction:");
                System.out.println(firstNumber + " - " + secondNumber + " = " + subtraction(firstNumber, secondNumber));
                break;
            case 3:
                System.out.println("\nMultiplication:");
                System.out.println(firstNumber + " * " + secondNumber + " = " + multiplication(firstNumber, secondNumber));
                break;
            case 4:
                System.out.println("\nDivision:");
                System.out.println(firstNumber + " / " + secondNumber + " = " + division(firstNumber, secondNumber));
                break;
        
            default:
                System.out.println("error");
                break;
        }
        scan.close();
    }

    public static double addition(double firstNumber, double secondNumber) {
        return firstNumber + secondNumber;
    }

    public static double subtraction(double firstNumber, double secondNumber) {
        return firstNumber - secondNumber;
    }

    public static double multiplication(double firstNumber, double secondNumber) {
        return firstNumber * secondNumber;
    }

    public static double division(double firstNumber, double secondNumber) {
        if (secondNumber == 0) {
            System.out.println("Cannot divide by zero");
            return 0;
        }
        return firstNumber / secondNumber;
    }
}
