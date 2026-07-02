package arrays;
import java.util.Scanner;
public class two_dimensional_array {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the size of the array: ");
        int size = scanner.nextInt();
        int[][] array = new int[size][size];
        System.out.println("Enter the elements");
        for (int i  = 0; i < size; i++){
            for (int j = 0; j < size; j++){
                array[i][j] = scanner.nextInt();
            }
        }
        System.out.println("The elements of the array:");
        for (int[] row: array){
            for (int value: row){
                System.out.print(value + " ");
            }
            System.out.println();
        }
    }
}
