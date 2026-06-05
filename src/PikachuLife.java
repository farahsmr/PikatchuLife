import javax.swing.*;
import java.awt.*;

public class PikachuLife {
    // 1. data : Pikachu's Brain
    int hunger = 10;
    int happiness = 10;

    JLabel petLabel;
    JLabel statusLabel;

    // 2. assets
    ImageIcon normalImg = createIcon("resources/normal.png");
    ImageIcon eatingImg = createIcon("resources/eating.png");
    ImageIcon sadImg    = createIcon("resources/sad.png");
    ImageIcon sleepImg  = createIcon("resources/sleeping.png");
    ImageIcon happyImg  = createIcon("resources/happy.png");

    public PikachuLife() {
        JFrame frame = new JFrame("Pikachu Life");
        frame.setSize(600, 700);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());
        frame.getContentPane().setBackground(new Color(255, 255, 200));

        petLabel = new JLabel(normalImg);
        statusLabel = new JLabel("Pika? (Hunger: " + hunger + " | Happy: " + happiness + ")");
        statusLabel.setFont(new Font("Arial", Font.BOLD, 18));

        // Button Panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(2, 2)); // 2 rows, 2 columns

        JButton donutBtn = new JButton("Feed Donut 🍩");
        JButton sleepBtn = new JButton("Sleep 🌙");
        JButton petBtn   = new JButton("Pet Pikachu ✨");
        JButton ignoreBtn = new JButton("Ignore 🏃");

        // Logic for each Button

        // Donut : Increases hunger + changes to eating icon
        donutBtn.addActionListener(e -> {
            hunger += 5;
            updateState(eatingImg, "Yum! A Donut!");
        });

        // sleepBtn code
        sleepBtn.addActionListener(e -> {
            petLabel.setIcon(sleepImg); // Uses the variable at the top
            statusLabel.setText("Zzzzz... Pikachu is napping.");
        });

        // Pet: Increases happiness + changes to happy icon
        petBtn.addActionListener(e -> {
            happiness += 5;
            updateState(happyImg, "Pika-pi!! <3");
        });

        // Ignore : Decreases stats to trigger Sadness
        ignoreBtn.addActionListener(e -> {
            hunger -= 5;
            happiness -= 5;
            if (hunger < 5 || happiness < 5) {
                updateState(sadImg, "Pikachu feels lonely...");
            } else {
                updateState(normalImg, "Pikachu is confused.");
            }
        });

        buttonPanel.add(donutBtn);
        buttonPanel.add(sleepBtn);
        buttonPanel.add(petBtn);
        buttonPanel.add(ignoreBtn);

        frame.add(statusLabel, BorderLayout.NORTH);
        frame.add(petLabel, BorderLayout.CENTER);
        frame.add(buttonPanel, BorderLayout.SOUTH);
        frame.setVisible(true);
    }

    private void updateState(ImageIcon icon, String message) {
        petLabel.setIcon(icon);
        statusLabel.setText(message + " (Hunger: " + hunger + " | Happy: " + happiness + ")");

        // Logic: Only start the timer for "Action" images (Donut/Pet)
        if (icon == eatingImg || icon == happyImg) {
            Timer timer = new Timer(5000, e -> {
                petLabel.setIcon(normalImg);
                statusLabel.setText("Pikachu is chilling... (Hunger: " + hunger + ")");
            });
            timer.setRepeats(false);
            timer.start();
        }
    }
    private ImageIcon createIcon(String path) {
        ImageIcon icon = new ImageIcon(path);
        Image img = icon.getImage().getScaledInstance(300, 300, Image.SCALE_SMOOTH);
        return new ImageIcon(img);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PikachuLife());
    }
}