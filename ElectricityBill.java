import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileWriter;
import java.io.IOException;

public class ElectricityBill extends JFrame implements ActionListener {
    JTextField nameField, addressField, meternumField, polenoField;
    Choice monthCho;
    JTextField unitText;
    JButton submit, cancel, printButton;
    JTextArea textArea;
    JRadioButton clRadioButton, dlRadioButton;
    ButtonGroup radioGroup;
    JProgressBar progressBar;
    JLabel meterTypeLabel;
    JComboBox<String> meterTypeComboBox;

    ElectricityBill() {
        setLayout(new BorderLayout());

        
        Image backgroundImg = new ImageIcon("ele1.png").getImage();

        
        JPanel background = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                // Draw the background image
                g.drawImage(backgroundImg, 0, 0, getWidth(), getHeight(), this);
            }
        };
        background.setLayout(new BorderLayout());

        add(background);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        background.add(panel, BorderLayout.CENTER);
        panel.setOpaque(false);

        
        JLabel heading = new JLabel("Electricity Billing System");
        heading.setBounds(333, 11, 520, 47);
        heading.setFont(new Font("Lucida Calligraphy", Font.BOLD, 35));
        panel.add(heading);

        
        clRadioButton = new JRadioButton("CL (Commercial Light)");
        dlRadioButton = new JRadioButton("DL (Domestic Light)");

        clRadioButton.setBounds(50, 67, 160, 35);
        dlRadioButton.setBounds(245, 67, 160, 35);

        radioGroup = new ButtonGroup();
        radioGroup.add(clRadioButton);
        radioGroup.add(dlRadioButton);

        panel.add(clRadioButton);
        panel.add(dlRadioButton);

        
        JLabel meternumLabel = new JLabel("Meter Number");
        meternumLabel.setBounds(50, 115, 200, 32);
        Font labelFont = meternumLabel.getFont();
        meternumLabel.setFont(new Font(labelFont.getName(), Font.BOLD, 27));
        panel.add(meternumLabel);

        meternumField = new JTextField();
        meternumField.setBounds(250, 125, 120, 22);
        panel.add(meternumField);

        
        meterTypeLabel = new JLabel("Meter Type");
        Font labelfont = meterTypeLabel.getFont();
        meterTypeLabel.setFont(new Font(labelfont.getName(), Font.BOLD, 27));
        meterTypeLabel.setBounds(50, 158, 150, 32);
        panel.add(meterTypeLabel);

        String[] meterTypes = {"Electric", "Solar"};
        meterTypeComboBox = new JComboBox<>(meterTypes);
        meterTypeComboBox.setBounds(220, 165, 120, 25);
        panel.add(meterTypeComboBox);

        
        JLabel polenoLabel = new JLabel("Pole Number");
        Font font = polenoLabel.getFont();
        polenoLabel.setFont(new Font(font.getName(), Font.BOLD, 27));
        polenoLabel.setBounds(50, 200, 200, 30);
        panel.add(polenoLabel);

        polenoField = new JTextField();
        polenoField.setBounds(235, 210, 115, 22);
        panel.add(polenoField);

        
        JLabel nameLabel = new JLabel("Name");
        Font fontt = nameLabel.getFont();
        nameLabel.setFont(new Font(fontt.getName(), Font.BOLD, 28));
        nameLabel.setBounds(57, 238, 100, 30);
        panel.add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(176, 247, 188, 22);
        panel.add(nameField);

        
        JLabel addressLabel = new JLabel("Address");
        Font fon = addressLabel.getFont();
        addressLabel.setFont(new Font(fon.getName(), Font.BOLD, 27));
        addressLabel.setBounds(50, 280, 130, 23);
        panel.add(addressLabel);

        addressField = new JTextField();
        addressField.setBounds(200, 280, 189, 25);
        panel.add(addressField);

        
        JLabel unitconsumed = new JLabel("Unit Consumed");
        Font f = unitconsumed.getFont();
        unitconsumed.setFont(new Font(f.getName(), Font.BOLD, 25));
        unitconsumed.setBounds(50, 320, 200, 23);
        panel.add(unitconsumed);

        unitText = new JTextField();
        unitText.setBounds(250, 320, 50, 23);
        panel.add(unitText);

        
        JLabel month = new JLabel("Month");
        Font fo = month.getFont();
        month.setFont(new Font(fo.getName(), Font.BOLD, 27));
        month.setBounds(50, 360, 100, 30);
        panel.add(month);

        monthCho = new Choice();
        monthCho.add("January");
        monthCho.add("February");
        monthCho.add("March");
        monthCho.add("April");
        monthCho.add("May");
        monthCho.add("June");
        monthCho.add("July");
        monthCho.add("August");
        monthCho.add("September");
        monthCho.add("October");
        monthCho.add("November");
        monthCho.add("December");
        monthCho.setBounds(172, 365, 120, 37);
        panel.add(monthCho);

        
        submit = new JButton("Submit");
        submit.setBounds(80, 430, 110, 40);
        submit.setBackground(Color.black);
        submit.setForeground(Color.white);
        submit.addActionListener(this);
        panel.add(submit);

        
        cancel = new JButton("Cancel");
        cancel.setBounds(220, 430, 110, 40);
        cancel.setBackground(Color.black);
        cancel.setForeground(Color.white);
        cancel.addActionListener(this);
        panel.add(cancel);

       
        progressBar = new JProgressBar(0, 100);
        progressBar.setBounds(80, 500, 240, 30);
        progressBar.setStringPainted(true);
        progressBar.setVisible(false);
        panel.add(progressBar);

        
        printButton = new JButton("Print");
        printButton.setBounds(547, 610, 110, 35);
        printButton.setBackground(Color.black);
        printButton.setForeground(Color.white);
        printButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String billDetails = textArea.getText();

                if (!billDetails.isEmpty()) {
                    JFileChooser fileChooser = new JFileChooser();
                    fileChooser.setDialogTitle("Save as");
                    int userSelection = fileChooser.showSaveDialog(null);

                    if (userSelection == JFileChooser.APPROVE_OPTION) {
                        java.io.File fileToSave = fileChooser.getSelectedFile();
                        try {
                            FileWriter writer = new FileWriter(fileToSave);
                            writer.write(billDetails);
                            writer.close();
                            JOptionPane.showMessageDialog(null, "File saved successfully!");
                        } catch (IOException ex) {
                            ex.printStackTrace();
                            JOptionPane.showMessageDialog(null, "Error saving the file.");
                        }
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "No bill details to print.");
                }
            }
        });
        panel.add(printButton);

        
        textArea = new JTextArea();
        textArea.setBounds(550, 80, 350, 500);
        textArea.setWrapStyleWord(true);
        textArea.setLineWrap(true);
        Font titleFont = new Font("Georgia", Font.BOLD, 23);
        textArea.setFont(titleFont);
        textArea.setText("     ......  Electricity Bill  ......");
        textArea.setCaretPosition(textArea.getDocument().getLength());

        
        textArea.setBackground(Color.BLACK); 
        textArea.setForeground(Color.WHITE); 

        panel.add(textArea);


        setContentPane(background);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ElectricityBill frame = new ElectricityBill();
            frame.setTitle("Electricity Billing System");
            frame.setSize(1200, 800);
            frame.setLocationRelativeTo(null);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setVisible(true);
        });
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == submit) {
            submit.setEnabled(false);
            progressBar.setValue(0);
            progressBar.setVisible(true);

            SwingWorker<Void, Integer> worker = new SwingWorker<Void, Integer>() {
                @Override
                protected Void doInBackground() {
                    for (int i = 0; i <= 100; i++) {
                        try {
                            Thread.sleep(50);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                        publish(i);
                    }

                    String unitConsumedStr = unitText.getText();
                    double unitConsumed = Double.parseDouble(unitConsumedStr);

                    double ratePerUnitUSD = 2.0;
                    double billAmountUSD = unitConsumed * ratePerUnitUSD;

                    double exchangeRateUSDToINR = 7.0;
                    double billAmountINR = billAmountUSD * exchangeRateUSDToINR;

                    String selectedMeterType = (String) meterTypeComboBox.getSelectedItem();

                    if (selectedMeterType.isEmpty() ||
                        meternumField.getText().isEmpty() ||
                        polenoField.getText().isEmpty() ||
                        nameField.getText().isEmpty() ||
                        addressField.getText().isEmpty() ||
                        unitConsumedStr.isEmpty()) {
                        textArea.setText("     ......  Electricity Bill  ......\nPlease fill all the above details above.");
                    } else {
                        textArea.setText("     ......  Electricity Bill  ......\n");
                        textArea.append("\nMeter Type: " + selectedMeterType + // Display the selected meter type
                                "\nName: " + nameField.getText() +
                                "\nAddress: " + addressField.getText() +
                                "\nMeter Number: " + meternumField.getText() +
                                "\nPole Number: " + polenoField.getText() +
                                "\nMonth: " + monthCho.getSelectedItem() +
                                "\nUnit Consumed: " + unitConsumed + " kWh" +
                                "\nElectricity Bill: ₹" + billAmountINR + "\n");
                    }
                    return null;
                }

                @Override
                protected void process(java.util.List<Integer> chunks) {
                    int progress = chunks.get(chunks.size() - 1);
                    progressBar.setValue(progress);
                }

                @Override
                protected void done() {
                    submit.setEnabled(true);
                    progressBar.setVisible(false);
                }
            };

            worker.execute();
        } else if (e.getSource() == cancel) {
            meternumField.setText("");
            polenoField.setText("");
            nameField.setText("");
            addressField.setText("");
            unitText.setText("");
            meterTypeComboBox.setSelectedIndex(0);
            monthCho.select(0);
            textArea.setText("     ......  Electricity Bill  ......");
        }
    }
}
