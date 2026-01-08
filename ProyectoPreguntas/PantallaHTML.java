package ProyectoPreguntas;

import java.awt.Color;
import java.awt.Font;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class PantallaHTML {
	
	public static void main(String[] args) {
		mostrarPantallaHTML(); 
    }

	// Método para mostrar esta pantalla
	public static void mostrarPantallaHTML() {
		
		// Libreria para la ventana
		JFrame ventanaCuestionarioHTML = new JFrame();
		
		// Imagen de logo
     	ImageIcon imagenLogo = new ImageIcon("src\\ProyectoPreguntas\\img\\logo.png");
     	ventanaCuestionarioHTML.setIconImage(imagenLogo.getImage());
     	
     	// titulo de la ventana
     	ventanaCuestionarioHTML.setTitle("Pantalla de HTML");
     	
		// Tamaño de la pantalla
     	ventanaCuestionarioHTML.setSize(400, 600);
		
		// Color de fondo de la pantalla
     	ventanaCuestionarioHTML.getContentPane().setBackground(new Color(255, 51, 51)); 
		
		// Pantalla centrada
     	ventanaCuestionarioHTML.setLocationRelativeTo(null);
		
		// Evitar que la pantalla modifique su tamaño
     	ventanaCuestionarioHTML.setResizable(false);
		
		// Cerrar programa al cerrar pantalla
     	ventanaCuestionarioHTML.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		// Libreria para poner el titulo
		JLabel titulo = new JLabel();
		
		// Agregar el label a la ventana
		ventanaCuestionarioHTML.add(titulo);
		
		// Agregar texto al label
		titulo.setText("Lenguage de Marcado (HTML)");
		
		// Habilitar layout
		ventanaCuestionarioHTML.setLayout(null);
		
		// Posicionar el titutlo
		titulo.setBounds(55, 50, 400, 30);
		
		// Estilo al titulo
		titulo.setFont(new Font("Arial", Font.PLAIN, 20));
		
		// Color de la letra
		titulo.setForeground(Color.WHITE);
		
		// Libreria para agregar la informacion
		JLabel texto = new JLabel();
		
		// Añadir el texto
		texto.setText("<html><div style='text-align: center;'>"
			    + "HTML (HyperText Markup Language) es el lenguaje base para crear el contenido de las páginas web. "
			    + "No es un lenguaje de programación, sino un lenguaje de marcado, lo que significa que se usa para estructurar "
			    + "y organizar la información en la web. Con HTML se definen elementos como encabezados, párrafos, enlaces, imágenes y más. "
			    + "Por ejemplo, si quieres mostrar un título, usas la etiqueta &lt;h1&gt;, si quieres agregar un párrafo, usas &lt;p&gt;, "
			    + "y si quieres insertar una imagen, usas &lt;img&gt;. Cada etiqueta tiene una función específica y algunas se abren y cierran, "
			    + "como &lt;p&gt;Contenido&lt;/p&gt;, mientras que otras no se cierran, como &lt;br&gt; para saltos de línea. "
			    + "HTML trabaja junto con CSS y JavaScript: HTML estructura, CSS da estilo y JavaScript da interactividad. "
			    + "Aprender HTML es el primer paso para crear páginas web, ya que permite dar forma al contenido que verá el usuario."
			    + "</div></html>");

		
		// Agregamos el texto a la ventana
		ventanaCuestionarioHTML.add(texto);
		
		// Añadir color a las letras
		texto.setForeground(Color.WHITE);
		
		// Añadir configuracion del texto
		texto.setFont(new Font("Arial", Font.PLAIN, 14));
		
		// Posicionamos y damos tamaño al texto
		texto.setBounds(25, 50, 340, 400);
		
		// Botones para volver y siguiente
		JButton botonVolver = new JButton();
		JButton botonSiguiente = new JButton();
		
		// Configuracion boton volver
		ventanaCuestionarioHTML.add(botonVolver);
		botonVolver.setText("Volver");
		botonVolver.setBounds(10, 530, 100, 25);
		botonVolver.setBackground(Color.RED);
		botonVolver.setForeground(Color.WHITE);
		botonVolver.setFocusable(false);
		
		// Configuracion boton Siguiente
		ventanaCuestionarioHTML.add(botonSiguiente);
		botonSiguiente.setText("Siguente");
		botonSiguiente.setBounds(150, 425, 100, 25);
		botonSiguiente.setBackground(new Color(0x27AE60));
		botonSiguiente.setForeground(Color.WHITE);
		botonSiguiente.setFocusable(false);
		
		// Evento para volver
		botonVolver.addActionListener(e -> {
			ventanaCuestionarioHTML.dispose();
			PantallaSeleccionarNivel.mostrarPantallaSeleccionarNivel();
		});
		
		// Evento para ir al cuestionario
		botonSiguiente.addActionListener(e -> {
			ventanaCuestionarioHTML.dispose();
			PantallaCuestionarioHTML.mostrarCuestionarioHTML();
		});
		
		// Hacer visible a la pantalla
		ventanaCuestionarioHTML.setVisible(true);
	}
}
