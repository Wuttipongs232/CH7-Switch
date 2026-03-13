import com.npru.se.Hello;
import java.util.Scanner;

public class input {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number : ");
        int number = sc.nextInt();

        System.out.println("You input number : " + number);

        sc.close();

        Hello greet = new Hello();
        greet.greeting();
        greet.greetingVietnam();
        greet.greetingThailand();
        greet.greetingLao();
        String resultJapan = greet.greetingJapan();
        IO.print(resultJapan);
    }
}