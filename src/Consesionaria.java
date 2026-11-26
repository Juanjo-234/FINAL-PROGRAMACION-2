import java.util.ArrayList;

class Concesionaria {
    private String nombre;
    private ArrayList<Vehiculo> vehiculos;
    private ArrayList<Persona> personas;
    private ArrayList<Facturable> facturables;
    private ArrayList<Asegurable> asegurables;

    public Concesionaria(String nombre) {
        this.nombre = nombre;
        this.vehiculos = new ArrayList<>();
        this.personas = new ArrayList<>();
        this.facturables = new ArrayList<>();
        this.asegurables = new ArrayList<>();
    }


    public boolean agregarVehiculo(Vehiculo v) {
        if (buscarVehiculoPorPatente(v.getPatente()) != null) return false;
        vehiculos.add(v);
        asegurables.add(v);
        return true;
    }

    public boolean agregarPersona(Persona p) {
        if (buscarPersonaPorDni(p.getDni()) != null) return false;
        personas.add(p);
        return true;
    }


    public boolean eliminarVehiculo(String patente) {
        Vehiculo v = buscarVehiculoPorPatente(patente);
        if (v != null && v.isDisponible()) {
            vehiculos.remove(v);
            asegurables.remove(v);
            return true;
        }
        return false;
    }

    public boolean eliminarPersona(String dni) {
        Persona p = buscarPersonaPorDni(dni);
        if (p != null) {
            personas.remove(p);
            return true;
        }
        return false;
    }

    public boolean modificarPrecioVehiculo(String patente, double nuevoPrecio) {
        Vehiculo v = buscarVehiculoPorPatente(patente);
        if (v != null && v.isDisponible()) {
            return v.setPrecioBase(nuevoPrecio);
        }
        return false;
    }

    public boolean modificarTelefonoPersona(String dni, String nuevoTelefono) {
        Persona p = buscarPersonaPorDni(dni);
        if (p != null) {
            return p.setTelefono(nuevoTelefono);
        }
        return false;
    }


    public Vehiculo buscarVehiculoPorPatente(String patente) {
        for (Vehiculo v : vehiculos) {
            if (v.getPatente().equalsIgnoreCase(patente)) return v;
        }
        return null;
    }

    public Persona buscarPersonaPorDni(String dni) {
        for (Persona p : personas) {
            if (p.getDni().equalsIgnoreCase(dni)) return p;
        }
        return null;
    }


    public boolean concretarVenta(String codigoOp, String patente, String dniCliente, String dniVendedor) {
        Vehiculo v = buscarVehiculoPorPatente(patente);
        Persona pCliente = buscarPersonaPorDni(dniCliente);
        Persona pVendedor = buscarPersonaPorDni(dniVendedor);

        if (v != null && v.isDisponible() && pCliente instanceof Cliente && pVendedor instanceof Vendedor) {
            Cliente cliente = (Cliente) pCliente;
            Vendedor vendedor = (Vendedor) pVendedor;

            v.marcarVendido();
            OperacionVenta venta = new OperacionVenta(codigoOp, v, cliente, vendedor);
            vendedor.registrarVenta(venta.getMontoFinal());
            facturables.add(venta);
            return true;
        }
        return false;
    }

    public boolean registrarServicioPostVenta(String codigoServ, String desc, double costo, String patente) {
        Vehiculo v = buscarVehiculoPorPatente(patente);
        if (v != null && costo > 0) {
            ServicioPostVenta servicio = new ServicioPostVenta(codigoServ, desc, costo, v);
            facturables.add(servicio);
            asegurables.add(servicio);
            return true;
        }
        return false;
    }


    public double calcularValorTotalInventario() {
        double total = 0;
        for (Vehiculo v : vehiculos) {
            if (v.isDisponible()) {
                total += v.calcularPrecioFinal();
            }
        }
        return total;
    }

    public double calcularFacturacionTotal() {
        double total = 0;
        for (Facturable f : facturables) {
            total += f.calcularMontoFacturar();
        }
        return total;
    }

    public double calcularCostoTotalSegurosMensuales() {
        double total = 0;
        for (Asegurable a : asegurables) {
            total += a.calcularCostoSeguroMensual();
        }
        return total;
    }

    public ArrayList<Vehiculo> getVehiculos() { return vehiculos; }
    public ArrayList<Persona> getPersonas() { return personas; }
    public ArrayList<Facturable> getFacturables() { return facturables; }
}