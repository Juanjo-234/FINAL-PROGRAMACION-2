//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Concesionaria concesionaria = new Concesionaria("AutoSur");



    concesionaria.agregarVehiculo(new Auto("AA123BB", "Toyota", "Corolla", 2025, 25000, new Motor("MTR-01", "Nafta", 170), 4, false));
    concesionaria.agregarVehiculo(new Auto("AE999ZZ", "Nissan", "Leaf", 2026, 32000, new Motor("MTR-02", "Eléctrico", 147), 5, true));
    concesionaria.agregarVehiculo(new Moto("A012BCD", "Yamaha", "MT-07", 2024, 12000, new Motor("MTR-03", "Nafta", 73), 689));
    concesionaria.agregarVehiculo(new Camioneta("AF456GH", "Ford", "Ranger", 2025, 42000, new Motor("MTR-04", "Diésel", 210), 1000, true));

    concesionaria.agregarPersona(new Cliente("30111222", "Laura Gómez", "261-5551234", "laura@mail.com", true));
    concesionaria.agregarPersona(new Vendedor("28999888", "Carlos Pérez", "261-5559876", "V-101", 3.5));

    Consola consola = new Consola(concesionaria);
    consola.iniciar();
}
