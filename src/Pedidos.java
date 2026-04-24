import java.util.List;

public class Pedidos {
    private int codigo;
    private String incidenciaCompra;
    private List<producto> productosComprados;
    private String fechaCreacion;
    private String estado;

    public Pedidos(int codigo, String incidenciaCompra, List<producto> productosComprados, String fechaCreacion, String estado) {
        this.codigo = codigo;
        this.incidenciaCompra = incidenciaCompra;
        this.productosComprados = productosComprados;
        this.fechaCreacion = fechaCreacion;
        this.estado = estado;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public List<producto> getProductosComprados() {
        return productosComprados;
    }

    public void setProductosComprados(List<producto> productosComprados) {
        this.productosComprados = productosComprados;
    }

    public String getIncidenciaCompra() {
        return incidenciaCompra;
    }

    public void setIncidenciaCompra(String incidenciaCompra) {
        this.incidenciaCompra = incidenciaCompra;
    }

    public String getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(String fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
