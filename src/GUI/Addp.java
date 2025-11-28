/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GUI;
import CONTROL.ControlProductos;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;

/**
 *
 * @author soyfe
 */




public class Addp extends JFrame {

   
    private JTextField txtCodigo, txtNombre, txtMarca, txtPrecio;
    private JTextArea txtCaracteristicas;
    private JComboBox<String> cbCategoria, cbSubcategoria, cbTalla, cbGenero;
    private JCheckBox chkOferta;
    private JLabel lblImagenSeleccionada;

    private JLabel lblPreviewImagen;
    private File imagenSeleccionada;

    public Addp() {
        setTitle("Agregar Producto");
        setSize(720, 540);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

       
        JPanel cont = new JPanel(new BorderLayout(10, 10));
        cont.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        cont.setBackground(Color.WHITE);
        add(cont);

        JPanel panelCampos = new JPanel(new GridBagLayout());
        panelCampos.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 8, 6, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        
        txtCodigo = new JTextField();
        txtNombre = new JTextField();
        txtMarca = new JTextField();
        txtPrecio = new JTextField();

        txtCaracteristicas = new JTextArea(4, 20);
        txtCaracteristicas.setLineWrap(true);
        txtCaracteristicas.setWrapStyleWord(true);

        cbCategoria = new JComboBox<>(new String[]{"Ropa", "Calzado", "Belleza", "Hogar y accesorios", "Accesorios"});
        cbSubcategoria = new JComboBox<>(new String[]{"Dama", "Caballero", "Infantil"});
        cbTalla = new JComboBox<>(); // se llenará dinámicamente
        cbGenero = new JComboBox<>(new String[]{"Hombre", "Mujer", "Niño", "Niña"});

        chkOferta = new JCheckBox("¿Producto en oferta?");
        JButton btnSeleccionarImagen = new JButton("Seleccionar imagen");
        lblImagenSeleccionada = new JLabel("Ninguna imagen seleccionada");

        lblPreviewImagen = new JLabel("Sin imagen", SwingConstants.CENTER);
        lblPreviewImagen.setPreferredSize(new Dimension(200, 200));
        lblPreviewImagen.setBorder(BorderFactory.createLineBorder(Color.GRAY));

        JButton btnGuardar = new JButton("Guardar producto");
        btnGuardar.setBackground(new Color(33, 150, 243));
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.setFocusPainted(false);

       
        txtCodigo.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                if (!Character.isDigit(c)) {
                    e.consume();
                    Toolkit.getDefaultToolkit().beep();
                    return;
                }
                if (txtCodigo.getText().length() >= 3) {
                    e.consume();
                    Toolkit.getDefaultToolkit().beep();
                    JOptionPane.showMessageDialog(Addp.this,
                            "Sólo se permiten 3 dígitos en el código",
                            "Límite alcanzado", JOptionPane.WARNING_MESSAGE);
                }
            }
        });

       //precio
        txtPrecio.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                if (!Character.isDigit(c) && c != '.') {
                    e.consume();
                    Toolkit.getDefaultToolkit().beep();
                    return;
                }
                if (c == '.' && txtPrecio.getText().contains(".")) {
                    e.consume();
                    Toolkit.getDefaultToolkit().beep();
                }
            }
        });

        
        cbCategoria.addActionListener(e -> actualizarTallasSegunCategoria());
        // inicializa tallas con estado correcto
        actualizarTallasSegunCategoria();

       
        int y = 0;
        gbc.gridx = 0; gbc.gridy = y; panelCampos.add(new JLabel("Código:"), gbc);
        gbc.gridx = 1; panelCampos.add(txtCodigo, gbc);

        y++;
        gbc.gridx = 0; gbc.gridy = y; panelCampos.add(new JLabel("Categoría:"), gbc);
        gbc.gridx = 1; panelCampos.add(cbCategoria, gbc);

        y++;
        gbc.gridx = 0; gbc.gridy = y; panelCampos.add(new JLabel("Subcategoría:"), gbc);
        gbc.gridx = 1; panelCampos.add(cbSubcategoria, gbc);

        y++;
        gbc.gridx = 0; gbc.gridy = y; panelCampos.add(new JLabel("Nombre:"), gbc);
        gbc.gridx = 1; panelCampos.add(txtNombre, gbc);

        y++;
        gbc.gridx = 0; gbc.gridy = y; panelCampos.add(new JLabel("Marca:"), gbc);
        gbc.gridx = 1; panelCampos.add(txtMarca, gbc);

        y++;
        gbc.gridx = 0; gbc.gridy = y; panelCampos.add(new JLabel("Talla:"), gbc);
        gbc.gridx = 1; panelCampos.add(cbTalla, gbc);

        y++;
        gbc.gridx = 0; gbc.gridy = y; panelCampos.add(new JLabel("Género:"), gbc);
        gbc.gridx = 1; panelCampos.add(cbGenero, gbc);

        y++;
        gbc.gridx = 0; gbc.gridy = y; panelCampos.add(new JLabel("Precio:"), gbc);
        gbc.gridx = 1; panelCampos.add(txtPrecio, gbc);

        y++;
        gbc.gridx = 0; gbc.gridy = y; panelCampos.add(new JLabel("Imagen:"), gbc);
        gbc.gridx = 1; panelCampos.add(btnSeleccionarImagen, gbc);

        y++;
        gbc.gridx = 0; gbc.gridy = y; panelCampos.add(new JLabel("Archivo imagen:"), gbc);
        gbc.gridx = 1; panelCampos.add(lblImagenSeleccionada, gbc);

        y++;
        gbc.gridx = 0; gbc.gridy = y; panelCampos.add(new JLabel("Oferta (SI/NO):"), gbc);
        gbc.gridx = 1; panelCampos.add(chkOferta, gbc);

        y++;
        gbc.gridx = 0; gbc.gridy = y; panelCampos.add(new JLabel("Características:"), gbc);
        gbc.gridx = 1;
        JScrollPane sc = new JScrollPane(txtCaracteristicas);
        sc.setPreferredSize(new Dimension(250, 80));
        panelCampos.add(sc, gbc);

        // botón guardar separado (alineado)
        JPanel pnlBot = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        pnlBot.setBackground(Color.WHITE);
        pnlBot.add(btnGuardar);

        // area preview a la derecha
        JPanel panelDerecha = new JPanel();
        panelDerecha.setBackground(Color.WHITE);
        panelDerecha.setLayout(new BorderLayout(10, 10));
        panelDerecha.add(lblPreviewImagen, BorderLayout.NORTH);

        // agregar paneles al contenedor principal
        cont.add(panelCampos, BorderLayout.CENTER);
        cont.add(panelDerecha, BorderLayout.EAST);
        cont.add(pnlBot, BorderLayout.SOUTH);

        // -------------------- acciones botones --------------------

        btnSeleccionarImagen.addActionListener(ev -> {
            JFileChooser chooser = new JFileChooser();
            chooser.setDialogTitle("Seleccionar imagen del producto");
            chooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
            int res = chooser.showOpenDialog(Addp.this);
            if (res == JFileChooser.APPROVE_OPTION) {
                imagenSeleccionada = chooser.getSelectedFile();
                lblImagenSeleccionada.setText(imagenSeleccionada.getName());

                // mostrar preview redimensionada
                ImageIcon icon = new ImageIcon(imagenSeleccionada.getAbsolutePath());
                Image img = icon.getImage().getScaledInstance(
                        lblPreviewImagen.getWidth(),
                        lblPreviewImagen.getHeight(),
                        Image.SCALE_SMOOTH);
                lblPreviewImagen.setIcon(new ImageIcon(img));
                lblPreviewImagen.setText(null);
            }
        });

        btnGuardar.addActionListener(ev -> guardarProducto());
    }

    // método que llena cbTalla según categoría seleccionada
    private void actualizarTallasSegunCategoria() {
        String cat = (String) cbCategoria.getSelectedItem();

        cbTalla.removeAllItems();

        if ("Ropa".equalsIgnoreCase(cat)) {
            cbTalla.setEnabled(true);
            cbTalla.addItem("CH");
            cbTalla.addItem("M");
            cbTalla.addItem("G");

        } else if ("Calzado".equalsIgnoreCase(cat)) {
            cbTalla.setEnabled(true);
            for (int t = 17; t <= 30; t++) {
                cbTalla.addItem(String.valueOf(t));
            }

        } else { // Hogar, Belleza, Accesorios
            cbTalla.setEnabled(false);
            cbTalla.addItem("N/A");
        }
    }

    private void guardarProducto() {
        String codigo = txtCodigo.getText().trim();
        String categoria = (String) cbCategoria.getSelectedItem();
        String subcategoria = (String) cbSubcategoria.getSelectedItem();
        String nombre = txtNombre.getText().trim();
        String marca = txtMarca.getText().trim();
        String talla = cbTalla.isEnabled() ? (String) cbTalla.getSelectedItem() : "N/A";
        String genero = (String) cbGenero.getSelectedItem();
        String precioTxt = txtPrecio.getText().trim();
        String caracteristicas = txtCaracteristicas.getText().trim();
        String ofertaStr = chkOferta.isSelected() ? "SI" : "NO";

        // validaciones
        if (!ControlProductos.esCodigoValido(codigo)) {
            JOptionPane.showMessageDialog(this, "El código debe tener 3 dígitos numéricos", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (ControlProductos.existeCodigo(codigo)) {
            JOptionPane.showMessageDialog(this, "Ese código ya existe", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (nombre.isEmpty() || marca.isEmpty() || precioTxt.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Completa nombre, marca y precio", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        double precio;
        try {
            precio = Double.parseDouble(precioTxt);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Precio no válido", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        
        String nombreImagen = "sin_imagen.png";
        if (imagenSeleccionada != null) {
             setBackground(Color.PINK);
            String copiado = ControlProductos.copiarImagenAlProyecto(imagenSeleccionada);
            if (copiado != null) nombreImagen = copiado;
            else {
                JOptionPane.showMessageDialog(this, "No se pudo copiar la imagen; se usará imagen por defecto", "Aviso", JOptionPane.WARNING_MESSAGE);
            }
        }

       
        String linea = String.join(";", new String[]{
                codigo, categoria, subcategoria, nombre, marca,
                talla, genero, String.valueOf(precio),
                nombreImagen, ofertaStr, caracteristicas.replace("\n", " ")
        });

        boolean ok = ControlProductos.guardarLineaProducto(linea);
        if (ok) {
            JOptionPane.showMessageDialog(this, "Producto guardado correctamente");
            limpiarCampos();
        } else {
            JOptionPane.showMessageDialog(this, "Error al guardar producto", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limpiarCampos() {
        txtCodigo.setText("");
        txtNombre.setText("");
        txtMarca.setText("");
        txtPrecio.setText("");
        txtCaracteristicas.setText("");
        cbCategoria.setSelectedIndex(0);
        cbSubcategoria.setSelectedIndex(0);
        actualizarTallasSegunCategoria();
        cbGenero.setSelectedIndex(0);
        chkOferta.setSelected(false);
        lblImagenSeleccionada.setText("Ninguna imagen seleccionada");
        imagenSeleccionada = null;
        lblPreviewImagen.setIcon(null);
        lblPreviewImagen.setText("Sin imagen");
    }

  /*
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Addp().setVisible(true));*/
    }

