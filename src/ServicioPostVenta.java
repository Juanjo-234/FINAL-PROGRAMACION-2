public  class ServicioPostVenta implements Facturable, Asegurable{
    private final String codigoServicio;
    private String descripcion;
    private double costoBase;
    private Vehiculo vehiculoAsociado;

    public ServicioPostVenta(String codigoServicio, String descripcion, double costoBase, Vehiculo vehiculoAsociado){
        this.codigoServicio = codigoServicio;
        this.descripcion = descripcion;
        this.costoBase = Math.max(costoBase,0);
        this.vehiculoAsociado = vehiculoAsociado;
    }

    @Override
    public double calcularMontoFacturar() {
        return costoBase * 1.21;
    }

    @Override
    public String generarDetalleFactura() {
        return "SERVICE [" + codigoServicio + "] " + descripcion + " (Patente: "
                + vehiculoAsociado.getPatente() + ") | Total: $" + String.format("%.2f", calcularMontoFacturar());
    }

    @Override
    public double calcularCostoSeguroMensual() {
        return costoBase * 0.02;
    }

    @Override
    public boolean requiereInspeccionPrevia() {
        return costoBase > 1000;
    }

    public String getCodigoServicio() {
        return codigoServicio;
    }
}
