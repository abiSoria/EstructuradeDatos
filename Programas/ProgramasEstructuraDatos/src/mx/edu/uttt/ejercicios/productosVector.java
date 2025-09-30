package mx.edu.uttt.ejercicios;

import javax.swing.*;

public class productosVector {
    private Producto[] productos;
    private final int TAMANO = 2;


    public productosVector() {
        this.productos = new Producto[this.TAMANO];

    }

    public productosVector(int tamanio) {
        if (tamanio >= 0)
            this.productos = new Producto[this.TAMANO];
        else
            this.productos = new Producto[tamanio];
    }

    //metodo para llenar
    public void llenarArreglo(Producto producto) {
        if (estalleno()) {
            JOptionPane.showMessageDialog(null, "El vector esta lleno");
        } else {
            this.productos[buscarPosicion()] = producto;
        }
    }

    //metodos utilitarios
    private int buscarPosicion() {
        int posicion = 0;
        for (int i = 0; i < this.productos.length; i++) {
            if (this.productos[i] == null) {
                posicion = i;
                break;
            }
        }
        return posicion;
    }


    public boolean estalleno() {
        boolean lleno = true;
        for (Producto producto: this.productos) {
            if (producto == null) {
                lleno = false;
                break;
            }
        }
        return lleno;
    }
//    public boolean eliminarp(String nombre) {
//        boolean eliminar = true;
//        for (Producto producto: this.productos) {
//            if (producto.getNombreProducto().equals(nombre)) {
//                eliminar = false;
//                break;
//            }
//        }
//        return eliminar;
//    }



//    public boolean eliminarProducto(String nombre) {
//        for (int i = 0; i < this.productos.length; i++) {
//            if (this.productos[i] != null && this.productos[i].getNombreProducto().equals(nombre)) {
//                this.productos[i] = null; // Eliminar poniendo a null
//                return true; // Producto eliminado exitosamente
//            }
//        }
//        return false; // Producto no encontrado
//    }

    public boolean eliminarp(String nombre) {
        boolean eliminado = false;
        for (int i = 0; i < this.productos.length; i++) {
            if (this.productos[i] != null &&
                    this.productos[i].getNombreProducto().equalsIgnoreCase(nombre)) {
                this.productos[i] = null;
                eliminado = true;
                break;
            }
        }
        return eliminado;
    }


    public String imprimir() {
        String salida = "Lista Productos\n";
        //    for (Producto producto: this.productos){
        //        salida+=producto.toString()+ "\n";
        for (int i = 0; i < this.productos.length; i++){
            if (this.productos[i] !=  null) {
                salida += this.productos[i].toString() + "\nImporte:"
                        + productos[i].getPrecio() * productos[i].getExistencia()
                        + "\n";
            }
        }
        return salida;

    }
}