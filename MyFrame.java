import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import javax.swing.*;

public class MyFrame extends JFrame implements ActionListener {

    JRadioButton pizzaButton;
    JRadioButton hamburgerButton;
    JRadioButton hotdogButton;
    ImageIcon pizzaIcon;
    ImageIcon hamburgerIcon;
    ImageIcon hotdogIcon;
    JLabel orderLabel;
    JLabel imageLabel;

    MyFrame() {
        super("Food Order");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new BorderLayout(10, 10));

        createIcons();

        pizzaButton = new JRadioButton("Pizza");
        hamburgerButton = new JRadioButton("Hamburger");
        hotdogButton = new JRadioButton("Hotdog");

        ButtonGroup group = new ButtonGroup();
        group.add(pizzaButton);
        group.add(hamburgerButton);
        group.add(hotdogButton);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(pizzaButton);
        buttonPanel.add(hamburgerButton);
        buttonPanel.add(hotdogButton);

        pizzaButton.addActionListener(this);
        hamburgerButton.addActionListener(this);
        hotdogButton.addActionListener(this);

        orderLabel = new JLabel("Please select an order", SwingConstants.CENTER);
        orderLabel.setFont(orderLabel.getFont().deriveFont(Font.BOLD, 18f));

        imageLabel = new JLabel();
        imageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        imageLabel.setVerticalAlignment(SwingConstants.CENTER);

        JPanel displayPanel = new JPanel(new BorderLayout());
        displayPanel.add(orderLabel, BorderLayout.NORTH);
        displayPanel.add(imageLabel, BorderLayout.CENTER);

        this.add(buttonPanel, BorderLayout.NORTH);
        this.add(displayPanel, BorderLayout.CENTER);

        this.setSize(360, 360);
        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }

    private void createIcons() {
        pizzaIcon = new ImageIcon(createPizzaIcon());
        hamburgerIcon = new ImageIcon(createHamburgerIcon());
        hotdogIcon = new ImageIcon(createHotdogIcon());
    }

    private Image createPizzaIcon() {
        int w = 160;
        int h = 120;
        BufferedImage image = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = image.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g.setColor(new Color(222, 171, 93));
        g.fillOval(10, 10, 140, 100);
        g.setColor(new Color(255, 203, 121));
        g.fillOval(20, 20, 120, 80);

        g.setColor(new Color(183, 28, 28));
        g.fillOval(50, 40, 18, 18);
        g.fillOval(90, 50, 18, 18);
        g.fillOval(70, 70, 18, 18);

        g.setColor(new Color(104, 55, 5));
        g.setStroke(new BasicStroke(4f));
        g.drawArc(30, 15, 100, 90, 30, 120);
        g.dispose();
        return image;
    }

    private Image createHamburgerIcon() {
        int w = 160;
        int h = 120;
        BufferedImage image = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = image.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g.setColor(new Color(237, 168, 84));
        g.fillRoundRect(20, 15, 120, 40, 30, 30);
        g.fillRoundRect(20, 65, 120, 30, 20, 20);

        g.setColor(new Color(97, 57, 20));
        g.fillRect(30, 50, 100, 20);

        g.setColor(new Color(125, 180, 70));
        g.fillOval(35, 45, 90, 16);

        g.setColor(new Color(254, 235, 170));
        for (int x = 35; x < 120; x += 14) {
            g.fillOval(x, 22, 8, 4);
        }

        g.dispose();
        return image;
    }

    private Image createHotdogIcon() {
        int w = 160;
        int h = 120;
        BufferedImage image = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = image.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g.setColor(new Color(205, 133, 63));
        g.fillRoundRect(20, 30, 120, 50, 40, 40);

        g.setColor(new Color(210, 180, 140));
        g.fillRoundRect(25, 27, 110, 56, 35, 35);

        g.setColor(new Color(171, 78, 0));
        g.fillRoundRect(35, 38, 90, 34, 20, 20);

        g.setColor(new Color(255, 205, 120));
        g.setStroke(new BasicStroke(6f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.drawLine(40, 55, 120, 55);
        g.dispose();
        return image;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == pizzaButton) {
            orderLabel.setText("You ordered Pizza");
            imageLabel.setIcon(pizzaIcon);
            System.out.println("You ordered Pizza");
        } else if (e.getSource() == hamburgerButton) {
            orderLabel.setText("You ordered Hamburger");
            imageLabel.setIcon(hamburgerIcon);
            System.out.println("You ordered Hamburger");
        } else if (e.getSource() == hotdogButton) {
            orderLabel.setText("You ordered Hotdog");
            imageLabel.setIcon(hotdogIcon);
            System.out.println("You ordered Hotdog");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MyFrame::new);
    }
}
