package repeatlist;
import java.util.Scanner;

public class EX7factorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Insert a Integral Number: ");
        int FacNum = sc.nextInt();

        int newFac = 1;
        for(int i = 1; i <= FacNum; i++){
            newFac *= i; 
        }
        System.out.println(FacNum + "!" + " = " + newFac);
        
        sc.close();
    }
}
