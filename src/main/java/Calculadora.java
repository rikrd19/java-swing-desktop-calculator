import com.formdev.flatlaf.FlatDarculaLaf;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Calculadora extends JFrame {
    private JPanel panelPrincipal;
    private JTextField primerNro;
    private JTextField segundoNro;
    private JComboBox<String> operaciones;
    private JButton calcularButton;
    private JButton limpiarButton;
    private JLabel resultado;

    // Constructor de la clase Calculadora
    public Calculadora() {
        configuracion();
        calcularButton.addActionListener(e -> calcular());
        limpiarButton.addActionListener(e -> limpiar());
    }

    private void calcular() {
        if (primerNro.getText().isEmpty() || segundoNro.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Complete los campos");
        } else {
            double num1 = Double.parseDouble(this.primerNro.getText());
            double num2 = Double.parseDouble(this.segundoNro.getText());
            String operacion = (String) this.operaciones.getSelectedItem();
            double resultado = 0;

            switch (operacion) {
                case "Suma" -> {
                    resultado = num1 + num2;
                    break;
                }
                case "Resta" -> {
                    resultado = num1 - num2;
                    break;
                }
                case "Multiplicación" -> {
                    resultado = num1 * num2;
                    break;
                }
                case "División" -> {
                    if (num2 != 0) {
                        resultado = num1 / num2;
                    } else {
                        JOptionPane.showMessageDialog(null, "No se puede dividir por cero");
                        return;
                    }
                }
            }
            this.resultado.setText(String.valueOf(resultado));
        }
    }

     private void limpiar() {
        primerNro.setText("");
        segundoNro.setText("");
        operaciones.setSelectedIndex(0);
        resultado.setText("00");
        primerNro.requestFocus();
    }

    private void configuracion() {
        setContentPane(panelPrincipal);
        setTitle("Calculadora Básica");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }


    public static void main(String[] args) {
        FlatDarculaLaf.setup();
        Calculadora calculadora = new Calculadora();
        calculadora.setVisible(true);
    }
}
