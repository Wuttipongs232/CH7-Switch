import java.util.Scanner;

public class CurrencyExchangeSwitch2 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double resultThaiBaht;
        IO.print("Input you Money :");
        int money = input.nextInt();

        IO.print("Input Country to Exchagne Japan(Type j) or Vietnam(Type v) to Thai (Baht) :");
        String country = input.next();
        // IO.println(money);
        // IO.println(country);

        final double RATE_VIETNAM = 0.0012;
        final double RAT_JAPAN = 0.20;

        switch (country) {
            case "j", "J" -> {
                resultThaiBaht = money * RAT_JAPAN;
                IO.println(money + "JPY = " + resultThaiBaht + "Baht");
            }
            case "v", "V" -> {
                resultThaiBaht = money * RATE_VIETNAM;
                IO.println(money + "VND = " + resultThaiBaht + "Baht");
            }
            default ->
                IO.print("You enter incorrect country");
        }
    }
}
