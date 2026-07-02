package arrays;

import java.util.Scanner;

public class creating_arrays {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the size of the array: ");
        int size = scanner.nextInt();
        int[] array = new int[size];
        System.out.println("Enter the elements of the array: ");
        for (int i = 0; i < size; i++) {
            array[i] = scanner.nextInt();
        }
        System.out.println("The Elements of the array are: ");
        for (int num: array) {
            System.out.print(num + " ");
        }
    }    
}
