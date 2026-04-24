public class ComponentesInternos extends producto{
    private double velocidadDeFuncionamiento;
    private int capacidad;


    public ComponentesInternos(int codigo, String nombre, String descripcion, double precio, int cantidad, double velocidadDeFuncionamiento, int capacidad) {
        super(codigo, nombre, descripcion, precio, cantidad);
        this.velocidadDeFuncionamiento = velocidadDeFuncionamiento;
        this.capacidad = capacidad;
    }


}
