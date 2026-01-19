//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("please input the password: ");
        int password = scanner.nextInt();
        while (password == 676767) {
            System.out.println("Admin");
            password = scanner.nextInt();
        }
        System.out.println("Wonr password try again");
    }
}