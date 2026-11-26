public class OperacionVenta implements Facturable {
    private final Vehiculo vehiculo;
    private String codigoOperacion;
    private Vehiculo Vehiculo;
    private Cliente cliente;
    private Vendedor vendedor;
    private double montoFinal;

    public OperacionVenta(String codigoOperacion, Vehiculo vehiculo, Cliente cliente, Vendedor vendedor) {
        this.codigoOperacion = codigoOperacion;
        this.vehiculo = vehiculo;
        this.cliente = cliente;
        this.vendedor = vendedor;
        double base = vehiculo.calcularPrecioFinal();
        this.montoFinal = cliente.isEsHabitual() ? base * 0.95 : base;
    }

    @Override
    public double calcularMontoFacturar() {
        return montoFinal;
    }

    @Override
    public String generarDetalleFactura() {
        return "VENTA [" + codigoOperacion + "] Vehículo: " + vehiculo.getPatente()
                + " | Cliente: " + cliente.getNombre() + " | Vendedor: " + vendedor.getLegajo()
                + " | Total: $" + String.format("%.2f", montoFinal);
    }

    public String getCodigoOperacion() {
        return codigoOperacion;
    }

    public double getMontoFinal() {
        return montoFinal;
    }
}
