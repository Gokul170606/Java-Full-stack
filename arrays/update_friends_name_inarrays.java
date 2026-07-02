package arrays;
import java.util.Scanner;
import java.util.Arrays;
public class update_friends_name_inarrays {
    public static void main(String[] args) {
        String[] friends = {"Esakki","Kavin","Amuthan"};
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your New Friend");
        String new_friend = sc.nextLine();

        String[] new_friends = Arrays.copyOf(friends, friends.length + 1);
        new_friends[new_friends.length - 1] = new_friend;
        System.out.println(new_friends[3]);
        System.out.println(new_friends);

    }
}
