public class Venta {
    private double monto;
    private Vehiculo vehiculo;
    private String apellido;
    private String nombre;
    private String documento;

    public Venta(double monto, Vehiculo vehiculo, String apellido, String nombre, String documento) {
        this.monto = monto;
        this.vehiculo = vehiculo;
        this.apellido = apellido;
        this.nombre = nombre;
        this.documento = documento;
    }

    public void mostrarVenta() {
        System.out.println("----- DETALLE DE VENTA -----");
        System.out.println("Cliente: " + nombre + " " + apellido);
        System.out.println("Documento: " + documento);
        System.out.println("Monto: $" + monto);
        System.out.println("Vehículo: " + vehiculo.mostrarInfo());
    }
}