import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CurrencyConverter extends JFrame implements ActionListener {
    JTextField amountField;
    JButton convertButton;
    JComboBox<String> fromCurrencyComboBox, toCurrencyComboBox;
    JLabel resultLabel;

    CurrencyConverter() {
        setLayout(new BorderLayout());

        JPanel panel = new JPanel();
        panel.setLayout(null);

        JLabel heading = new JLabel("Currency Converter");
        heading.setBounds(150, 10, 250, 30);
        heading.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(heading);

        JLabel amountLabel = new JLabel("Amount (USD):");
        amountLabel.setBounds(30, 60, 120, 20);
        panel.add(amountLabel);

        amountField = new JTextField();
        amountField.setBounds(160, 60, 100, 20);
        panel.add(amountField);

        fromCurrencyComboBox = new JComboBox<>(new String[]{"USD"});
        fromCurrencyComboBox.setBounds(280, 60, 80, 20);
        panel.add(fromCurrencyComboBox);

        JLabel toLabel = new JLabel("Convert to:");
        toLabel.setBounds(30, 100, 100, 20);
        panel.add(toLabel);

        toCurrencyComboBox = new JComboBox<>(new String[]{"INR"});
        toCurrencyComboBox.setBounds(160, 100, 100, 20);
        panel.add(toCurrencyComboBox);

        convertButton = new JButton("Convert");
        convertButton.setBounds(160, 140, 100, 30);
        convertButton.addActionListener(this);
        panel.add(convertButton);

        resultLabel = new JLabel("Result: ");
        resultLabel.setBounds(30, 180, 300, 20);
        panel.add(resultLabel);

        setContentPane(panel);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == convertButton) {
            try {
                double amountUSD = Double.parseDouble(amountField.getText());
                String fromCurrency = (String) fromCurrencyComboBox.getSelectedItem();
                String toCurrency = (String) toCurrencyComboBox.getSelectedItem();
                double exchangeRate = 74.0;  // Update this rate as needed

                if (fromCurrency.equals("USD") && toCurrency.equals("INR")) {
                    double convertedAmount = amountUSD * exchangeRate;
                    resultLabel.setText("Result: " + amountUSD + " USD = " + convertedAmount + " INR");
                } else {
                    resultLabel.setText("Invalid conversion.");
                }
            } catch (NumberFormatException ex) {
                resultLabel.setText("Invalid input. Please enter a valid number.");
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            CurrencyConverter frame = new CurrencyConverter();
            frame.setTitle("Currency Converter");
            frame.setSize(400, 250);
            frame.setLocationRelativeTo(null);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setVisible(true);
        });
    }
}

