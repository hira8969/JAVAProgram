import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;

public class GUICurrencyConverter extends JFrame {
    private JTextField amountField;
    private JComboBox<String> fromCurrencyCombo;
    private JComboBox<String> toCurrencyCombo;
    private JLabel resultLabel;
    private Map<String, Double> exchangeRates;
    
    public GUICurrencyConverter() {
        setTitle("Currency Converter");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setLayout(new GridLayout(5, 2, 10, 10));
        
        initializeRates();
        createUI();
        
        setLocationRelativeTo(null);
        setVisible(true);
    }
    
    private void initializeRates() {
        exchangeRates = new HashMap<>();
        exchangeRates.put("USD", 1.0);
        exchangeRates.put("EUR", 0.85);
        exchangeRates.put("GBP", 0.75);
        exchangeRates.put("JPY", 110.50);
        exchangeRates.put("INR", 74.50);
    }
    
    private void createUI() {
        add(new JLabel("Amount:"));
        amountField = new JTextField();
        add(amountField);
        
        add(new JLabel("From Currency:"));
        fromCurrencyCombo = new JComboBox<>(exchangeRates.keySet().toArray(new String[0]));
        add(fromCurrencyCombo);
        
        add(new JLabel("To Currency:"));
        toCurrencyCombo = new JComboBox<>(exchangeRates.keySet().toArray(new String[0]));
        add(toCurrencyCombo);
        
        JButton convertButton = new JButton("Convert");
        convertButton.addActionListener(new ConvertButtonListener());
        add(convertButton);
        
        add(new JLabel("Result:"));
        resultLabel = new JLabel("0.00");
        add(resultLabel);
    }
    
    private class ConvertButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                double amount = Double.parseDouble(amountField.getText());
                String fromCurrency = (String) fromCurrencyCombo.getSelectedItem();
                String toCurrency = (String) toCurrencyCombo.getSelectedItem();
                
                double result = convert(amount, fromCurrency, toCurrency);
                DecimalFormat df = new DecimalFormat("#,##0.00");
                resultLabel.setText(df.format(result) + " " + toCurrency);
            } catch (NumberFormatException ex) {
                resultLabel.setText("Invalid amount!");
            }
        }
    }
    
    private double convert(double amount, String fromCurrency, String toCurrency) {
        if (fromCurrency.equals(toCurrency)) {
            return amount;
        }
        
        double amountInUSD = amount / exchangeRates.get(fromCurrency);
        return amountInUSD * exchangeRates.get(toCurrency);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GUICurrencyConverter());
    }
}