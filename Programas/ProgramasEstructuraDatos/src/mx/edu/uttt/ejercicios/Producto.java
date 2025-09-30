package mx.edu.uttt.ejercicios;

public class Producto {
    private String nombreProducto;
    private double precio;
    private int existencia;
   // private double[] vector;
   // private final int TAMANO = 5;

    public Producto() {
        this.nombreProducto = "Sin Nombre";
     // vector = double
    }


    public Producto(String nombreProducto, double precio, int existencia) {
        this.setNombreProducto(nombreProducto);
        this.setExistencia(existencia);
        this.setPrecio(precio);
    }

    //metodo accesor get
    public String getNombreProducto() {
        return this.nombreProducto;
    }
    //metodo mutador set
    public void setNombreProducto(String nombreProducto) {
        this.nombreProducto = nombreProducto.toUpperCase();
    }

    public double getPrecio() {
        return this.precio;
    }

    public void setPrecio(double precio) {
        if (precio>=0.0)
        this.precio = precio;
    }

    public int getExistencia() {
        return this.existencia;
    }

    public void setExistencia(int existencia) {
        if (existencia>=0)
        this.existencia = existencia;
    }

    @Override
    public String toString() {
        return "Nombre del producto:" + getNombreProducto()+
                "\nExistencia:"+ getExistencia()+
                "\nPrecio:"+ getPrecio();
    }
}
