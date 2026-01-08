package ProyectoPreguntas;

import java.awt.Color;
import java.awt.Font;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class PantallaJavascript {
	
	public static void main(String[] args) {
		mostrarPantallaJavascript(); 
    }

	// Método para mostrar esta pantalla
	public static void mostrarPantallaJavascript() {
		
		// Libreria para la ventana
		JFrame ventanaJS = new JFrame();
		
		// titulo de la ventana
     	ventanaJS.setTitle("Pantalla de HTML");
		
		// Imagen de logo
     	ImageIcon imagenLogo = new ImageIcon("src\\ProyectoPreguntas\\img\\logo.png");
     	ventanaJS.setIconImage(imagenLogo.getImage());
		
		// Tamaño de la pantalla
		ventanaJS.setSize(400, 600);
		
		// Color de fondo de la pantalla
		ventanaJS.getContentPane().setBackground(new Color(255, 204, 0)); 
		
		// Pantalla centrada
		ventanaJS.setLocationRelativeTo(null);
		
		// Evitar que la pantalla modifique su tamaño
		ventanaJS.setResizable(false);
		
		// Cerrar programa al cerrar pantalla
		ventanaJS.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		// Libreria para poner el titulo
		JLabel titulo = new JLabel();
		
		// Agregar el label a la ventana
		ventanaJS.add(titulo);
		
		// Agregar texto al label
		titulo.setText("Lenguage de Javascript");
		
		// Habilitar layout
		ventanaJS.setLayout(null);
		
		// Posicionar el titutlo
		titulo.setBounds(90, 50, 400, 30);
		
		// Estilo al titulo
		titulo.setFont(new Font("Arial", Font.PLAIN, 20));
		
		// Color de la letra
		titulo.setForeground(Color.WHITE);
		
		// Libreria para agregar la informacion
		JLabel texto = new JLabel();
		
		// Añadir el texto
		texto.setText("<html><div style='text-align: center;'>"
			    + "JavaScript es un lenguaje de programación utilizado para añadir interactividad a las páginas web. "
			    + "Mientras que HTML estructura el contenido y CSS lo diseña visualmente, JavaScript permite que el contenido reaccione a acciones del usuario. "
			    + "Por ejemplo, puedes mostrar mensajes, cambiar elementos de la página sin recargarla o crear animaciones. "
			    + "Con JavaScript se pueden validar formularios, crear menús dinámicos, mostrar u ocultar secciones, y mucho más. "
			    + "Este lenguaje se ejecuta en el navegador, lo que permite una experiencia más fluida y dinámica para el usuario. "
			    + "Además, con el uso de bibliotecas y frameworks como React, Vue o jQuery, JavaScript ha evolucionado para crear aplicaciones web completas. "
			    + "Aprender JavaScript es esencial para desarrollar páginas web modernas e interactivas."
			    + "</div></html>");
		
		// Agregamos el texto a la ventana
		ventanaJS.add(texto);
		
		// Añadir color a las letras
		texto.setForeground(Color.WHITE);
		
		// Añadir configuracion del texto
		texto.setFont(new Font("Arial", Font.PLAIN, 14));
		
		// Posicionamos y damos tamaño al texto
		texto.setBounds(30, 50, 340, 400);
		
		// Botones para volver y siguiente
		JButton botonVolver = new JButton();
		JButton botonSiguiente = new JButton();
		
		// Configuracion boton volver
		ventanaJS.add(botonVolver);
		botonVolver.setText("Volver");
		botonVolver.setBounds(10, 530, 100, 25);
		botonVolver.setBackground(Color.RED);
		botonVolver.setForeground(Color.WHITE);
		botonVolver.setFocusable(false);
		
		// Configuracion boton Siguiente
		ventanaJS.add(botonSiguiente);
		botonSiguiente.setText("Siguente");
		botonSiguiente.setBounds(150, 425, 100, 25);
		botonSiguiente.setBackground(new Color(0x27AE60));
		botonSiguiente.setForeground(Color.WHITE);
		botonSiguiente.setFocusable(false);
		
		// Evento para volver
		botonVolver.addActionListener(e -> {
			ventanaJS.dispose();
			PantallaSeleccionarNivel.mostrarPantallaSeleccionarNivel();
		});
		
		// Evento para ir al cuestionario
		botonSiguiente.addActionListener(e -> {
			ventanaJS.dispose();
			PantallaCuestionarioJS.mostrarCuestionarioJS();
		});
		
		// Hacer visible a la pantalla
		ventanaJS.setVisible(true);
	}
}
