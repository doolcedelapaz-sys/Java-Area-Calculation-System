
import java.util.Scanner;
import java.util.InputMismatchException;

public class Main{
    public static void main (String [] args ){
        //1. Create Scanner object
        Scanner scanner = new Scanner(System.in);
        //2. Define choice variable
        int choice = 0;
        //3. Create do-while loop
        do{
            System.out.println("AREA CALCULATED SYSTEM");
            System.out.println("1. Circle");
            System.out.println("2. Rectangle");
            System.out.println("3. Exit");

            try{
                System.out.print("Enter your choice: ");
                choice = scanner.nextInt();

                //4.Declare Shape reference
                Shape shape;

                //5.Implement switch statement
                switch (choice){
                    case 1:
                        System.out.println("Enter radius: ");
                        double radius = scanner.nextDouble();

                        shape = new Circle(radius);

                        System.out.println( "Area:" +shape.calculateArea() );
                        break;
                    case 2:
                        System.out.println("Enter width:");
                        double width = scanner.nextDouble();
                        System.out.println("Enter height: ");
                        double height = scanner.nextDouble();

                        shape = new Rectangle(width, height);
                        System.out.println(
                                "Area" + shape.calculateArea()
                        );
                        break;

                    case 3:
                        System.out.println("Goodbye");
                        break;

                    default:
                        System.out.println("Invalid option");

                }
            } catch (InputMismatchException e){
                System.out.println("Enter a valid number");
                scanner.nextLine();
            } catch (IllegalArgumentException e ){
                System.out.println(e.getMessage());

            }


        } while (choice !=3);
        // 6. Close Scanner
        scanner.close();
    }
}