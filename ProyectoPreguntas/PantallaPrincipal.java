package ProyectoPreguntas;

import java.awt.Color;
import java.awt.Font;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class PantallaPrincipal {
	
	public static void main(String[] args) {
        mostrarPantallaPrincipal(); 
    }

	public static void mostrarPantallaPrincipal() {
			
		// Libreria para la ventana
		JFrame ventanaPrincipal = new JFrame();
		
		// Imagen de logo
     	ImageIcon imagenLogo = new ImageIcon("src\\ProyectoPreguntas\\img\\logo.png");
     	ventanaPrincipal.setIconImage(imagenLogo.getImage());
		
		// Terminar de ejecutar al cerrar la aplicacion
		ventanaPrincipal.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		// Tamaño de la pantalla
		ventanaPrincipal.setSize(400, 600);
		
		// Titulo de la pantalla
		ventanaPrincipal.setTitle("Pantalla de Bienvenida");
		
		// Evitar que el usuario modifique el tamaño de la pantalla
		ventanaPrincipal.setResizable(false);
		
		// Color de fondo 
		ventanaPrincipal.getContentPane().setBackground(new Color(0x2C3E50));
		
		// Ventana en medio de la pantalla
		ventanaPrincipal.setLocationRelativeTo(null);
		
		// Para que funcione el posicionamiento
		ventanaPrincipal.setLayout(null);
		
		// Libreria para el texto
		JLabel titulo = new JLabel();
		
		// Agregar texto de titulo seleccionar 
		titulo.setText("<html><div style='text-align: center;'>"
			    + "Bienvenido a este entorno interactivo de <br> aprendizaje, "
			    + "diseñado para ayudarte a dominar <br> el desarrollo web."
			    + "Avanzarás desde los <br> conceptos más básicos como HTML, CSS y <br> JavaScript,"
			    + "hasta temas más avanzados <br> como desarrollo dinámico.<br>"
			    + "Al finalizar cada tema, realizarás un breve <br> cuestionario"
			    + "que reforzará tu aprendizaje y <br> evaluará tu comprensión."
			    + "</div></html>");

		// Añadir el texto a la pantalla
		ventanaPrincipal.add(titulo);
		
		// Agregar color a las letras
		titulo.setForeground(Color.WHITE);
		
		// Posicionar el texto 
		titulo.setBounds(15, 15, 350, 325); 

		// Cambiar tamaño de la letra y fuente
		titulo.setFont(new Font("Arial", Font.PLAIN, 17));
		
		// Libreria para agregar botones
		JButton botonSalir = new JButton();
		JButton botonSiguiente = new JButton();
		
		// Quitar focus a los botones
		botonSalir.setFocusable(false);
		botonSiguiente.setFocusable(false);
		
		// Boton para salir
		botonSalir.setText("Salir");
		
		// Añadir boton a la pantalla
		ventanaPrincipal.add(botonSalir);
		
		// Tamaño del boton
		botonSalir.setBounds(80, 325, 100, 30);
		
		// Fondo del boton salir
		botonSalir.setBackground(new Color(0xE74C3C));
		
		// Color de letras de salir
		botonSalir.setForeground(Color.WHITE);
		
		// Boton para elegir seccion
		botonSiguiente.setText("Siguiente");
		
		// Añadir boton
		ventanaPrincipal.add(botonSiguiente);
		
		// Tamaño del boton
		botonSiguiente.setBounds(210, 325, 100, 30);
		
		// Fondo del boton salir
		botonSiguiente.setBackground(new Color(0x27AE60));
				
		// Color de letras de salir
		botonSiguiente.setForeground(Color.WHITE);
		
		// Evento click para continuar
		botonSiguiente.addActionListener(e -> {
			ventanaPrincipal.dispose();
			PantallaSeleccionarNivel.mostrarPantallaSeleccionarNivel();
		});
		
		// Evento para salir del programa
		botonSalir.addActionListener(e -> {
			ventanaPrincipal.dispose();
		});

		// Mostrar la ventana
		ventanaPrincipal.setVisible(true);	
	}
}
