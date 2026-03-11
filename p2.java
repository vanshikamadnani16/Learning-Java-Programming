import java.util.Scanner;
public class p2 
{
public static void main(String args[])
{
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter two numbers:");
    int a = sc.nextInt();
    int b = sc.nextInt();
    int choice;

        do {
            System.out.println("\nChoose operation:");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Modulus");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch(choice) {
                case 1:
                    System.out.println("Result = " + (a + b));
                    break;

                case 2:
                    System.out.println("Result = " + (a - b));
                    break;

                case 3:
                    System.out.println("Result = " + (a * b));
                    break;

                case 4:
                    if(b != 0)
                        System.out.println("Result = " + (a / b));
                    else
                        System.out.println("Cannot divide by zero");
                    break;

                case 5:
                    System.out.println("Result = " + (a % b));
                    break;

                case 6:
                    System.out.println("Program ended");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while(choice != 6);
    }
}
