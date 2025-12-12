package authentification.ui.frames;

import java.awt.*;
import javax.swing.*;

public class VisitorFrame extends JFrame {
    JPanel mainPanel = new JPanel() {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g.create();
            int w = getWidth();
            int h = getHeight();
            Color color1 = new Color(0, 102, 204);
            Color color2 = new Color(52, 152, 219);
            GradientPaint gp = new GradientPaint(0, 0, color1, w, h, color2);
            g2d.setPaint(gp);
            g2d.fillRect(0, 0, w, h);
            g2d.dispose();
        }
    };

    public VisitorFrame() {

        setTitle("Visitor Page");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
        setLayout(null);

        mainPanel.setBounds(0, 0, 800, 600);
        mainPanel.setLayout(null);

        // Card Panel
        JPanel infoCard = new JPanel();
        infoCard.setLayout(null);
        infoCard.setBackground(Color.white);
        infoCard.setBounds(150, 120, 500, 300);
        infoCard.setBorder(BorderFactory.createLineBorder(Color.GRAY, 2));

        JLabel welcomeLabel = new JLabel("Welcome Visitor!");
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 26));
        welcomeLabel.setBounds(145, 30, 300, 40);
        infoCard.add(welcomeLabel);

        JLabel labelInfo = new JLabel(
                "<html>You are now logged in as a visitor.<br>Enjoy browsing our app!</html>");
        labelInfo.setFont(new Font("Arial", Font.PLAIN, 16));
        labelInfo.setBounds(120, 90, 300, 80);
        infoCard.add(labelInfo);

        JButton okButton = new JButton("OK");
        okButton.setBounds(150, 200, 200, 40);

        okButton.addActionListener(e -> {
            dispose();
             WelcomeFrame welcomeFrame = new WelcomeFrame();
             welcomeFrame.setVisible(true);
        });

        infoCard.add(okButton);
        mainPanel.add(infoCard);

        add(mainPanel);
        setVisible(true);
    }
}
