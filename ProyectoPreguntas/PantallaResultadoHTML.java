package ProyectoPreguntas;

import java.awt.Color;
import java.awt.Font;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class PantallaResultadoHTML {

    public static int puntuacion = 0;

    public static void main(String[] args) {
    	mostrarPantallaResultadoHTML();
    }

    public static void mostrarPantallaResultadoHTML() {
        // Libreria para la ventana
        JFrame ventanaResultado = new JFrame("Resultado del Cuestionario");
        ventanaResultado.setSize(400, 300);
        ventanaResultado.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventanaResultado.setLocationRelativeTo(null);
        ventanaResultado.setLayout(null);
        ventanaResultado.getContentPane().setBackground(new Color(255, 51, 51));
        
        // Imagen de logo
     	ImageIcon imagenLogo = new ImageIcon("src\\ProyectoPreguntas\\img\\logo.png");
     	ventanaResultado.setIconImage(imagenLogo.getImage());

        // Libreria para la etiqueta de mostrar el resultado
        JLabel resultado = new JLabel("Tu puntuación final es: " + puntuacion + " de 3");
        resultado.setFont(new Font("Arial", Font.BOLD, 20));
        resultado.setBounds(60, 50, 300, 50);
        resultado.setForeground(Color.WHITE);

        // Agregar etiqueta a la ventana
        ventanaResultado.add(resultado);
        
        // Libreria para boton de ir a inicio
        JButton irInicio = new JButton();
        ventanaResultado.add(irInicio);
        irInicio.setText("Ir a inicio");
        irInicio.setBounds(150, 115, 100, 25);
        irInicio.setBackground(new Color(0x27AE60));
        irInicio.setForeground(Color.WHITE);
        irInicio.setFocusable(false);
        
        // Libreria para boton de ir a volver
        JButton volver = new JButton();
        ventanaResultado.add(volver);
        volver.setText("Volver");
        volver.setBounds(10, 230, 100, 25);
        volver.setBackground(Color.RED);
        volver.setForeground(Color.WHITE);
        volver.setFocusable(false);
        
        // Evento para volver
        volver.addActionListener(e -> {
        	ventanaResultado.dispose();
        	PantallaCuestionarioHTML.mostrarCuestionarioHTML();
        });
        
        // Evento para volver
        irInicio.addActionListener(e -> {
        	ventanaResultado.dispose();
        	PantallaPrincipal.mostrarPantallaPrincipal();
        });

        // Hacer visible
        ventanaResultado.setVisible(true);
    }
}
