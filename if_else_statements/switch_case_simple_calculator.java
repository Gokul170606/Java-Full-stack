package if_else_statements;
import java.util.Scanner;

public class switch_case_simple_calculator {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("1.Add,2.sub,3.mult,4.div,5.mod");


    System.out.println("Enter Your Choices(1-5):");
    Integer choice = sc.nextInt();

    System.out.println("Enter the First Number");
    Integer num1 = sc.nextInt();

    System.out.println("Enter the Second Number");
    Integer num2 = sc.nextInt();

    switch (choice) {

        case 1:
            Integer addition = num1 + num2;
            System.out.println("Addition = " + addition);
            break;
        
        case 2:
            Integer subraction = num1 - num2;
            System.out.println("Subraction = " + subraction);
            break;

        case 3:
            Integer multiplication = num1 * num2;
            System.out.println("Multiplication = " + multiplication);
            break;
        
        case 4:
            if (num2 != 0) {
                Integer division = num1 / num2;
                System.out.println("Division = " + division);
            } else {
                System.out.println("Cannot Divide by Zero");
            }
            break;
        
        case 5:
           if (num2 != 0) {
                Integer modulus = num1 % num2;
                System.out.println("modulus = " + modulus);
            } else {
                System.out.println("Cannot do modulus by Zero");
            }
            break;
        
        default:
            System.out.println("Invalid Choice");
    }
    sc.close();
}
}
