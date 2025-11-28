/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CONTROL;


import java.io.*;
import java.nio.file.*;
/**
 *
 * @author soyfe
 */
public class ControlProductos {
    




    public static final String RUTA_PRODUCTOS = "src/ARCHIVOS/productos.txt";
    public static final String CARPETA_IMAGENES = "src/ARCHIVOS/img";

   //vaida c
    public static boolean esCodigoValido(String codigo) {
        if (codigo == null) return false;
        codigo = codigo.trim();
        if (codigo.length() != 3) return false;
        for (char c : codigo.toCharArray()) {
            if (!Character.isDigit(c)) return false;
        }
        return true;
    }

    //busca el codigo
    public static boolean existeCodigo(String codigo) {
        if (!esCodigoValido(codigo)) return false;

        try (BufferedReader br = new BufferedReader(new FileReader(RUTA_PRODUCTOS))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] campos = linea.split(";");
                if (campos.length >= 1 && campos[0].trim().equals(codigo.trim())) {
                    return true;
                }
            }
        } catch (IOException e) {
            System.out.println("aviso: error leyendo productos.txt");
        }
        return false;
    }

  
    public static boolean guardarLineaProducto(String linea) {
        try {
            crearCarpetaImagenesSiNoExiste();
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(RUTA_PRODUCTOS, true))) {
                bw.write(linea);
                bw.newLine();
            }
            return true;
        } catch (IOException e) {
            System.err.println("error al guardar producto: " + e.getMessage());
            return false;
        }
    }

  
    public static void crearCarpetaImagenesSiNoExiste() {
        File dir = new File(CARPETA_IMAGENES);
        if (!dir.exists()) dir.mkdirs();
    }


  
    public static String copiarImagenAlProyecto(File imagenFuente) {
        if (imagenFuente == null || !imagenFuente.exists()) return null;

        crearCarpetaImagenesSiNoExiste();

        String nombre = imagenFuente.getName();
        Path destino = Paths.get(CARPETA_IMAGENES, nombre);

        if (Files.exists(destino)) {
            String base = nombre;
            String ext = "";
            int i = nombre.lastIndexOf('.');
            if (i > 0) {
                base = nombre.substring(0, i);
                ext = nombre.substring(i);
            }
            nombre = base + "_" + System.currentTimeMillis() + ext;
            destino = Paths.get(CARPETA_IMAGENES, nombre);
        }

        try {
            Files.copy(imagenFuente.toPath(), destino, StandardCopyOption.REPLACE_EXISTING);
            return nombre;
        } catch (IOException e) {
            System.err.println("error al copiar imagen: " + e.getMessage());
            return null;
        }
    }


    // Carga al arreglo
   
    public static String[][] cargarTodasLasLineas() {
        int total = contarLineasArchivo();

        String[][] arreglo = new String[total][];
        int index = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(RUTA_PRODUCTOS))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                arreglo[index++] = linea.split(";");
            }
        } catch (IOException e) {
            System.out.println("error al leer productos.txt");
        }
        return arreglo;
    }

    private static int contarLineasArchivo() {
        int c = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(RUTA_PRODUCTOS))) {
            while (br.readLine() != null) c++;
        } catch (IOException e) {}
        return c;
    }

    
    // Filtra-regresa arreglo
    
    public static String[][] filtrarPorCategoriaYSubcategoria(String categoria, String subcategoria) {

        String[][] todas = cargarTodasLasLineas();

        // Primero contamos cuántos cumplen
        int count = 0;
        for (String[] campos : todas) {
            if (cumpleFiltro(campos, categoria, subcategoria)) count++;
        }

        // Creamos arreglo exacto
        String[][] resultado = new String[count][];
        int i = 0;

        for (String[] campos : todas) {
            if (cumpleFiltro(campos, categoria, subcategoria)) {
                resultado[i++] = campos;
            }
        }
        return resultado;
    }

    private static boolean cumpleFiltro(String[] campos, String categoria, String subcategoria) {

        if (campos.length >= 9) {
            return campos[1].trim().equalsIgnoreCase(categoria)
                    && campos[2].trim().equalsIgnoreCase(subcategoria);
        }

        if (campos.length == 11) {
            String seccion = campos[10].trim().toLowerCase();
            String sexo     = campos[6].trim();

            if (seccion.contains(categoria.toLowerCase())) {
                return sexo.equalsIgnoreCase(subcategoria)
                        || seccion.contains(subcategoria.toLowerCase());
            }
        }

        return false;
    }


    public static boolean sobrescribirArchivoCon(String[][] lista) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(RUTA_PRODUCTOS))) {
            for (String[] campos : lista) {
                bw.write(String.join(";", campos));
                bw.newLine();
            }
            return true;
        } catch (IOException e) {
            System.err.println("error al sobrescribir: " + e.getMessage());
            return false;
        }
    }

    
    public static boolean eliminarPorCodigo(String codigo) {

        String[][] todas = cargarTodasLasLineas();
        int count = 0;

        // Contamos cuántos NO se eliminarán
        for (String[] campos : todas) {
            if (!campos[0].trim().equals(codigo.trim())) count++;
        }

        if (count == todas.length) return false; // no existía

        String[][] nuevo = new String[count][];
        int i = 0;

        for (String[] campos : todas) {
            if (!campos[0].trim().equals(codigo.trim())) {
                nuevo[i++] = campos;
            }
        }

        return sobrescribirArchivoCon(nuevo);
    }
}
