import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.Desktop;
import java.io.IOE.xception;
public class HomePage {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            createAndShowGUI();
        });
    }

    private static void createAndShowGUI() {
        
        JFrame frame = new JFrame("Welcome");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);

        
        ImageIcon backgroundIcon = new ImageIcon("ele3.png"); // Replace with your image file

       
        JPanel backgroundPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                // Draw the background image
                g.drawImage(backgroundIcon.getImage(), 0, 0, getWidth(), getHeight(), this);
            }
        };

        backgroundPanel.setLayout(new BorderLayout());

        
        JMenuBar menuBar = new JMenuBar();

        
        JMenu homeMenu = new JMenu("Home");
        menuBar.add(homeMenu);

        
        JMenu calculateMenu = new JMenu("Calculate");
        homeMenu.add(calculateMenu);


        JMenuItem calculateBillItem = new JMenuItem("Calculate Bill");
        calculateMenu.add(calculateBillItem);

        
        calculateBillItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SwingUtilities.invokeLater(() -> {
                    ElectricityBill frame = new ElectricityBill();
                    frame.setTitle("Electricity Billing System");
                    frame.setSize(1200, 800);
                    frame.setLocationRelativeTo(null);
                    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                    frame.setVisible(true);
                });
            }
        });

        
        JMenu utilityMenu = new JMenu("Utility");
        menuBar.add(utilityMenu);

        
        JMenuItem calculatorItem = new JMenuItem("Calculator");
        utilityMenu.add(calculatorItem);

        
calculatorItem.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            String os = System.getProperty("os.name").toLowerCase();
            ProcessBuilder processBuilder = new ProcessBuilder();

            if (os.contains("win")) {
                // For Windows
                processBuilder.command("calc");
            } else if (os.contains("nix") || os.contains("nux") || os.contains("mac")) {
                // For Linux or macOS
                processBuilder.command("gnome-calculator");  // Change to the calculator app on your system
            }

            processBuilder.start();
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null, "Unable to open calculator.");
        }
    }
});

        
        frame.setJMenuBar(menuBar);

        
        frame.setContentPane(backgroundPanel);

        
        frame.setVisible(true);
    }
}
