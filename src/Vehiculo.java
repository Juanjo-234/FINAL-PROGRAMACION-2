public abstract class Vehiculo implements Asegurable{
    private  String patente;
    private String marca;
    private String modelo;
    private int año;
    private double precioBase;
    private boolean disponible;
    private Motor motor;

    public Vehiculo(String patente, String marca, String modelo, int año, double precioBase, Motor motor ){
        this.patente = patente;
        this.marca = marca;
        this.modelo = modelo;
        this.año = año;
        this.precioBase = precioBase;
        this.disponible = true;
        this.motor = motor;
    }
    public Vehiculo(String patente, String marca, String modelo, double precioBase, Motor motor) {
        this(patente, marca, modelo, 2026, precioBase, motor);
    }

    public abstract double calcularPrecioFinal();

    public boolean setPrecioBase(double precioBase){
        if(precioBase <= 0) return false;
        this.precioBase = precioBase;
        return true;
    }

    @Override
    public boolean requiereInspeccionPrevia() {
        return año < 2022;
    }

    public String getPatente() {
        return patente;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public int getAño() {
        return año;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public Motor getMotor() {
        return motor;
    }
    public String toString() {
        String estado = disponible ? "Disponible" : "Vendido";
        return "[" + patente + "] " + marca + " " + modelo + " (" + año + ") - Motor: " + motor
                + " | Final: $" + String.format("%.2f", calcularPrecioFinal()) + " [" + estado + "]";
    }
    public boolean marcarVendido() {
        if (!disponible) {
            return false;
        }
        this.disponible = false;
        return true;
    }
}
