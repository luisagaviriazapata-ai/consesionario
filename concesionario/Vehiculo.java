public class Vehiculo {
    protected String codigo;
    protected String marca;
    protected String tipo;
    protected int modelo;
    protected double kilometraje;

    public Vehiculo(String codigo, String marca, String tipo, int modelo, double kilometraje) {
        this.codigo = codigo;
        this.marca = marca;
        this.tipo = tipo;
        this.modelo = modelo;
        this.kilometraje = kilometraje;
    }

    public String getCodigo() {
        return codigo;
    }

    public String mostrarInfo() {
        return "Código: " + codigo +
               ", Marca: " + marca +
               ", Tipo: " + tipo +
               ", Modelo: " + modelo +
               ", Km: " + kilometraje;
    }
}