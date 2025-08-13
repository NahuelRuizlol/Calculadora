package Calculadora;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class calculadora_papu extends JFrame {

    private JTextField txtNum1, txtNum2, txtResultado;
    private JButton btnSuma, btnResta, btnMulti, btnDivi;

    public calculadora_papu() {
        setTitle("Calculadora :D");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(5, 2));

        txtNum1 = new JTextField();
        txtNum2 = new JTextField();
        txtResultado = new JTextField();
        txtResultado.setEditable(false);

        btnSuma = new JButton("Suma :)");
        btnResta = new JButton("Resta :(");
        btnMulti = new JButton("Multiplica :P");
        btnDivi = new JButton("Divide XD");

        add(new JLabel("Número 1:"));
        add(txtNum1);
        add(new JLabel("Número 2:"));
        add(txtNum2);
        add(new JLabel("Resultado:"));
        add(txtResultado);
        add(btnSuma);
        add(btnResta);
        add(btnMulti);
        add(btnDivi);

        btnSuma.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                double n1 = Double.parseDouble(txtNum1.getText());
                double n2 = Double.parseDouble(txtNum2.getText());
                txtResultado.setText(String.valueOf(n1 + n2));
            }
        });

        btnResta.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                double n1 = Double.parseDouble(txtNum1.getText());
                double n2 = Double.parseDouble(txtNum2.getText());
                txtResultado.setText(String.valueOf(n1 - n2));
            }
        });

        btnMulti.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                double n1 = Double.parseDouble(txtNum1.getText());
                double n2 = Double.parseDouble(txtNum2.getText());
                txtResultado.setText(String.valueOf(n1 * n2));
            }
        });

        btnDivi.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                double n1 = Double.parseDouble(txtNum1.getText());
                double n2 = Double.parseDouble(txtNum2.getText());
                txtResultado.setText(String.valueOf(n1 / n2));
            }
        });
    }

    public static void main(String[] args) {
    
    }
}
