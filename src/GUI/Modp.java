/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

/**
 *
 * @author soyfe
 */




public class Modp extends JFrame {

    private JTextField txtCodigo, txtNombre, txtMarca, txtPrecio;
    private JTextArea txtCaracteristicas;
    private JComboBox<String> cbCategoria, cbSubcategoria, cbTalla, cbGenero, cbOferta;

    private JLabel lblImagen;
    private String rutaImagen = "";

    private String codigoOriginal;

    private String[][] productos = new String[500][11];
    private int contador = 0;

    public Modp(String codigo) {

        this.codigoOriginal = codigo;

        setTitle("Modificar producto");
        setSize(600, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);

        // Código
        JLabel l1 = new JLabel("Código:");
        l1.setBounds(30, 20, 150, 30);
        panel.add(l1);

        txtCodigo = new JTextField();
        txtCodigo.setBounds(180, 20, 150, 30);
        panel.add(txtCodigo);

        // Validación código 3 dígitos
        txtCodigo.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                if (!Character.isDigit(e.getKeyChar())) e.consume();
                if (txtCodigo.getText().length() >= 3) {
                    e.consume();
                    JOptionPane.showMessageDialog(null,
                            "El código solo puede tener 3 dígitos.");
                }
            }
        });

        // Cat
        JLabel l2 = new JLabel("Categoría:");
        l2.setBounds(30, 70, 150, 30);
        panel.add(l2);

        cbCategoria = new JComboBox<>(new String[]{"Ropa", "Calzado", "Belleza", "Hogar y accesorios"});
        cbCategoria.setBounds(180, 70, 200, 30);
        panel.add(cbCategoria);

        // Subcat
        JLabel l3 = new JLabel("Subcategoría:");
        l3.setBounds(30, 120, 150, 30);
        panel.add(l3);

        cbSubcategoria = new JComboBox<>(new String[]{"Dama", "Caballero", "Infantil"});
        cbSubcategoria.setBounds(180, 120, 200, 30);
        panel.add(cbSubcategoria);

        // Nombre
        JLabel l4 = new JLabel("Nombre:");
        l4.setBounds(30, 170, 150, 30);
        panel.add(l4);

        txtNombre = new JTextField();
        txtNombre.setBounds(180, 170, 200, 30);
        panel.add(txtNombre);

        // Marca
        JLabel l5 = new JLabel("Marca:");
        l5.setBounds(30, 220, 150, 30);
        panel.add(l5);

        txtMarca = new JTextField();
        txtMarca.setBounds(180, 220, 200, 30);
        panel.add(txtMarca);

        // Talla
        JLabel l6 = new JLabel("Talla:");
        l6.setBounds(30, 270, 150, 30);
        panel.add(l6);

        cbTalla = new JComboBox<>();
        cbTalla.setBounds(180, 270, 200, 30);
        panel.add(cbTalla);

        // Genero
        JLabel l7 = new JLabel("Género:");
        l7.setBounds(30, 320, 150, 30);
        panel.add(l7);

        cbGenero = new JComboBox<>(new String[]{"Hombre", "Mujer", "Niño", "Niña"});
        cbGenero.setBounds(180, 320, 200, 30);
        panel.add(cbGenero);

        // Precio
        JLabel l8 = new JLabel("Precio:");
        l8.setBounds(30, 370, 150, 30);
        panel.add(l8);

        txtPrecio = new JTextField();
        txtPrecio.setBounds(180, 370, 150, 30);
        panel.add(txtPrecio);


        txtPrecio.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                if (!Character.isDigit(e.getKeyChar())) e.consume();
            }
        });

        // Oferta
        JLabel l9 = new JLabel("Oferta:");
        l9.setBounds(30, 420, 150, 30);
        panel.add(l9);

        cbOferta = new JComboBox<>(new String[]{"SI", "NO"});
        cbOferta.setBounds(180, 420, 150, 30);
        panel.add(cbOferta);

        // Carac
        JLabel l10 = new JLabel("Características:");
        l10.setBounds(30, 470, 150, 30);
        panel.add(l10);

        txtCaracteristicas = new JTextArea();
        JScrollPane sp = new JScrollPane(txtCaracteristicas);
        sp.setBounds(180, 470, 250, 60);
        panel.add(sp);

        // Imagen
        lblImagen = new JLabel();
        lblImagen.setBounds(420, 40, 150, 150);
        lblImagen.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        panel.add(lblImagen);

        JButton btnImg = new JButton("Cargar imagen");
        btnImg.setBounds(420, 200, 150, 30);
        panel.add(btnImg);

        btnImg.addActionListener(e -> cargarImagen());

       
        cbCategoria.addActionListener(e -> actualizarTallas());

        // Botón guardar
        JButton btnGuardar = new JButton("Guardar Cambios");
        btnGuardar.setBounds(150, 560, 160, 40);
        btnGuardar.setBackground(new Color(76, 175, 80));
        btnGuardar.setForeground(Color.WHITE);
        panel.add(btnGuardar);

        btnGuardar.addActionListener(e -> guardarCambios());

        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setBounds(330, 560, 120, 40);
        panel.add(btnCancelar);

        btnCancelar.addActionListener(e -> dispose());

        add(panel);

        cargarProducto();
    }

    
    private void cargarImagen() {
        JFileChooser fc = new JFileChooser();
        int op = fc.showOpenDialog(this);
        if (op == JFileChooser.APPROVE_OPTION) {
            rutaImagen = fc.getSelectedFile().getAbsolutePath();

            ImageIcon icon = new ImageIcon(rutaImagen);
            Image img = icon.getImage().getScaledInstance(lblImagen.getWidth(), lblImagen.getHeight(), Image.SCALE_SMOOTH);
            lblImagen.setIcon(new ImageIcon(img));
        }
    }

   
    private void actualizarTallas() {
        cbTalla.removeAllItems();

        String cat = (String) cbCategoria.getSelectedItem();

        if (cat.equals("Ropa")) {
            cbTalla.addItem("CH");
            cbTalla.addItem("M");
            cbTalla.addItem("G");
        } else if (cat.equals("Calzado")) {
            for (int i = 17; i <= 28; i++) cbTalla.addItem(String.valueOf(i));
        } else {
            cbTalla.addItem("N/A");
        }
    }

       private void cargarProducto() {

        File archivo = new File(System.getProperty("user.dir") + "/src/ARCHIVOS/productos.txt");

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {

            String linea;
            boolean encontrado = false;

            while ((linea = br.readLine()) != null) {

                String[] datos = linea.split(";");
                productos[contador] = datos;
                contador++;

                if (datos[0].equals(codigoOriginal)) {

                    txtCodigo.setText(datos[0]);
                    cbCategoria.setSelectedItem(datos[1]);
                    cbSubcategoria.setSelectedItem(datos[2]);
                    txtNombre.setText(datos[3]);
                    txtMarca.setText(datos[4]);
                    rutaImagen = datos[8];

                    actualizarTallas();
                    cbTalla.setSelectedItem(datos[5]);

                    cbGenero.setSelectedItem(datos[6]);
                    txtPrecio.setText(datos[7]);
                    cbOferta.setSelectedItem(datos[9]);
                    txtCaracteristicas.setText(datos[10]);

                    try {
                        ImageIcon icon = new ImageIcon(rutaImagen);
                        Image img = icon.getImage().getScaledInstance(lblImagen.getWidth(), lblImagen.getHeight(), Image.SCALE_SMOOTH);
                        lblImagen.setIcon(new ImageIcon(img));
                    } catch (Exception ex) {
                        lblImagen.setText("Sin imagen");
                    }

                    encontrado = true;
                }
            }

            if (!encontrado) {
                JOptionPane.showMessageDialog(this, "Producto no encontrado.");
                dispose();
            }

        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error al leer archivo.");
        }
    }

   
    private void guardarCambios() {

        File archivo = new File(System.getProperty("user.dir") + "/src/ARCHIVOS/productos.txt");

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(archivo))) {

            for (int i = 0; i < contador; i++) {

                if (productos[i][0].equals(codigoOriginal)) {

                    productos[i] = new String[]{
                            txtCodigo.getText(),
                            (String) cbCategoria.getSelectedItem(),
                            (String) cbSubcategoria.getSelectedItem(),
                            txtNombre.getText(),
                            txtMarca.getText(),
                            (String) cbTalla.getSelectedItem(),
                            (String) cbGenero.getSelectedItem(),
                            txtPrecio.getText(),
                            rutaImagen,
                            (String) cbOferta.getSelectedItem(),
                            txtCaracteristicas.getText()
                    };
                }

                bw.write(String.join(";", productos[i]));
                bw.newLine();
            }

            JOptionPane.showMessageDialog(this, "Producto actualizado correctamente.");
            dispose();

        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error al guardar cambios.");
        }
    }
}
