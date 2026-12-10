package repeatlist;
import java.util.Scanner;
public class EX3sum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Insert a Random Integer NUmber: ");
        int randomN = sc.nextInt();

        for (int i = 1; i <= randomN; i++){
            randomN += i;
        }
        System.out.println("Soma final: " + randomN);
        sc.close();
    }
}
