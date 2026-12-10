package repeatlist;

import java.util.Scanner;

public class EX8primalnumber {
    public static void main(String[] args) {
        // regras: >1 // =2 ou /1 & N/N
        Scanner sc = new Scanner(System.in);

        System.out.print("Insert a Random Integer Number: ");
        int Number = sc.nextInt();

        if (Number > 1) {
            for (int i = 2; i <= Number; i++) {
                if (Number % i == 0 && i != Number) {
                    System.out.println("The number is not prime.");
                    break;
                } else if (i == Number - 1 || Number == 2) {
                        System.out.println("The number is prime.");
                        break;
                }
                
            }
        } else {
            System.out.println("The number is not prime.");
        }
        sc.close();
    }
}
