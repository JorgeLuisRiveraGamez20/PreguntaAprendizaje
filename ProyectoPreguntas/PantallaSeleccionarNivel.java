package ProyectoPreguntas;

import java.awt.Color;
import java.awt.Font;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class PantallaSeleccionarNivel {
	
	public static void main(String[] args) {
		mostrarPantallaSeleccionarNivel(); 
    }

    // Método que muestra esta pantalla
    public static void mostrarPantallaSeleccionarNivel() {

        // Libreria para la ventana
        JFrame ventanaNivel = new JFrame();
        
        // Imagen de logo
     	ImageIcon imagenLogo = new ImageIcon("src\\ProyectoPreguntas\\img\\logo.png");
     	ventanaNivel.setIconImage(imagenLogo.getImage());
        
        // Terminar de ejecutar al cerrar la aplicacion
        ventanaNivel.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        // Tamaño de la pantalla
        ventanaNivel.setSize(400, 600);
        
        // Titulo de la pantalla
        ventanaNivel.setTitle("Pantalla de Seleccionar Lenguage");
        
        // Evitar que el usuario modifique el tamaño de la pantalla
        ventanaNivel.setResizable(false);
        
        // Color de fondo 
        ventanaNivel.getContentPane().setBackground(new Color(0x2C3E50));
        
        // Ventana en medio de la pantalla
        ventanaNivel.setLocationRelativeTo(null);
        
        // Para que funcione el posicionamiento
        ventanaNivel.setLayout(null);

        // Libreria para el texto
        JLabel titulo = new JLabel();
        
        // Agregar texto de titulo seleccionar nivel
        titulo.setText("Seleccionar Lenguaje");
        
        // Añadir el texto a la pantalla
        ventanaNivel.add(titulo);
        
        // Agregar color a las letras
        titulo.setForeground(Color.WHITE);
        
        // Posicionar el texto
        titulo.setBounds(95, 50, 400, 30);
        
        // Cambiar tamaño de la letra y fuente
        titulo.setFont(new Font("Sans Serif", Font.PLAIN, 20));
        
        // Libreria para botones
        JButton botonHTML = new JButton();
        JButton botonCSS = new JButton();
        JButton botonJavascript = new JButton();
        JButton botonRegresar = new JButton();
        
        // Boton de HTML
        botonHTML.setText("Lenguaje de Marcado (HTML)");
        ventanaNivel.add(botonHTML);
        botonHTML.setBounds(90, 100, 200, 25);
        botonHTML.setBackground(new Color(255, 51, 51));
        botonHTML.setForeground(Color.WHITE);
        botonHTML.setFocusable(false);
        
        // Boton de CSS
        botonCSS.setText("Lenguaje de Cascada (CSS)");
        ventanaNivel.add(botonCSS);
        botonCSS.setBounds(90, 150, 200, 25);
        botonCSS.setBackground(new Color(51, 153, 255));
        botonCSS.setForeground(Color.WHITE);
        botonCSS.setFocusable(false);
        
        // Boton de Javascript
        botonJavascript.setText("Javascript");
        ventanaNivel.add(botonJavascript);
        botonJavascript.setBounds(90, 200, 200, 25);
        botonJavascript.setBackground(new Color(255, 204, 0));
        botonJavascript.setForeground(Color.WHITE);
        botonJavascript.setFocusable(false);
        
        // Boton de regresar
        botonRegresar.setText("Volver");
        ventanaNivel.add(botonRegresar);
        botonRegresar.setBounds(10, 525, 75, 25);
        botonRegresar.setBackground(new Color(0xE74C3C));
        botonRegresar.setForeground(Color.WHITE);
        botonRegresar.setFocusable(false);
        
        // Evento para volver a la pantalla principal
        botonRegresar.addActionListener(e -> {
        	ventanaNivel.dispose();
        	PantallaPrincipal.mostrarPantallaPrincipal();
        });
        
        // Evento para ir a html
        botonHTML.addActionListener(e -> {
        	ventanaNivel.dispose();
        	PantallaHTML.mostrarPantallaHTML();
        });

        // Evento para ir a css
        botonCSS.addActionListener(e -> {
        	ventanaNivel.dispose();
        	PantallaCSS.mostrarPantallaCSS();
        });
        
        botonJavascript.addActionListener(e -> {
        	ventanaNivel.dispose();
        	PantallaJavascript.mostrarPantallaJavascript();
        });
        
        // Mostrar la ventana
        ventanaNivel.setVisible(true);
    }
}
