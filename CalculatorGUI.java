
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CalculatorGUI extends JFrame implements ActionListener {

    JTextField display;
    double num1, num2, result;
    char operator;
    boolean startNew = true;

    CalculatorGUI() {

        setTitle("My Simple Calculator");
        setSize(380, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        getContentPane().setBackground(new Color(30, 30, 45));

        // Display screen
        display = new JTextField("0");
        display.setFont(new Font("Arial", Font.BOLD, 35));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);
        display.setBackground(new Color(45, 45, 65));
        display.setForeground(Color.WHITE);
        display.setBorder(BorderFactory.createEmptyBorder(20, 15, 20, 15));

        add(display, BorderLayout.NORTH);

        // Button panel
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 4, 8, 8));
        panel.setBackground(new Color(30, 30, 45));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        String buttons[] = {
            "C", "DEL", "%", "/",
            "7", "8", "9", "*",
            "4", "5", "6", "-",
            "1", "2", "3", "+",
            "+/-", "0", ".", "="
        };

        for (String text : buttons) {

            JButton button = new JButton(text);
            button.setFont(new Font("Arial", Font.BOLD, 22));
            button.setFocusPainted(false);
            button.setBorderPainted(false);
            button.setOpaque(true);

            if ("/*-+=".contains(text) && text.length() == 1) {
                button.setBackground(new Color(255, 145, 50));
                button.setForeground(Color.WHITE);
            }
            else if (text.equals("C") || text.equals("⌫")
                    || text.equals("%") || text.equals("+/-")) {
                button.setBackground(new Color(90, 90, 115));
                button.setForeground(Color.WHITE);
            }
            else if (text.equals("=")) {
                button.setBackground(new Color(40, 180, 120));
                button.setForeground(Color.WHITE);
            }
            else {
                button.setBackground(new Color(65, 65, 85));
                button.setForeground(Color.WHITE);
            }

            button.addActionListener(this);
            panel.add(button);
        }

        add(panel, BorderLayout.CENTER);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        String command = e.getActionCommand();

        if (command.matches("[0-9]")) {

            if (startNew || display.getText().equals("0")) {
                display.setText(command);
            } else {
                display.setText(display.getText() + command);
            }

            startNew = false;
        }

        else if (command.equals(".")) {

            if (startNew) {
                display.setText("0.");
                startNew = false;
            }
            else if (!display.getText().contains(".")) {
                display.setText(display.getText() + ".");
            }
        }

        else if (command.equals("C")) {
            display.setText("0");
            num1 = 0;
            num2 = 0;
            result = 0;
            operator = '\0';
            startNew = true;
        }

        else if (command.equals("DEL")) {

            if (!startNew && display.getText().length() > 1) {
                display.setText(display.getText().substring(
                    0, display.getText().length() - 1));
            } else {
                display.setText("0");
                startNew = true;
            }
        }

        else if (command.equals("+/-")) {

            double value = Double.parseDouble(display.getText());
            display.setText(String.valueOf(-value));
            startNew = false;
        }

        else if (command.equals("%")) {

            double value = Double.parseDouble(display.getText());
            display.setText(String.valueOf(value / 100));
            startNew = true;
        }

        else if (command.equals("=")) {

            if (operator == '\0' || startNew) {
                return;
            }

            num2 = Double.parseDouble(display.getText());

            switch (operator) {

                case '+':
                    result = num1 + num2;
                    break;

                case '-':
                    result = num1 - num2;
                    break;

                case '*':
                    result = num1 * num2;
                    break;

                case '/':
                    if (num2 == 0) {
                        display.setText("Cannot divide by zero");
                        operator = '\0';
                        startNew = true;
                        return;
                    }
                    result = num1 / num2;
                    break;
            }

            if (result == (long) result) {
                display.setText(String.valueOf((long) result));
            } else {
                display.setText(String.valueOf(result));
            }

            operator = '\0';
            startNew = true;
        }

        else {

            num1 = Double.parseDouble(display.getText());
            operator = command.charAt(0);
            startNew = true;
        }
    }

    public static void main(String[] args) {
        new CalculatorGUI();
    }
}
