package repeatlist;
import java.util.Scanner;

public class EX4media {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Insert the number of grades to read: ");
        int grade = sc.nextInt();
        double newmedia = 0;

        for (int i = 1; i <= grade; i ++){
            System.out.print("Insert the [" + i +"] media: ");
            double media = sc.nextDouble();

            newmedia += media;
        }
        System.out.println("Grade`s Media: "+ newmedia / grade);
        sc.close();
    }
}
