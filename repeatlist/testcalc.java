package repeatlist;
import java.util.Scanner;

public class testcalc{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Primeiro Número: ");
        double num1 = sc.nextDouble();

        System.out.print ("Segundo Número: ");
        double num2 = sc.nextDouble();

        double resultado = num1+num2;
        System.out.println("O resultado foi de: "+ resultado);
        sc.close();
    }
}