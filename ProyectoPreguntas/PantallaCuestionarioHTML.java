package ProyectoPreguntas;

import java.awt.Color;
import java.awt.Font;

import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JRadioButton;

public class PantallaCuestionarioHTML {

    public static void main(String[] args) {
        mostrarCuestionarioHTML();
    }

    public static void mostrarCuestionarioHTML() {

        // Ventana principal
        JFrame ventanaCuestionarioHTML = new JFrame();
        ventanaCuestionarioHTML.setSize(400, 600);
        ventanaCuestionarioHTML.setLocationRelativeTo(null);
        ventanaCuestionarioHTML.setResizable(false);
        ventanaCuestionarioHTML.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventanaCuestionarioHTML.getContentPane().setBackground(new Color(255, 51, 51));
        ventanaCuestionarioHTML.setLayout(null);
        
        // titulo de la ventana
        ventanaCuestionarioHTML.setTitle("Pantalla de Cuestionario HTML");
        
        // Imagen de logo
     	ImageIcon imagenLogo = new ImageIcon("src\\ProyectoPreguntas\\img\\logo.png");
     	ventanaCuestionarioHTML.setIconImage(imagenLogo.getImage());

        // Titulo
        JLabel titulo = new JLabel("Contesta correctamente las preguntas");
        titulo.setBounds(25, 25, 350, 30);
        titulo.setFont(new Font("Arial", Font.PLAIN, 20));
        titulo.setForeground(Color.WHITE);
        ventanaCuestionarioHTML.add(titulo);

        // Pregunta 1 y su configuracion de la pregunta 1
        JLabel pregunta1 = new JLabel("1. ¿Qué es HTML?");
        pregunta1.setBounds(12, 75, 375, 30);
        pregunta1.setFont(new Font("Arial", Font.PLAIN, 15));
        pregunta1.setForeground(Color.WHITE);
        ventanaCuestionarioHTML.add(pregunta1);

        // Respuesta 1 y su configuracion
        JRadioButton botonPregunta1A = new JRadioButton("Un lenguaje de programación.");
        botonPregunta1A.setBounds(25, 105, 350, 25);
        botonPregunta1A.setBackground(new Color(255, 51, 51));
        botonPregunta1A.setFont(new Font("Arial", Font.PLAIN, 10));
        botonPregunta1A.setForeground(Color.WHITE);
        botonPregunta1A.setFocusable(false);
        ventanaCuestionarioHTML.add(botonPregunta1A);

        // Respuesta 2 y su configuracion
        JRadioButton botonPregunta1B = new JRadioButton("Un lenguaje de marcado para estructurar contenido web.");
        botonPregunta1B.setBounds(25, 130, 350, 25);
        botonPregunta1B.setBackground(new Color(255, 51, 51));
        botonPregunta1B.setFont(new Font("Arial", Font.PLAIN, 10));
        botonPregunta1B.setForeground(Color.WHITE);
        botonPregunta1B.setFocusable(false);
        ventanaCuestionarioHTML.add(botonPregunta1B);

        // Respuesta 3 y su configuracion
        JRadioButton botonPregunta1C = new JRadioButton("Un editor para escribir código.");
        botonPregunta1C.setBounds(25, 155, 350, 25);
        botonPregunta1C.setBackground(new Color(255, 51, 51));
        botonPregunta1C.setFont(new Font("Arial", Font.PLAIN, 10));
        botonPregunta1C.setForeground(Color.WHITE);
        botonPregunta1C.setFocusable(false);
        ventanaCuestionarioHTML.add(botonPregunta1C);

        // Agrupacion de las respuestas de la pregunta 1
        ButtonGroup grupoPregunta1 = new ButtonGroup();
        grupoPregunta1.add(botonPregunta1A);
        grupoPregunta1.add(botonPregunta1B);
        grupoPregunta1.add(botonPregunta1C);

        // Pregunata 2 y su configuracion
        JLabel pregunta2 = new JLabel("2. ¿Cuál etiqueta se usa para insertar una imagen?");
        pregunta2.setBounds(10, 185, 375, 30);
        pregunta2.setFont(new Font("Arial", Font.PLAIN, 15));
        pregunta2.setForeground(Color.WHITE);
        ventanaCuestionarioHTML.add(pregunta2);

        // Configuracion de la resuesta 1 de la pregunta 2
        JRadioButton botonPregunta2A = new JRadioButton("<img>");
        botonPregunta2A.setBounds(25, 215, 350, 25);
        botonPregunta2A.setBackground(new Color(255, 51, 51));
        botonPregunta2A.setFont(new Font("Arial", Font.PLAIN, 10));
        botonPregunta2A.setForeground(Color.WHITE);
        botonPregunta2A.setFocusable(false);
        ventanaCuestionarioHTML.add(botonPregunta2A);

        // Configuracion de la resuesta 2 de la pregunta 2
        JRadioButton botonPregunta2B = new JRadioButton("<p>");
        botonPregunta2B.setBounds(25, 240, 350, 25);
        botonPregunta2B.setBackground(new Color(255, 51, 51));
        botonPregunta2B.setFont(new Font("Arial", Font.PLAIN, 10));
        botonPregunta2B.setForeground(Color.WHITE);
        botonPregunta2B.setFocusable(false);
        ventanaCuestionarioHTML.add(botonPregunta2B);

        // Configuracion de la resuesta 3 de la pregunta 2
        JRadioButton botonPregunta2C = new JRadioButton("<a>");
        botonPregunta2C.setBounds(25, 265, 350, 25);
        botonPregunta2C.setBackground(new Color(255, 51, 51));
        botonPregunta2C.setFont(new Font("Arial", Font.PLAIN, 10));
        botonPregunta2C.setForeground(Color.WHITE);
        botonPregunta2C.setFocusable(false);
        ventanaCuestionarioHTML.add(botonPregunta2C);

        // Agrupacion de las respuestas para la pregunta 2
        ButtonGroup grupoPregunta2 = new ButtonGroup();
        grupoPregunta2.add(botonPregunta2A);
        grupoPregunta2.add(botonPregunta2B);
        grupoPregunta2.add(botonPregunta2C);

        // Pregunta 3
        JLabel pregunta3 = new JLabel("3. ¿Qué función cumple HTML en una página web?");
        pregunta3.setBounds(10, 295, 375, 30);
        pregunta3.setFont(new Font("Arial", Font.PLAIN, 15));
        pregunta3.setForeground(Color.WHITE);
        ventanaCuestionarioHTML.add(pregunta3);
        
        // Configuracion de la respuesta 1 de la pregunta 3
        JRadioButton botonPregunta3A = new JRadioButton("Estilizar los elementos con colores y formas.");
        botonPregunta3A.setBounds(25, 325, 350, 25);
        botonPregunta3A.setBackground(new Color(255, 51, 51));
        botonPregunta3A.setFont(new Font("Arial", Font.PLAIN, 10));
        botonPregunta3A.setForeground(Color.WHITE);
        botonPregunta3A.setFocusable(false);
        ventanaCuestionarioHTML.add(botonPregunta3A);

        // Configuracion de la respuesta 2 de la pregunta 3
        JRadioButton botonPregunta3B = new JRadioButton("Estructurar y organizar el contenido web.");
        botonPregunta3B.setBounds(25, 350, 350, 25);
        botonPregunta3B.setBackground(new Color(255, 51, 51));
        botonPregunta3B.setFont(new Font("Arial", Font.PLAIN, 10));
        botonPregunta3B.setForeground(Color.WHITE);
        botonPregunta3B.setFocusable(false);
        ventanaCuestionarioHTML.add(botonPregunta3B);

        // Configuracion de la respuesta 3 de la pregunta 3
        JRadioButton botonPregunta3C = new JRadioButton("Dar interactividad a la página.");
        botonPregunta3C.setBounds(25, 375, 350, 25);
        botonPregunta3C.setBackground(new Color(255, 51, 51));
        botonPregunta3C.setFont(new Font("Arial", Font.PLAIN, 10));
        botonPregunta3C.setForeground(Color.WHITE);
        botonPregunta3C.setFocusable(false);
        ventanaCuestionarioHTML.add(botonPregunta3C);

        // Agrupacion de las respuestas de la pregunta 3
        ButtonGroup grupoPregunta3 = new ButtonGroup();
        grupoPregunta3.add(botonPregunta3A);
        grupoPregunta3.add(botonPregunta3B);
        grupoPregunta3.add(botonPregunta3C);

        // Botón Volver
        JButton volver = new JButton("Volver");
        volver.setBounds(10, 525, 100, 25);
        volver.setFocusable(false);
        volver.setBackground(Color.RED);
        volver.setForeground(Color.WHITE);
        ventanaCuestionarioHTML.add(volver);

        // Botón Enviar
        JButton enviar = new JButton("Enviar");
        enviar.setBounds(135, 410, 100, 25);
        enviar.setFocusable(false);
        enviar.setBackground(new Color(0x27AE60));
        enviar.setForeground(Color.WHITE);
        ventanaCuestionarioHTML.add(enviar);

        // Evento para Volver
        volver.addActionListener(e -> {
            ventanaCuestionarioHTML.dispose();
            PantallaHTML.mostrarPantallaHTML();
        });

        // Evento para Enviar
        enviar.addActionListener(e -> {
            int puntuacion = 0;

            if (botonPregunta1B.isSelected()) {
                puntuacion++;
            }
            if (botonPregunta2A.isSelected()) {
                puntuacion++;
            }
            if (botonPregunta3B.isSelected()) {
                puntuacion++;
            }

            PantallaResultadoHTML.puntuacion = puntuacion;
            ventanaCuestionarioHTML.dispose();
            PantallaResultadoHTML.mostrarPantallaResultadoHTML();
        });

        ventanaCuestionarioHTML.setVisible(true);
    }

}
