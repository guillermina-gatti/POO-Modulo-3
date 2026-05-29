import java.util.Objects;

public class ProductosIrrepetibles {
    private int codigo;
    private String nombre;
    private double precio;

    public ProductosIrrepetibles(int codigo, String nombre, double precio) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
    }

    public int getCodigo() {
        return this.codigo;
    }

    public String getNombre() {
        return this.nombre;
    }

    public double getPrecio() {
        return this.precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.nombre, this.codigo);
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof ProductosIrrepetibles))
            return false;
        else {
            return this.codigo==((ProductosIrrepetibles) o).codigo && this.nombre.equals(((ProductosIrrepetibles) o).nombre);
        }
    }
    @Override
    public String toString() {
        return "Producto{" +
                "codigo=" + codigo +
                ", nombre='" + nombre + '\'' +
                ", precio=" + precio +
                '}' + "\n";
    }
}