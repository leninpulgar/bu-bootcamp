package practice;
import java.util.Scanner;
public class Greeting {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("What is your name? ");
        String name = scanner.nextLine();
        System.out.print("What's your profession? ");
        String profession = scanner.nextLine();
        System.out.println("Hello " + name + "! As a " + profession + ", you are in exactly the right place.");
        scanner.close();
    }
}