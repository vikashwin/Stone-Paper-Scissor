import java.util.Scanner;
import java.util.Random;

public class Stone_Paper_Scissors {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random ram = new Random();

        System.out.println("Enter 0 for Stone:");
        System.out.println("Enter 1 for Paper:");
        System.out.println("Enter 2 for Scissor:");

        System.out.println("Enter the number:");
        int user = sc.nextInt();

        int random = ram.nextInt(3);// it can produce num 0,1,2
        if (user == 0 && random == 0) {
            System.out.println("You = Stone:" + user + "\nComputer = Stone:" + random + "\nTie:");
        } else if (user == 0 && random == 1) {
            System.out.println(" You = Stone:" + user + "\nComputer = Paper:" + random + "\nYou Lose:");
        } else if (user == 0 && random == 2) {
            System.out.println("You = Stone:" + user + "\nComputer = Scissor:" + random + "\nYou Win:");
        } else if (user == 1 && random == 0) {
            System.out.println("You = Paper:" + user + "\nComputer = Stone:" + random + "\nYou Win:");
        } else if (user == 1 && random == 1) {
            System.out.println("You = Paper:" + user + "\nComputer = Paper:" + random + "\nTie:");
        } else if (user == 1 && random == 2) {
            System.out.println("You = Paper:" + user + "\nComputer = Scissor:" + random + "\nYou Lose:");
        } else if (user == 2 && random == 0) {
            System.out.println("You = Scissor:" + user + "\nComputer = Stone:" + random + "\nYou Lose:");
        } else if (user == 2 && random == 1) {
            System.out.println("You = Scissor:" + user + "\nComputer = Paper:" + random + "\nYou Win:");
        } else if (user == 2 && random == 2) {
            System.out.println("You = Scissor:" + user + "\nComputer = Scissor:" + random + "\nTie:");
        } else {
            System.out.println("Enter the number 0,1,2 Only");
        }

    }
}
