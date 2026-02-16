import java.util.Scanner;
public class PasswordPrompt {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String password = "admin123";
        String input;

        do {
            System.out.print("Enter password: ");
            input = sc.nextLine();
        } while (!input.equals(password));

        System.out.println("Access Granted");
    }

}
