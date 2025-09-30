package mx.edu.uttt.ejercicios;

import javax.swing.*;

public class TestProductoVector {
    public static void main(String[] args) {
        iniciar();
    }
    public static void iniciar(){
        int tamanio = Integer.parseInt(JOptionPane.showInputDialog("Introduce el numero de productos"));
        productosVector pv = new productosVector(tamanio);

        String opcion = "";
        boolean sentinel = true;

        do {
            opcion = JOptionPane.showInputDialog(menu());
            switch (opcion){
                case"1":
                    if(!pv.estalleno())
                    pv.llenarArreglo(llenarProducto());
                    else
                        JOptionPane.showMessageDialog(null,
                                "El vector eta lleno");
                    break;
                case"2":
                    JOptionPane.showMessageDialog(null,pv.imprimir());
                    break;
                case "3":
                    String nombre = JOptionPane.showInputDialog("Introduce el nombre del producto a eliminar");
                    boolean eliminado = pv.eliminarp(nombre);
                    if (eliminado) {
                        JOptionPane.showMessageDialog(null, "Producto eliminado ");
                    }
                    break;
                case "4":


                    break;
                case "5":

                    break;

                case"6":
                    sentinel=false;
                    JOptionPane.showMessageDialog(null, "Gracias por todo");
                    break;
                default:
                    JOptionPane.showInputDialog(null, "Opcion no valida");
            }
        }while (sentinel);
    }

    public static String menu (){
        return "Menu Principal\n" +
                "1) Agrgar Producto\n" +
                "2) Imprimir Producto\n" +
                "3) Eliminar Producto\n" +
                "4)Modificar\n"+
                "5) Buscar\n"+
                "6) Salir\n" +
                "Elegir Opcion";
    }

    public static Producto llenarProducto (){
        //Crea el objeto producto
        Producto producto = new Producto();
        //Solicitar los valores de las variables de instancia
        String nombre = JOptionPane.showInputDialog("Introduce el nombre del producto");
        int existencia = Integer.parseInt(JOptionPane.showInputDialog("Introduce la existencia"));
        double precio = Double.parseDouble(JOptionPane.showInputDialog("Introduce el precio"));
        //Asignan los valores a las variables de instancia del objeto producto
        producto.setNombreProducto(nombre);
        producto.setExistencia(existencia);
        producto.setPrecio(precio);
        return producto;
    }


}
