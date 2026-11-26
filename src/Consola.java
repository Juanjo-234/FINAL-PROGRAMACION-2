import java.util.Scanner;

public class Consola {
    private final Concesionaria concesionaria;
    private final Scanner teclado;

    public Consola(Concesionaria concesionaria){
        this.concesionaria = concesionaria;
        this.teclado = new Scanner(System.in);
    }

    public void iniciar(){
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("ELEGI UNA OPCION: ");
            procesarOpcion(opcion);
        }while (opcion != 0);
        System.out.println("Sistema Cerrado");
        }

    private void mostrarMenu() {
        System.out.println("\n=== CONCESIONARIA AUTOSUR ===");
        System.out.println("1. Alta de Vehículo (Auto / Moto / Camioneta)");
        System.out.println("2. Modificar precio base de Vehículo");
        System.out.println("3. Baja de Vehículo");
        System.out.println("4. Listar Vehículos");
        System.out.println("5. Alta de Persona (Cliente / Vendedor)");
        System.out.println("6. Modificar teléfono de Persona");
        System.out.println("7. Baja de Persona");
        System.out.println("8. Listar Personas");
        System.out.println("9. Buscar Vehículo por Patente");
        System.out.println("10. Concretar Venta de Vehículo");
        System.out.println("11. Registrar Servicio PostVenta");
        System.out.println("12. Reportes(Inventario, Facturación y Seguros)");
        System.out.println("0. Salir");
    }

    private void procesarOpcion(int opcion) {
        switch (opcion) {
            case 1 -> altaVehiculo();
            case 2 -> modificarVehiculo();
            case 3 -> bajaVehiculo();
            case 4 -> listarVehiculos();
            case 5 -> altaPersona();
            case 6 -> modificarPersona();
            case 7 -> bajaPersona();
            case 8 -> listarPersonas();
            case 9 -> buscarVehiculo();
            case 10 -> realizarVenta();
            case 11 -> registrarService();
            case 12 -> mostrarReportes();
            case 0 -> {}
            default -> System.out.println("Opción inválida.");
        }
    }

    private void altaVehiculo() {
        System.out.println("Tipo: 1-Auto | 2-Moto | 3-Camioneta");
        int tipo = leerEntero("Tipo: ");
        String patente = leerTexto("Patente: ");
        String marca = leerTexto("Marca: ");
        String modelo = leerTexto("Modelo: ");
        int anio = leerEntero("Año: ");
        double precio = leerDouble("Precio base: ");
        String serieMotor = leerTexto("N° Serie Motor: ");
        String combustible = leerTexto("Combustible: ");
        int hp = leerEntero("Caballos de fuerza (HP): ");
        Motor motor = new Motor(serieMotor, combustible, hp);

        Vehiculo nuevo = null;
        if (tipo == 1) {
            int puertas = leerEntero("Cantidad de puertas: ");
            boolean elec = leerTexto("¿Es eléctrico? (s/n): ").equalsIgnoreCase("s");
            nuevo = new Auto(patente, marca, modelo, anio, precio, motor, puertas, elec);
        } else if (tipo == 2) {
            int cc = leerEntero("Cilindrada (cc): ");
            nuevo = new Moto(patente, marca, modelo, anio, precio, motor, cc);
        } else if (tipo == 3) {
            double carga = leerDouble("Capacidad carga (kg): ");
            boolean es4x4 = leerTexto("¿Es 4x4? (s/n): ").equalsIgnoreCase("s");
            nuevo = new Camioneta(patente, marca, modelo, anio, precio, motor, carga, es4x4);
        }

        if (nuevo != null && concesionaria.agregarVehiculo(nuevo)) {
            System.out.println("Vehículo registrado con éxito.");
        } else {
            System.out.println("Error: Tipo inválido o patente duplicada.");
        }
    }

    private void modificarVehiculo() {
        String patente = leerTexto("Patente a modificar: ");
        double nuevoPrecio = leerDouble("Nuevo precio base: ");
        if (concesionaria.modificarPrecioVehiculo(patente, nuevoPrecio)) {
            System.out.println("Precio actualizado.");
        } else {
            System.out.println("No se pudo modificar (patente inexistente, vendido o precio inválido).");
        }
    }

    private void bajaVehiculo() {
        String patente = leerTexto("Patente a dar de baja: ");
        if (concesionaria.eliminarVehiculo(patente)) {
            System.out.println("Vehículo eliminado del inventario.");
        } else {
            System.out.println("No se pudo eliminar (inexistente o ya vendido).");
        }
    }

    private void listarVehiculos() {
        for (Vehiculo v : concesionaria.getVehiculos()) {
            System.out.println(v);
        }
    }

    private void altaPersona() {
        int tipo = leerEntero("Tipo (1-Cliente | 2-Vendedor): ");
        String dni = leerTexto("DNI: ");
        String nombre = leerTexto("Nombre: ");
        String tel = leerTexto("Teléfono: ");

        Persona nueva = null;
        if (tipo == 1) {
            String email = leerTexto("Email: ");
            boolean hab = leerTexto("¿Es cliente habitual? (s/n): ").equalsIgnoreCase("s");
            nueva = new Cliente(dni, nombre, tel, email, hab);
        } else if (tipo == 2) {
            String legajo = leerTexto("Legajo: ");
            double com = leerDouble("Porcentaje comisión: ");
            nueva = new Vendedor(dni, nombre, tel, legajo, com);
        }

        if (nueva != null && concesionaria.agregarPersona(nueva)) {
            System.out.println("Persona registrada.");
        } else {
            System.out.println("Error al registrar (DNI existente o tipo inválido).");
        }
    }

    private void modificarPersona() {
        String dni = leerTexto("DNI de la persona: ");
        String tel = leerTexto("Nuevo teléfono: ");
        if (concesionaria.modificarTelefonoPersona(dni, tel)) {
            System.out.println("Teléfono actualizado.");
        } else {
            System.out.println("Persona no encontrada o dato inválido.");
        }
    }

    private void bajaPersona() {
        String dni = leerTexto("DNI a dar de baja: ");
        if (concesionaria.eliminarPersona(dni)) {
            System.out.println("Persona eliminada.");
        } else {
            System.out.println("No se encontró el DNI.");
        }
    }

    private void listarPersonas() {
        for (Persona p : concesionaria.getPersonas()) {
            System.out.println(p.obtenerResumenPerfil());
        }
    }

    private void buscarVehiculo() {
        String patente = leerTexto("Patente a buscar: ");
        Vehiculo v = concesionaria.buscarVehiculoPorPatente(patente);
        System.out.println(v != null ? v : "No se encontró vehículo con esa patente.");
    }

    private void realizarVenta() {
        String cod = leerTexto("Código de operación: ");
        String pat = leerTexto("Patente del vehículo: ");
        String dniC = leerTexto("DNI del cliente: ");
        String dniV = leerTexto("DNI del vendedor: ");
        if (concesionaria.concretarVenta(cod, pat, dniC, dniV)) {
            System.out.println("Venta concretada y comisión acreditada.");
        } else {
            System.out.println("No se pudo concretar la venta. Verificá patente disponible, cliente y vendedor.");
        }
    }

    private void registrarService() {
        String cod = leerTexto("Código de servicio: ");
        String desc = leerTexto("Descripción del trabajo: ");
        double costo = leerDouble("Costo base: ");
        String pat = leerTexto("Patente del vehículo: ");
        if (concesionaria.registrarServicioPostVenta(cod, desc, costo, pat)) {
            System.out.println("Servicio registrado y facturado.");
        } else {
            System.out.println("Error al registrar servicio (verificá patente y costo).");
        }
    }

    private void mostrarReportes() {
        System.out.println("--- REPORTES POLIMÓRFICOS ---");
        System.out.println("Valuación total inventario disponible: $" + String.format("%.2f", concesionaria.calcularValorTotalInventario()));
        System.out.println("Facturación total (Ventas + Services): $" + String.format("%.2f", concesionaria.calcularFacturacionTotal()));
        System.out.println("Costo mensual de seguros activos:      $" + String.format("%.2f", concesionaria.calcularCostoTotalSegurosMensuales()));
        System.out.println("\nDetalle de comprobantes facturados:");
        for (Facturable f : concesionaria.getFacturables()) {
            System.out.println(" - " + f.generarDetalleFactura());
        }
    }

    private int leerEntero(String msg) {
        System.out.print(msg);
        while (!teclado.hasNextInt()) {
            System.out.print("Ingresá un número entero válido: ");
            teclado.next();
        }
        int val = teclado.nextInt();
        teclado.nextLine();
        return val;
    }

    private double leerDouble(String msg) {
        System.out.print(msg);
        while (!teclado.hasNextDouble()) {
            System.out.print("Ingresá un número válido: ");
            teclado.next();
        }
        double val = teclado.nextDouble();
        teclado.nextLine();
        return val;
    }

    private String leerTexto(String msg) {
        System.out.print(msg);
        return teclado.nextLine().trim();
    }
}
