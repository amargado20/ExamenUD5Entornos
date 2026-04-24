public class Perifericos extends producto {
    private String tipoDeConexion;
    private int tamanyo;

    public Perifericos(int codigo, String nombre, String descripcion, double precio, int cantidad, String tipoDeConexion, int tamanyo) {
        super(codigo, nombre, descripcion, precio, cantidad);
        this.tipoDeConexion = tipoDeConexion;
        this.tamanyo = tamanyo;
    }
}
