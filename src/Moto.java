public class Moto extends Vehiculo{
    private int cilindrada;

    public Moto(String patente, String marca, String modelo,int año, double precioBase, Motor motor, int cilindrada){
    super(patente, marca, modelo, año, precioBase, motor);
    this.cilindrada = cilindrada;
    }

    @Override
    public double calcularPrecioFinal() {
        double total = getPrecioBase() * 1.105;
        if(cilindrada > 500){
            total +=1500;
        }
        return total;
    }

    @Override
    public double calcularCostoSeguroMensual() {
        return getPrecioBase() * (cilindrada > 500 ? 0.008 : 0.004);
    }
    public int getCilindrada() {
    return cilindrada;
    }
}
