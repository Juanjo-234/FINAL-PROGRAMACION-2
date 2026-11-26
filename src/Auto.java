public class Auto extends Vehiculo{
    private int cantidadPuertas;
    private boolean esElectrico;

    public Auto(String patente, String marca, String modelo,int año, double precioBase, Motor motor, int cantidadPuertas, boolean esElectrico){
        super(patente, marca, modelo, año, precioBase, motor);
        this.cantidadPuertas = cantidadPuertas;
        this.esElectrico = esElectrico;
    }

    @Override
    public double calcularPrecioFinal() {
        double total = getPrecioBase() * 1.21;
        return esElectrico ? total * 0.90 : total;
    }

    @Override
    public double calcularCostoSeguroMensual() {
        return getPrecioBase() * 0.005;
    }

    public int getCantidadPuertas() {
        return cantidadPuertas;
    }

    public boolean isEsElectrico() {
        return esElectrico;
    }
}
