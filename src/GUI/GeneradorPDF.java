/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GUI;
import CONTROL.Producto;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import java.io.FileOutputStream;
/**
 *
 * @author soyfe
 */





public class GeneradorPDF {

    public static void generarCatalogoPDF(Producto[] productos, int total) {
        Document document = new Document(PageSize.LETTER);
        
        try {
            PdfWriter.getInstance(document, new FileOutputStream("Catalogo_Productos.pdf"));
            document.open();

            // ---------- TÍTULO BONITO ----------
            Paragraph titulo = new Paragraph("CATÁLOGO DE PRODUCTOS",
                    new Font(Font.FontFamily.HELVETICA, 22, Font.BOLD, BaseColor.PINK));
            titulo.setAlignment(Element.ALIGN_CENTER);
            titulo.setSpacingAfter(20);
            document.add(titulo);

            // ---------- TABLA (3 columnas) ----------
            PdfPTable tabla = new PdfPTable(3);
            tabla.setWidthPercentage(100);
            tabla.setSpacingBefore(10);

            for (int i = 0; i < total; i++) {
                Producto p = productos[i];
                if (p == null) continue;

                PdfPCell celda = crearTarjetaPDF(p);
                tabla.addCell(celda);
            }

            document.add(tabla);

        } catch (Exception ex) {
            ex.printStackTrace();
        } finally {
            document.close();  // 🔥 MUY IMPORTANTE
        }
    }

    private static PdfPCell crearTarjetaPDF(Producto p) {

        PdfPCell celda = new PdfPCell();
        celda.setPadding(10);
        celda.setBorderColor(BaseColor.PINK);

        try {
            // ------ CARGAR IMAGEN ------
            Image img = Image.getInstance("src/ARCHIVOS/img/" + p.getImagen());
            img.scaleToFit(120, 120);
            img.setAlignment(Element.ALIGN_CENTER);

            celda.addElement(img);
        } catch (Exception e) {
            Paragraph sinImg = new Paragraph("Sin imagen",
                    new Font(Font.FontFamily.HELVETICA, 10, Font.ITALIC, BaseColor.GRAY));
            sinImg.setAlignment(Element.ALIGN_CENTER);
            celda.addElement(sinImg);
        }

        // ------ INFORMACIÓN ------
        Paragraph info = new Paragraph(
                p.getNombre() + "\n" +
                "Marca: " + p.getMarca() + "\n" +
                "Talla: " + p.getTalla() + "\n" +
                "Precio: $" + p.getPrecio() + "\n",
                new Font(Font.FontFamily.HELVETICA, 10)
        );

        info.setSpacingBefore(10);
        celda.addElement(info);

        // ------ OFERTA ------
        if (p.getOferta().equalsIgnoreCase("SI")) {
            Paragraph oferta = new Paragraph("OFERTA",
                    new Font(Font.FontFamily.HELVETICA, 12, Font.BOLD, BaseColor.RED));
            oferta.setAlignment(Element.ALIGN_CENTER);
            celda.addElement(oferta);
        }

        return celda;
    }
}
