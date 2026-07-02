package if_else_statements;
import java.util.Scanner;

public class if_else_username_pass {
    public static void main(String[] args) {
        String username = "Gokul@gmail.com";
        String password = "Gokul@170606";

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the username:");
        String uname = sc.nextLine();
        System.out.println("Enter your Password:");
        String pass = sc.nextLine();
        if (!username.equals(uname)){
            System.out.println("Username is Wrong");
        }
        else if (!password.equals(pass)) {
            System.out.println("Password is Wrong");
        }
        else {
            System.out.println("Welcome to Home Page");
        }
    }
}


