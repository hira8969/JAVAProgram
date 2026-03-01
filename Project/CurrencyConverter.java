import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class CurrencyConverter {
    // Map storing currency codes and their exchange rates relative to USD
    private static final Map<String, Double> EXCHANGE_RATES = new HashMap<>();
    
    static {
        // Initialize exchange rates (1 USD = X currency)
        EXCHANGE_RATES.put("USD", 1.0);
        EXCHANGE_RATES.put("EUR", 0.92);
        EXCHANGE_RATES.put("GBP", 0.79);
        EXCHANGE_RATES.put("JPY", 151.65);
        EXCHANGE_RATES.put("AUD", 1.52);
        EXCHANGE_RATES.put("CAD", 1.36);
        EXCHANGE_RATES.put("CHF", 0.90);
        EXCHANGE_RATES.put("CNY", 7.24);
        EXCHANGE_RATES.put("SEK", 10.89);
        EXCHANGE_RATES.put("NZD", 1.65);
        EXCHANGE_RATES.put("MXN", 17.14);
        EXCHANGE_RATES.put("SGD", 1.35);
        EXCHANGE_RATES.put("HKD", 7.82);
        EXCHANGE_RATES.put("NOK", 10.65);
        EXCHANGE_RATES.put("KRW", 1333.50);
        EXCHANGE_RATES.put("TRY", 32.03);
        EXCHANGE_RATES.put("RUB", 92.43);
        EXCHANGE_RATES.put("INR", 83.12);
        EXCHANGE_RATES.put("BRL", 5.12);
        EXCHANGE_RATES.put("ZAR", 18.82);
        EXCHANGE_RATES.put("DKK", 6.87);
        EXCHANGE_RATES.put("PLN", 3.99);
        EXCHANGE_RATES.put("THB", 36.52);
        EXCHANGE_RATES.put("IDR", 15875.0);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== CURRENCY CONVERTER ===");
        System.out.println("Supported currencies:");
        EXCHANGE_RATES.keySet().forEach(currency -> 
            System.out.print(currency + " "));
        System.out.println("\n");

        while (true) {
            try {
                // Get user input
                System.out.print("Enter amount: ");
                double amount = getValidAmount(scanner);
                
                System.out.print("From currency (3-letter code): ");
                String fromCurrency = getValidCurrency(scanner);
                
                System.out.print("To currency (3-letter code): ");
                String toCurrency = getValidCurrency(scanner);
                
                // Perform conversion
                double result = convertCurrency(amount, fromCurrency, toCurrency);
                
                // Display result
                System.out.printf("\n%.2f %s = %.2f %s\n\n", 
                    amount, fromCurrency, result, toCurrency);
                
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage() + "\n");
            }
            
            // Ask if user wants to continue
            System.out.print("Convert another? (yes/no): ");
            if (!scanner.next().equalsIgnoreCase("yes")) {
                break;
            }
            System.out.println();
        }
        
        scanner.close();
        System.out.println("Converter closed. Goodbye!");
    }

    private static double convertCurrency(double amount, String from, String to) {
        if (from.equals(to)) {
            return amount;
        }
        
        // Convert to USD first, then to target currency
        double usdAmount = amount / EXCHANGE_RATES.get(from);
        return usdAmount * EXCHANGE_RATES.get(to);
    }

    private static double getValidAmount(Scanner scanner) {
        while (true) {
            try {
                double amount = scanner.nextDouble();
                if (amount < 0) {
                    System.out.print("Amount must be positive. Try again: ");
                    continue;
                }
                return amount;
            } catch (Exception e) {
                System.out.print("Invalid number. Try again: ");
                scanner.next(); // Clear invalid input
            }
        }
    }

    private static String getValidCurrency(Scanner scanner) {
        while (true) {
            String currency = scanner.next().toUpperCase();
            if (EXCHANGE_RATES.containsKey(currency)) {
                return currency;
            }
            System.out.print("Invalid currency. Try again: ");
        }
    }
}