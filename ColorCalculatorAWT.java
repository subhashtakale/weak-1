import java.awt.*;
import java.awt.event.*;

class ColorCalculatorAWT extends Frame implements ActionListener {

    TextField t1, t2, t3;
    Button add, sub, mul, div, clear;
    Label l1, l2, l3;

    ColorCalculatorAWT() {

        setTitle("Color Calculator - AWT");
        setSize(800, 850);
        setLayout(null);

        // Background color
        setBackground(new Color(230, 240, 255));

        l1 = new Label("First Number");
        l2 = new Label("Second Number");
        l3 = new Label("Result");

        l1.setBounds(50, 50, 100, 25);
        l2.setBounds(50, 85, 100, 25);
        l3.setBounds(50, 120, 100, 25);

        t1 = new TextField();
        t2 = new TextField();
        t3 = new TextField();
        t3.setEditable(false);

        t1.setBounds(170, 50, 160, 25);
        t2.setBounds(170, 85, 160, 25);
        t3.setBounds(170, 120, 160, 25);

        // TextField colors
        t1.setBackground(Color.white);
        t2.setBackground(Color.white);
        t3.setBackground(Color.lightGray);

        add = new Button("+");
        sub = new Button("-");
        mul = new Button("*");
        div = new Button("/");
        clear = new Button("CLEAR");

        add.setBounds(60, 170, 50, 30);
        sub.setBounds(120, 170, 50, 30);
        mul.setBounds(180, 170, 50, 30);
        div.setBounds(240, 170, 50, 30);
        clear.setBounds(140, 220, 100, 35);

        // Button colors
        add.setBackground(Color.green);
        sub.setBackground(Color.orange);
        mul.setBackground(Color.cyan);
        div.setBackground(Color.pink);
        clear.setBackground(Color.red);

        add.setForeground(Color.white);
        clear.setForeground(Color.white);

        add(l1); add(l2); add(l3);
        add(t1); add(t2); add(t3);
        add(add); add(sub); add(mul); add(div); add(clear);

        add.addActionListener(this);
        sub.addActionListener(this);
        mul.addActionListener(this);
        div.addActionListener(this);
        clear.addActionListener(this);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {

        try {
            double a = Double.parseDouble(t1.getText());
            double b = Double.parseDouble(t2.getText());
            double result = 0;

            if (ae.getSource() == add)
                result = a + b;

            else if (ae.getSource() == sub)
                result = a - b;

            else if (ae.getSource() == mul)
                result = a * b;

            else if (ae.getSource() == div) {
                if (b == 0)
                    throw new ArithmeticException();
                result = a / b;
            }

            t3.setText(String.valueOf(result));

            if (ae.getSource() == clear) {
                t1.setText("");
                t2.setText("");
                t3.setText("");
            }

        } catch (ArithmeticException e) {
            t3.setText("Divide by Zero Error");
        } catch (NumberFormatException e) {
            t3.setText("Invalid Input");
        }
    }

    public static void main(String[] args) {
        new ColorCalculatorAWT();
    }
}
