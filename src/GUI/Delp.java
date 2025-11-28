/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GUI;


import javax.swing.*;
import java.io.*;
import java.util.ArrayList;
/**
 *
 * @author soyfe
 */


public class Delp extends JFrame {

    public static void eliminar(String codigo) {
        ArrayList<String[]> productos = new ArrayList<>();
        
        try (BufferedReader br = new BufferedReader(new FileReader("src/ARCHIVOS/productos.txt"))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] p = linea.split(";");
                
                if (!p[0].equals(codigo)) { 
                    productos.add(p);
                }
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "error al leer productos");
            return;
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter("src/ARCHIVOS/productos.txt"))) {
            // vuelvo a escribir todo menos el eliminado
            for (String[] p : productos) {
                bw.write(String.join(";", p));
                bw.newLine();
            }
            JOptionPane.showMessageDialog(null, "producto eliminado correctamente");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "error al eliminar producto");
        }
    }
}
