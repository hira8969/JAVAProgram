import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.text.DecimalFormat;

public class AdvancedCurrencyConverter {
    private Map<String, Double> exchangeRates;
    
    public AdvancedCurrencyConverter() {
        exchangeRates = new HashMap<>();
        // Initialize with some default rates
        initializeDefaultRates();
    }
    
    private void initializeDefaultRates() {
        exchangeRates.put("USD", 1.0);
        exchangeRates.put("EUR", 0.85);
        exchangeRates.put("GBP", 0.75);
        exchangeRates.put("JPY", 110.50);
        exchangeRates.put("INR", 74.50);
        exchangeRates.put("CAD", 1.25);
        exchangeRates.put("AUD", 1.35);
        exchangeRates.put("CHF", 0.92);
    }
    
    public void addExchangeRate(String currency, double rate) {
        exchangeRates.put(currency.toUpperCase(), rate);
    }
    
    public double convert(double amount, String fromCurrency, String toCurrency) {
        fromCurrency = fromCurrency.toUpperCase();
        toCurrency = toCurrency.toUpperCase();
        
        if (!exchangeRates.containsKey(fromCurrency)) {
            throw new IllegalArgumentException("Unknown source currency: " + fromCurrency);
        }
        if (!exchangeRates.containsKey(toCurrency)) {
            throw new IllegalArgumentException("Unknown target currency: " + toCurrency);
        }
        
        if (fromCurrency.equals(toCurrency)) {
            return amount;
        }
        
        // Convert via USD
        double amountInUSD = amount / exchangeRates.get(fromCurrency);
        return amountInUSD * exchangeRates.get(toCurrency);
    }
    
    public void displaySupportedCurrencies() {
        System.out.println("Supported currencies:");
        for (String currency : exchangeRates.keySet()) {
            System.out.println("- " + currency);
        }
    }
    
    public static void main(String[] args) {
        AdvancedCurrencyConverter converter = new AdvancedCurrencyConverter();
        Scanner scanner = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("#,##0.00");
        
        System.out.println("=== Advanced Currency Converter ===");
        converter.displaySupportedCurrencies();
        
        while (true) {
            System.out.println("\n1. Convert currency");
            System.out.println("2. Add new currency rate");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");
            
            int choice = scanner.nextInt();
            
            switch (choice) {
                case 1:
                    convertCurrency(converter, scanner, df);
                    break;
                case 2:
                    addNewCurrency(converter, scanner);
                    break;
                case 3:
                    System.out.println("Goodbye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid option!");
            }
        }
    }
    
    private static void convertCurrency(AdvancedCurrencyConverter converter, 
                                      Scanner scanner, DecimalFormat df) {
        System.out.print("Enter amount: ");
        double amount = scanner.nextDouble();
        
        System.out.print("Enter source currency: ");
        String fromCurrency = scanner.next();
        
        System.out.print("Enter target currency: ");
        String toCurrency = scanner.next();
        
        try {
            double result = converter.convert(amount, fromCurrency, toCurrency);
            System.out.println(df.format(amount) + " " + fromCurrency.toUpperCase() + 
                             " = " + df.format(result) + " " + toCurrency.toUpperCase());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    private static void addNewCurrency(AdvancedCurrencyConverter converter, Scanner scanner) {
        System.out.print("Enter currency code (e.g., USD): ");
        String currency = scanner.next();
        
        System.out.print("Enter exchange rate relative to USD: ");
        double rate = scanner.nextDouble();
        
        converter.addExchangeRate(currency, rate);
        System.out.println("Currency " + currency + " added with rate: " + rate);
    }
}
