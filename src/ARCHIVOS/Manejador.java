package archivos;

import CONTROL.Producto;
import java.io.*;

public class Manejador {

  
    // guarda el arreglo completo
   
    public static void guardarProductos(Producto[] lista, String ruta) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ruta))) {

            for (Producto p : lista) {
                if (p == null) continue; // por si hay espacios vacíos

                bw.write(
                    p.getCodigo() + ";" +
                    p.getNombre() + ";" +
                    p.getPrecio() + ";" +
                    p.getMarca() + ";" +
                    p.getCantidad() + ";" +
                    p.getTalla() + ";" +
                    p.getSexo() + ";" +
                    p.getProveedor() + ";" +
                    p.getOfertas() + ";" +
                    p.getCaracteristicas() + ";" +
                    p.getSeccion()
                );
                bw.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error al guardar archivo: " + e.getMessage());
        }
    }

//carga productos
    
    public static Producto[] cargarProductos(String ruta) {

        int lineas = contarLineas(ruta);
        Producto[] arreglo = new Producto[lineas];

        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {

            String linea;
            int i = 0;

            while ((linea = br.readLine()) != null) {

                String[] datos = linea.split(";");

                if (datos.length == 11) {

                    Producto p = new Producto(
                        datos[0],                       // código
                        datos[1],                       // nombre
                        Double.parseDouble(datos[2]),   // precio
                        datos[3],                       // marca
                        Integer.parseInt(datos[4]),     // cantidad
                        datos[5],                       // talla
                        datos[6],                       // sexo
                        datos[7],                       // proveedor
                        datos[8],                       // oferta
                        datos[9],                       // características
                        datos[10]                       // sección
                    );

                    arreglo[i++] = p;
                }
            }

        } catch (IOException e) {
            System.out.println("Error al leer archivo: " + e.getMessage());
        }

        return arreglo;
    }


   //sabe el tamaño del arr
    private static int contarLineas(String ruta) {
        int contador = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
            while (br.readLine() != null) contador++;
        } catch (IOException e) {}

        return contador;
    }
}
