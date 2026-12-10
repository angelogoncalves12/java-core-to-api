package repeatlist;
import java.util.Scanner;

public class EX9calculator {
    public static void main (String[]args){
        Scanner sc = new Scanner(System.in);

        int number = 1;
        do {
        System.out.println("================================");
        System.out.println("====  Clangs Calculator!!!  ====");
        System.out.println("================================");
        System.out.println("============= Menu: ============");
        System.out.println ("1 - Sum");
        System.out.println ("2 - Subtraction");
        System.out.println ("3 - Multiplication");
        System.out.println ("4 - Division ");
        System.out.println ("0 - Out of System ");
        System.out.print("Insert the Operation: ");
        number = sc.nextInt();
        
        if (number != 0){
        System.out.print("Insert the First Operation Number: ");
        int first = sc.nextInt();

        System.out.print("Insert the Second Operation Number: ");
        int second = sc.nextInt();

        switch (number) {
            case 1:
                System.out.println(first + "+" + second + " = " + (first + second));
                break;
             case 2:
                System.out.println(first + "-" + second + " = " +(first - second));
                break;
             case 3:
                System.out.println(first + "x" + second + " = " + (first * second));
                break;
             case 4:
                System.out.println(first + "/" + second + " = " + (first / second));
                break;

            default: System.out.println("It´s not a valid operation! (1/2/3/4/0)");
                return;
        }}
    
        } while (number != 0);
        sc.close();
    }
}
