public class Vendedor extends Persona{
    private String legajo;
    private double porcentajeComision;
    private double comisionesAcumuladas;

    public Vendedor(String dni, String nombre, String telefono, String legajo, double porcentajeComision){
        super(dni, nombre, telefono);
        this.legajo = legajo;
        this.porcentajeComision = porcentajeComision;
        this.comisionesAcumuladas = 0;
    }
  public void registrarVenta(double montoVenta){
        if(montoVenta > 0){
            this.comisionesAcumuladas += montoVenta * (porcentajeComision / 100.0);
        }
  }

    @Override
    public String obtenerResumenPerfil() {
        return "VENDEDOR [" + legajo + "]: " + getNombre() + " | Comisión: " + porcentajeComision
                + "% | Acumulado: $" + String.format("%.2f", comisionesAcumuladas);
    }

    public String getLegajo() {
        return legajo;
    }

    public double getPorcentajeComision() {
        return porcentajeComision;
    }

    public double getComisionesAcumuladas() {
        return comisionesAcumuladas;
    }
}
