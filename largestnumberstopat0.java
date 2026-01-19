//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("please input number1: ");
        int num1 = scanner.nextInt();
        System.out.println("please input number2: ");
        int num2 = scanner.nextInt();
        int i = 0;
        while (num1 == 0 || num2 == 0) {
            System.out.println("Finished");
            return;
        }
        if (num1 > num2) {
            System.out.println("num1 is bigger than num2.");
        } else {
            System.out.println("num2 is bigger than num1.");
            }
        }
    }