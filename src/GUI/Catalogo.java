/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GUI;
import CONTROL.Producto;


import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

/**
 *
 * @author soyfe
 */



public class Catalogo extends JPanel {

    private final JPanel panelProductos;
    private JPanel panelCategorias;
    private JPanel panelSubcategorias;

    // ARREGLO DE PRODUCTOS
    private final Producto[] productos = new Producto[500];
    private int totalProductos = 0;

    // Ruta donde están las img
    private final String RUTA_IMAGENES = "src/ARCHIVOS/img/";

    private String categoriaActual = "Ropa";
    private String subcategoriaActual = "Dama";

  //constructor
    public Catalogo() {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        cargarProductos();          // Cargar productos.txt
        crearPanelCategorias();     // Botones de categoría
        crearPanelSubcategorias();  // Botones de subcategoría + PDF

        panelProductos = new JPanel(new GridLayout(0, 3, 20, 20));
        panelProductos.setBackground(Color.WHITE);

        JScrollPane scroll = new JScrollPane(panelProductos);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        add(scroll, BorderLayout.CENTER);

        mostrarProductos(categoriaActual, subcategoriaActual);
    }

   //panel cat
    private void crearPanelCategorias() {
        panelCategorias = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        panelCategorias.setBackground(new Color(255, 200, 200));

        String[] categorias = {"Ropa", "Calzado", "Belleza", "Hogar", "Accesorios"};

        for (String cat : categorias) {
            JButton b = new JButton(cat);
            b.setFocusPainted(false);
            b.setBackground(new Color(255, 230, 230));
            b.addActionListener(e -> {
                categoriaActual = cat;
                mostrarProductos(categoriaActual, subcategoriaActual);
            });
            panelCategorias.add(b);
        }

        add(panelCategorias, BorderLayout.NORTH);
    }

    //panel bajo
    private void crearPanelSubcategorias() {
        panelSubcategorias = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        panelSubcategorias.setBackground(new Color(255, 220, 220));

        String[] sub = {"Dama", "Caballero", "Infantil"};
        for (String s : sub) {
            JButton b2 = new JButton(s);
            b2.setFocusPainted(false);
            b2.setBackground(new Color(255, 240, 240));
            b2.addActionListener(e -> {
                subcategoriaActual = s;
                mostrarProductos(categoriaActual, subcategoriaActual);
            });
            panelSubcategorias.add(b2);
        }

        //boton pdf
        JButton btnPDF = new JButton("Generar PDF");
        btnPDF.setBackground(new Color(51-204-255));
        btnPDF.addActionListener(e -> {
            GeneradorPDF.generarCatalogoPDF(productos, totalProductos);
            JOptionPane.showMessageDialog(this, "PDF generado correctamente.");
        });

        panelSubcategorias.add(btnPDF);

        add(panelSubcategorias, BorderLayout.SOUTH);
    }

   
    // carga txt al arreglo

    private void cargarProductos() {
        File f = new File("src/ARCHIVOS/productos.txt");

        if (!f.exists()) {
            System.out.println("No se encontró productos.txt");
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String linea;

            while ((linea = br.readLine()) != null) {
                linea = linea.trim();
                if (linea.isEmpty()) continue;

                String[] d = linea.split(";", 11);

                if (d.length == 11) {
                    
                    productos[totalProductos++] = new Producto(
    d[0].trim(), d[1].trim(), d[2].trim(), d[3].trim(), 
    d[4].trim(), d[5].trim(), d[6].trim(), d[7].trim(), 
    d[8].trim(), d[9].trim(), d[10].trim()
);
                  
                }
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Error leyendo productos.txt: " + ex.getMessage());
        }
    }

    private void mostrarProductos(String cat, String sub) {
        panelProductos.removeAll();
        int c = 0;

        for (int i = 0; i < totalProductos; i++) {
            Producto p = productos[i];

            if (p.getCategoria().equalsIgnoreCase(cat) &&
                p.getSubcategoria().equalsIgnoreCase(sub)) {

                panelProductos.add(crearTarjetaProducto(p));
                c++;
            }
        }

        if (c == 0) {
            panelProductos.add(new JLabel("No hay productos.", SwingConstants.CENTER));
        }

        panelProductos.revalidate();
        panelProductos.repaint();
    }

    
    private JPanel crearTarjetaProducto(Producto p) {
        JPanel card = new JPanel(new BorderLayout());
        card.setPreferredSize(new Dimension(180, 260));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createLineBorder(new Color(220, 180, 180)));

        // ---------- IMAGEN ----------
        JLabel lblImg = new JLabel();
        lblImg.setHorizontalAlignment(JLabel.CENTER);

        String ruta = RUTA_IMAGENES + p.getImagen();
        File archivoImg = new File(ruta);

        if (archivoImg.exists()) {
            ImageIcon icon = new ImageIcon(ruta);
            Image img = icon.getImage().getScaledInstance(160, 140, Image.SCALE_SMOOTH);
            lblImg.setIcon(new ImageIcon(img));
        } else {
            lblImg.setText("Sin imagen");
            lblImg.setForeground(Color.GRAY);
            lblImg.setFont(new Font("Arial", Font.ITALIC, 12));
        }

        card.add(lblImg, BorderLayout.NORTH);

        // ---------- INFORMACIÓN ----------
        JPanel info = new JPanel(new GridLayout(3, 1));
        info.setBackground(Color.WHITE);

        info.add(new JLabel(p.getNombre(), SwingConstants.CENTER));

        JLabel lblPrecio = new JLabel("$" + p.getPrecio(), SwingConstants.CENTER);
        lblPrecio.setFont(new Font("Arial", Font.BOLD, 14));
        info.add(lblPrecio);

        if (p.getOferta().equalsIgnoreCase("SI")) {
            JLabel oferta = new JLabel("OFERTA", SwingConstants.CENTER);
            oferta.setForeground(Color.WHITE);

            JPanel panelOferta = new JPanel();
            panelOferta.setBackground(Color.RED);
            panelOferta.add(oferta);

            info.add(panelOferta);
        } else {
            info.add(new JLabel(""));
        }

        card.add(info, BorderLayout.CENTER);

        //clic
        card.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                mostrarDetalles(p);
            }
        });

        return card;
    }

    private void mostrarDetalles(Producto p) {
        JTextArea area = new JTextArea(
                "Código: " + p.getCodigo() +
                "\nNombre: " + p.getNombre() +
                "\nMarca: " + p.getMarca() +
                "\nTalla: " + p.getTalla() +
                "\nGénero: " + p.getGenero() +
                "\nPrecio: $" + p.getPrecio() +
                "\nOferta: " + p.getOferta() +
                "\nCaracterísticas: " + p.getCaracteristicas()
        );

        area.setEditable(false);
        area.setBackground(new Color(255, 240, 230)); // color de fondo del JTextArea
     
        JScrollPane scroll = new JScrollPane(area);
        scroll.setPreferredSize(new Dimension(300, 200));
        JOptionPane.showMessageDialog(this, scroll,
                "Detalles", JOptionPane.INFORMATION_MESSAGE);
    }
}
