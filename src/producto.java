public abstract class producto {
public int codigo;
public String nombre;
public String descripcion;
public double precio;
public int cantidad;

    public producto(int codigo, String nombre, String descripcion, double precio, int cantidad) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    public int consultarstock() {
        return cantidad;
    }
    public void actualizarCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getPrecio() {
        return precio;
    }
    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public void calcularPrecio(){}

    public void agregarProducto(producto productos){
    }
}
