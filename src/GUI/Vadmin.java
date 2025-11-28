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

public class Vadmin extends JFrame {

    public Vadmin() {
        setTitle("panel de administracion");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setResizable(false);

        // fondo principal
        JPanel fondo = new JPanel(new BorderLayout(20, 20));
        fondo.setBackground(Color.WHITE);
        fondo.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        // titulo
        JLabel titulo = new JLabel("Panel de administracion", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 26));
        titulo.setForeground(new Color(60, 60, 60));
        fondo.add(titulo, BorderLayout.NORTH);

        // panel de botones
        JPanel panelBotones = new JPanel(new GridLayout(5, 1, 15, 15));
        panelBotones.setBackground(Color.WHITE);

        JButton btnAgregar = crearBoton("Agregar producto", new Color(70, 130, 180));     // azul
        JButton btnModificar = crearBoton("Modificar producto", new Color(255, 193, 7));  // amarillo
        JButton btnEliminar = crearBoton("Eliminar producto", new Color(220, 53, 69));    // rojo
        JButton btnConsultar = crearBoton("Consultar catalogo", new Color(76, 175, 80));  // verde
        JButton btnSalir = crearBoton("Cerrar sesion", new Color(158, 158, 158));         // gris

        // eventos
        btnAgregar.addActionListener(e -> new Addp().setVisible(true));

        btnModificar.addActionListener(e -> {
            String codigo = JOptionPane.showInputDialog(this, "ingrese el codigo del producto a modificar:");
            if (codigo != null && !codigo.trim().isEmpty()) {
                new Modp(codigo.trim()).setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, "debe ingresar un codigo valido.");
            }
        });

        btnEliminar.addActionListener(e -> {
            String codigo = JOptionPane.showInputDialog(this, "ingrese el codigo del producto a eliminar:");
            if (codigo != null && !codigo.trim().isEmpty()) {
                int confirmar = JOptionPane.showConfirmDialog(this,
                        "¿seguro que deseas eliminar el producto con codigo " + codigo + "?",
                        "confirmar eliminacion", JOptionPane.YES_NO_OPTION);
                if (confirmar == JOptionPane.YES_OPTION) {
                    Delp.eliminar(codigo.trim());
                }
            } else {
                JOptionPane.showMessageDialog(this, "debe ingresar un codigo valido.");
            }
        });

        btnConsultar.addActionListener(e -> {
            JFrame ventanaCatalogo = new JFrame("catalogo de productos");
            ventanaCatalogo.setSize(950, 650);
            ventanaCatalogo.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            ventanaCatalogo.setLocationRelativeTo(this);
            ventanaCatalogo.add(new Catalogo());
            ventanaCatalogo.setVisible(true);
        });

        btnSalir.addActionListener(e -> dispose());

        // botones al panel
        panelBotones.add(btnAgregar);
        panelBotones.add(btnModificar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnConsultar);
        panelBotones.add(btnSalir);

        fondo.add(panelBotones, BorderLayout.CENTER);
        add(fondo);
    }

    // met botones
    private JButton crearBoton(String texto, Color colorBase) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("Segoe UI", Font.BOLD, 16));
        boton.setForeground(Color.WHITE);
        boton.setBackground(colorBase);
        boton.setFocusPainted(false);
        boton.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // hover
        boton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                boton.setBackground(colorBase.darker());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                boton.setBackground(colorBase);
            }
        });
        return boton;
    }
}
