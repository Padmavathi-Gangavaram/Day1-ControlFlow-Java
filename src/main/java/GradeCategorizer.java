import java.util.*;
public class GradeCategorizer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter percentage: ");
        double per = sc.nextDouble();

        if (per < 0 || per > 100) {
            System.out.println("Invalid input!");
        } else if (per >= 90) {
            System.out.println("Grade A");
        } else if (per >= 80) {
            System.out.println("Grade B");
        } else if (per >= 70) {
            System.out.println("Grade C");
        } else if (per >= 60) {
            System.out.println("Grade D");
        } else {
            System.out.println("Grade F");
        }
    }
}
