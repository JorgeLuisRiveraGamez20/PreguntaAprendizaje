package ProyectoPreguntas;

import java.awt.Color;
import java.awt.Font;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class PantallaCSS {
	
	public static void main(String[] args) {
		mostrarPantallaCSS(); 
    }

	// Método para mostrar esta pantalla
	public static void mostrarPantallaCSS() {
		
		// Libreria para la ventana
		JFrame ventanaCSS = new JFrame();
		
		// titulo de la ventana
     	ventanaCSS.setTitle("Pantalla de CSS");
		
		// Imagen de logo
		ImageIcon imagenLogo = new ImageIcon("src\\ProyectoPreguntas\\img\\logo.png");
		ventanaCSS.setIconImage(imagenLogo.getImage());
		
		// Tamaño de la pantalla
		ventanaCSS.setSize(400, 600);
		
		// Color de fondo de la pantalla
		ventanaCSS.getContentPane().setBackground(new Color(0x264de4)); 
		
		// Pantalla centrada
		ventanaCSS.setLocationRelativeTo(null);
		
		// Evitar que la pantalla modifique su tamaño
		ventanaCSS.setResizable(false);
		
		// Cerrar programa al cerrar pantalla
		ventanaCSS.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		// Libreria para poner el titulo
		JLabel titulo = new JLabel();
		
		// Agregar el label a la ventana
		ventanaCSS.add(titulo);
		
		// Agregar texto al label
		titulo.setText("Lenguage de Cascada (CSS)");
		
		// Habilitar layout
		ventanaCSS.setLayout(null);
		
		// Posicionar el titutlo
		titulo.setBounds(60, 50, 400, 30);
		
		// Estilo al titulo
		titulo.setFont(new Font("Arial", Font.PLAIN, 20));
		
		// Color de la letra
		titulo.setForeground(Color.WHITE);
		
		// Libreria para agregar la informacion
		JLabel texto = new JLabel();
		
		// Añadir el texto
		texto.setText("<html><div style='text-align: center;'>"
			    + "CSS (Cascading Style Sheets) es un lenguaje utilizado para definir la presentación y el estilo de las páginas web. "
			    + "Mientras que HTML estructura el contenido, CSS se encarga de cómo se ve ese contenido: colores, fuentes, márgenes, posiciones y más. "
			    + "Con CSS puedes hacer que una página web se vea atractiva y moderna. Por ejemplo, puedes cambiar el color de fondo con "
			    + "&lt;style&gt;body { background-color: blue; }&lt;/style&gt;, "
			    + "o dar estilos a los textos con propiedades como color, font-size y text-align. "
			    + "CSS puede escribirse en línea, en la misma etiqueta HTML, en la cabecera del documento, o en un archivo externo con extensión .css. "
			    + "Aprender CSS es esencial para personalizar el diseño de tus páginas web y darles una apariencia profesional y atractiva."
			    + "</div></html>");

		
		// Agregamos el texto a la ventana
		ventanaCSS.add(texto);
		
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
		ventanaCSS.add(botonVolver);
		botonVolver.setText("Volver");
		botonVolver.setBounds(10, 530, 100, 25);
		botonVolver.setBackground(Color.RED);
		botonVolver.setForeground(Color.WHITE);
		botonVolver.setFocusable(false);
		
		// Configuracion boton Siguiente
		ventanaCSS.add(botonSiguiente);
		botonSiguiente.setText("Siguente");
		botonSiguiente.setBounds(150, 420, 100, 25);
		botonSiguiente.setBackground(new Color(0x27AE60));
		botonSiguiente.setForeground(Color.WHITE);
		botonSiguiente.setFocusable(false);
		
		// Evento para volver
		botonVolver.addActionListener(e -> {
			ventanaCSS.dispose();
			PantallaSeleccionarNivel.mostrarPantallaSeleccionarNivel();
		});
		
		// Evento para ir al cuestionario
		botonSiguiente.addActionListener(e -> {
			ventanaCSS.dispose();
			PantallaCuestionarioCSS.mostrarCuestionarioCSS();
		});
		
		// Hacer visible a la pantalla
		ventanaCSS.setVisible(true);
	}
}
