public class Camioneta extends Vehiculo{
    private double capacidadCargaKg;
    private boolean traccion4X4;

    public Camioneta(String patente, String marca, String modelo,int año, double precioBase, Motor motor, double capacidadCargaKg, boolean traccion4x4){
        super(patente, marca, modelo, año, precioBase, motor);
        this.capacidadCargaKg = capacidadCargaKg;
        this.traccion4X4 = traccion4x4;
    }

    @Override
    public double calcularPrecioFinal() {
        double total = getPrecioBase() * 1.105;
        if(traccion4X4){
            total +=2500;
        }
        return total;
    }

    @Override
    public double calcularCostoSeguroMensual() {
        return  getPrecioBase() * 0.0065;
    }

    public double getCapacidadCargaKg() {
        return capacidadCargaKg;
    }

    public boolean isTraccion4X4() {
        return traccion4X4;
    }
}
