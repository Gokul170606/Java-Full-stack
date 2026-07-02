package if_else_statements;
import java.util.Scanner;
public class if_else_condition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number");
        Integer number = sc.nextInt();
        
        if (number % 2 == 0) {
            System.out.println("Even Number");
        }
        else {
            System.out.println("Odd Number");

        }

    }
}
