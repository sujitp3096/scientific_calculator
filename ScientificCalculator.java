import java.util.*;
import java.lang.Math;

public class ScientificCalculator {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== Scientific Calculator =====");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Square");
            System.out.println("6. Square Root");
            System.out.println("7. Power");
            System.out.println("8. Sin(x)");
            System.out.println("9. Cos(x)");
            System.out.println("10. Tan(x)");
            System.out.println("11. Log base 10");
            System.out.println("12. Natural Log (ln)");
            System.out.println("13. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter two numbers: ");
                    double a1 = sc.nextDouble();
                    double b1 = sc.nextDouble();
                    System.out.println("Result = " + (a1 + b1));
                    break;

                case 2:
                    System.out.print("Enter two numbers: ");
                    double a2 = sc.nextDouble();
                    double b2 = sc.nextDouble();
                    System.out.println("Result = " + (a2 - b2));
                    break;

                case 3:
                    System.out.print("Enter two numbers: ");
                    double a3 = sc.nextDouble();
                    double b3 = sc.nextDouble();
                    System.out.println("Result = " + (a3 * b3));
                    break;

                case 4:
                    System.out.print("Enter two numbers: ");
                    double a4 = sc.nextDouble();
                    double b4 = sc.nextDouble();
                    if (b4 == 0)
                        System.out.println("Error! Division by zero.");
                    else
                        System.out.println("Result = " + (a4 / b4));
                    break;

                case 5:
                    System.out.print("Enter number: ");
                    double num5 = sc.nextDouble();
                    System.out.println("Square = " + (num5 * num5));
                    break;

                case 6:
                    System.out.print("Enter number: ");
                    double num6 = sc.nextDouble();
                    System.out.println("Square Root = " + Math.sqrt(num6));
                    break;

                case 7:
                    System.out.print("Enter base and exponent: ");
                    double base = sc.nextDouble();
                    double exp = sc.nextDouble();
                    System.out.println("Result = " + Math.pow(base, exp));
                    break;

                case 8:
                    System.out.print("Enter angle in degrees: ");
                    double angle1 = Math.toRadians(sc.nextDouble());
                    System.out.println("sin(x) = " + Math.sin(angle1));
                    break;

                case 9:
                    System.out.print("Enter angle in degrees: ");
                    double angle2 = Math.toRadians(sc.nextDouble());
                    System.out.println("cos(x) = " + Math.cos(angle2));
                    break;

                case 10:
                    System.out.print("Enter angle in degrees: ");
                    double angle3 = Math.toRadians(sc.nextDouble());
                    System.out.println("tan(x) = " + Math.tan(angle3));
                    break;

                case 11:
                    System.out.print("Enter number: ");
                    double num11 = sc.nextDouble();
                    System.out.println("log10(x) = " + Math.log10(num11));
                    break;

                case 12:
                    System.out.print("Enter number: ");
                    double num12 = sc.nextDouble();
                    System.out.println("ln(x) = " + Math.log(num12));
                    break;

                case 13:
                    System.out.println("Thank you for using Scientific Calculator!");
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
