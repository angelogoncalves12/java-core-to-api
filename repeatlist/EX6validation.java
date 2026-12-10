package repeatlist;
import java.util.Scanner;

public class EX6validation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Insert your grade(0 - 10): ");
        double grade = sc.nextDouble();

        if (grade < 0.0 || grade > 10.0){
            System.out.println("Invalid Grade.");
        } else {
            System.out.println("Accepted Grade: " + grade);
        }
        sc.close();
    }
}
