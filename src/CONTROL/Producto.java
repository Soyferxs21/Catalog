/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CONTROL;

/**
 *
 * @author soyfe
 */


public class Producto {

    private String codigo;
    private String categoria;
    private String subcategoria;
    private String nombre;
    private String marca;
    private String talla;
    private String genero;
    private String precio;
    private String imagen;
    private String oferta;
    private String caracteristicas;

    public Producto(String codigo, String categoria, String subcategoria,
                    String nombre, String marca, String talla, String genero,
                    String precio, String imagen, String oferta, String caracteristicas) {

        this.codigo = codigo;
        this.categoria = categoria;
        this.subcategoria = subcategoria;
        this.nombre = nombre;
        this.marca = marca;
        this.talla = talla;
        this.genero = genero;
        this.precio = precio;
        this.imagen = imagen;
        this.oferta = oferta;
        this.caracteristicas = caracteristicas;
    }

    public String getCodigo() { return codigo; }
    public String getCategoria() { return categoria; }
    public String getSubcategoria() { return subcategoria; }
    public String getNombre() { return nombre; }
    public String getMarca() { return marca; }
    public String getTalla() { return talla; }
    public String getGenero() { return genero; }
    public String getPrecio() { return precio; }
    public String getImagen() { return imagen; }
    public String getOferta() { return oferta; }
    public String getCaracteristicas() { return caracteristicas; }

    public String getCantidad() {
        throw new UnsupportedOperationException("Not supported yet."); 

    }

    public String getSexo() {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    public String getProveedor() {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    public String getOfertas() {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    public String getSeccion() {
        throw new UnsupportedOperationException("Not supported yet."); 
    }
}
