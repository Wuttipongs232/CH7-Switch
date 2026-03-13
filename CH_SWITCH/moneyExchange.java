import java.util.Scanner;

public class moneyExchange {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double resuleThaiBaht;
        IO.println("input money");
        int money = input.nextInt();

        IO.print("Input to exchange Japan(type j) or vietnam (type v) to thai (bath) ");
        String country = input.next();

        // System.out.println(money);
        // System.out.println(country);

        final double vndToThbRate = 0.0012;
        double jpyToThbRate = 0.20;

        if (country.equalsIgnoreCase("J")) {
            resuleThaiBaht = money * jpyToThbRate;
            IO.print(money + "JPY = " + resuleThaiBaht + "Baht");
        } else if (country.equalsIgnoreCase("V")) {
            resuleThaiBaht = money * vndToThbRate;
            IO.print(money + "VND = " + resuleThaiBaht + "Baht");
        } else {

            IO.print("Enter incorect  country");

        }
    }
}