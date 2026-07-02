package loops;

import java.util.Scanner;

public class for_loop_odd_or_even_num {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the range:");
        Integer n = sc.nextInt();
        System.out.print("Even Numbers:");
        for (int i = 1; i <= n; i++){
            if (i % 2 == 0) {
                System.out.print(i + " " );
            }
        }
        System.out.println();
        System.out.print("Odd Numbers:");
        for (int i = 1; i <= n; i++){
            if (i % 2 != 0) {
                System.out.print(i + " " );
            }
        }
    }
}
