package repeatlist;
import java.util.Scanner;

public class EX5add {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = 0;
        int add = 0;
        int count = 0;
        do {
            System.out.print("Insert a number to sum (Press 0 to Stop): ");
            number = sc.nextInt();
            add += number;
            count++;
        } while (number != 0);
        System.out.println("Sum: " + add + " | Count: " + (count - 1));
        sc.close();
    }
}
