import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class CurrencyConverter {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Map<Integer, String> currencies = new LinkedHashMap<>();
        currencies.put(1, "USD");
        currencies.put(2, "INR");
        currencies.put(3, "EUR");
        currencies.put(4, "GBP");
        currencies.put(5, "JPY");
        currencies.put(6, "AUD");
        currencies.put(7, "CAD");
        currencies.put(8, "CHF");
        currencies.put(9, "CNY");
        currencies.put(10, "SGD");

        Map<String, Double> rates = new LinkedHashMap<>();

        rates.put("USD", 1.0);
        rates.put("INR", 83.50);
        rates.put("EUR", 0.92);
        rates.put("GBP", 0.79);
        rates.put("JPY", 155.20);
        rates.put("AUD", 1.52);
        rates.put("CAD", 1.37);
        rates.put("CHF", 0.91);
        rates.put("CNY", 7.24);
        rates.put("SGD", 1.35);

        System.out.println("======================================");
        System.out.println("         CURRENCY CONVERTER");
        System.out.println("======================================");
        System.out.println("Available Currencies:");

        for (Map.Entry<Integer, String> entry : currencies.entrySet()) {
            System.out.println(entry.getKey() + ". " + entry.getValue());
        }

        System.out.print("Select base currency (number or code): ");
        String fromInput = scanner.nextLine().trim();

        System.out.print("Select target currency (number or code): ");
        String toInput = scanner.nextLine().trim();

        String fromCurrency = getCurrency(fromInput, currencies);
        String toCurrency = getCurrency(toInput, currencies);

        if (fromCurrency == null || toCurrency == null) {
            System.out.println("Invalid currency selection.");
            scanner.close();
            return;
        }

        System.out.print("Enter amount: ");
        double amount = scanner.nextDouble();

        if (amount <= 0) {
            System.out.println("Invalid amount.");
            scanner.close();
            return;
        }

        double amountInUSD = amount / rates.get(fromCurrency);
        double convertedAmount = amountInUSD * rates.get(toCurrency);

        System.out.println("--------------------------------------");
        System.out.printf("%.2f %s = %s%.2f %s%n",
                amount,
                fromCurrency,
                getCurrencySymbol(toCurrency),
                convertedAmount,
                toCurrency);
        System.out.println("--------------------------------------");

        scanner.close();
    }

    public static String getCurrency(String input, Map<Integer, String> currencies) {
        try {
            int choice = Integer.parseInt(input);
            return currencies.get(choice);
        } catch (NumberFormatException e) {
            String code = input.toUpperCase();
            for (String currency : currencies.values()) {
                if (currency.equalsIgnoreCase(code)) {
                    return currency;
                }
            }
        }
        return null;
    }

    public static String getCurrencySymbol(String currency) {
        switch (currency) {
            case "USD":
                return "$";
            case "INR":
                return "₹";
            case "EUR":
                return "€";
            case "GBP":
                return "£";
            case "JPY":
                return "¥";
            case "AUD":
                return "A$";
            case "CAD":
                return "C$";
            case "CHF":
                return "CHF ";
            case "CNY":
                return "¥";
            case "SGD":
                return "S$";
            default:
                return "";
        }
    }
}2