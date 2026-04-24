public class AlmacenamientoExterno extends producto {
    private int capacidad;
    private String tecnologia;

    public AlmacenamientoExterno(int codigo, String nombre, String descripcion, double precio, int cantidad, int capacidad, String tecnologia) {
        super(codigo, nombre, descripcion, precio, cantidad);
        this.capacidad = capacidad;
        this.tecnologia = tecnologia;
    }
}
