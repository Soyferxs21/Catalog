/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GUI;
import javax.swing.*;
import java.awt.*;
/**
 *
 * @author soyfe
 */



public class Principal extends JFrame {

    public Principal() {
       
        setTitle("Catálogo de Productos");
        setSize(800, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

       
        JPanel fondo = new JPanel(new BorderLayout(20, 20));
        fondo.setBackground(Color.cyan);
        fondo.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        
        JLabel titulo = new JLabel("CATÁLOGO DE PRODUCTOS", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 30));
        titulo.setForeground(new Color(150, 60, 150));
        fondo.add(titulo, BorderLayout.NORTH);

        // panel tarjetita
        JPanel panelTarjetas = new JPanel(new GridLayout(1, 2, 30, 0));
        panelTarjetas.setBackground(Color.cyan);

        // tarjeta cat
        JPanel cardCatalogo = crearTarjeta(
                "Ver Catálogo",
                "Explora todos los productos disponibles con sus precios, ofertas y categorías.",
                new Color(255, 182, 193),  // rosa pastel
                "catalogo"
        );

        // tarjeta admin
        JPanel cardAdmin = crearTarjeta(
                "Administrador",
                "Accede para agregar, modificar o eliminar productos del catálogo.",
                new Color(186, 85, 211),   // morado pastel
                "admin"
        );

        panelTarjetas.add(cardCatalogo);
        panelTarjetas.add(cardAdmin);

        fondo.add(panelTarjetas, BorderLayout.CENTER);
        add(fondo);
    }

    // metodo tarjetta
    private JPanel crearTarjeta(String titulo, String descripcion, Color color, String tipo) {
        JPanel tarjeta = new JPanel(new BorderLayout(15, 15));
        tarjeta.setBackground(Color.WHITE);
        tarjeta.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(color, 2, true),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        // titulo
        JLabel lblTitulo = new JLabel(titulo, SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblTitulo.setForeground(color);

        // descripcion
        JLabel lblDescripcion = new JLabel("<html><div style='text-align:center;'>" 
                + descripcion + "</div></html>", SwingConstants.CENTER);
        lblDescripcion.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblDescripcion.setForeground(new Color(90, 90, 90));

        // boton
        JButton boton = new JButton("Entrar");
        boton.setBackground(color);
        boton.setForeground(Color.WHITE);
        boton.setFont(new Font("Segoe UI", Font.BOLD, 16));
        boton.setFocusPainted(false);
        boton.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        boton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

       
        boton.addActionListener(e -> {
            if (tipo.equals("catalogo")) {
                JFrame ventanaCatalogo = new JFrame("Catálogo de Productos");
                ventanaCatalogo.setSize(950, 650);
                ventanaCatalogo.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                ventanaCatalogo.setLocationRelativeTo(null);
                ventanaCatalogo.add(new Catalogo());
                ventanaCatalogo.setVisible(true);
            } else {
                String usuario = JOptionPane.showInputDialog(this, "Usuario:");
                String pass = JOptionPane.showInputDialog(this, "Contraseña:");

                if ("FER".equalsIgnoreCase(usuario) && "2103".equals(pass)) {
                    JOptionPane.showMessageDialog(this, "Bienvenida ADMIN");
                    new Vadmin().setVisible(true);
                } else 
                   if ("Gael".equalsIgnoreCase(usuario) && "2103".equals(pass)) {
                    JOptionPane.showMessageDialog(this, "Bienvenido ADMIN");
                    new Vadmin().setVisible(true);
                } else
                      if ("Miguel".equalsIgnoreCase(usuario) && "2103".equals(pass)) {
                    JOptionPane.showMessageDialog(this, "Bienvenido ADMIN");
                    new Vadmin().setVisible(true);
                } else
                         if ("Luis".equalsIgnoreCase(usuario) && "2103".equals(pass)) {
                    JOptionPane.showMessageDialog(this, "Bienvenido ADMIN");
                    new Vadmin().setVisible(true);
                } else{
                    JOptionPane.showMessageDialog(this, "Acceso denegado");
                }
            }
        });

        //componentes de la tarjetita
        tarjeta.add(lblTitulo, BorderLayout.NORTH);
         

        tarjeta.add(lblDescripcion, BorderLayout.CENTER);
        tarjeta.add(boton, BorderLayout.SOUTH);

        return tarjeta;
    }
   /*
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Principal().setVisible(true));
    }*/
}