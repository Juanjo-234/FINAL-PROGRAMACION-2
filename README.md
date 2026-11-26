

# Sistema de Gestión Integral para Concesionaria "AutoSur"

## 1. Descripción de la temática y del problema que resuelve el sistema

El sistema modela la operatoria diaria de una concesionaria de vehículos multimarca (**AutoSur**). En una agencia automotriz tradicional, llevar el control manual del inventario, calcular precios finales según los distintos esquemas impositivos de cada tipo de vehículo, liquidar comisiones de los vendedores y registrar tanto ventas como servicios de postventa suele generar errores de cálculo y desorden en la disponibilidad real del stock.

Esta aplicación de consola en Java resuelve dicha problemática centralizando la administración en un modelo orientado a objetos:

* **Control de inventario:** Administra altas, bajas, modificaciones de precios y disponibilidad de unidades, vinculando cada vehículo con su motor específico mediante composición.
* **Cálculo automático y diferenciado:** Determina precios finales aplicando impuestos, aranceles o descuentos ecológicos propios de cada categoría de vehículo, así como beneficios para clientes habituales.
* **Gestión comercial y de postventa:** Registra operaciones de venta (acreditando automáticamente comisiones al vendedor interviniente) y servicios de taller o mantenimiento.
* **Reportes consolidados:** Calcula en tiempo real la valuación del stock disponible, la facturación total emitida y el costo mensual de las pólizas de seguro activas.

---

## 2. Justificación de cada herencia ("X es un/a Y porque...")

El diseño incorpora dos jerarquías de herencia independientes para satisfacer las exigencias de un grupo de 4 integrantes, validando cada extensión mediante la prueba lógica *"es un/a"*:

### Jerarquía 1: `Vehiculo` (Superclase Abstracta)

* **`Auto` es un `Vehiculo` porque** representa un medio de transporte terrestre con patente, marca, modelo, año, precio base y motor, pero se especializa al incorporar cantidad de puertas y condición de vehículo eléctrico (lo que altera su cálculo impositivo mediante un descuento ecológico).
* **`Moto` es un `Vehiculo` porque** comparte la identidad y ciclo de vida comercial de cualquier unidad en venta, diferenciándose por su cilindrada (en cc), atributo determinante para aplicar un impuesto adicional en unidades de alta cilindrada.
* **`Camioneta` es un `Vehiculo` porque** posee las propiedades estructurales y comerciales base de una unidad de la concesionaria, pero incorpora capacidad de carga (en kg) y tracción 4x4, factores que modifican tanto su régimen de IVA utilitario como su recargo por equipamiento.

### Jerarquía 2: `Persona` (Superclase Abstracta)

* **`Cliente` es una `Persona` porque** posee atributos identificatorios básicos (DNI, nombre y teléfono), especializándose en el rol comercial mediante su correo electrónico y su categoría de cliente habitual (que habilita descuentos en operaciones de compra).
* **`Vendedor` es una `Persona` porque** comparte los datos personales fundamentales de todo individuo registrado en el sistema, pero incorpora atributos laborales propios como su legajo, porcentaje de comisión y el acumulado de comisiones generadas por sus ventas.

---

## 3. Explicación de dónde y por qué se usa polimorfismo e interfaces

### Uso de Polimorfismo

El polimorfismo se aplica para evitar condicionales rígidos (`if / instanceof`) y permitir que el sistema escale sin modificar la lógica de administración cuando se agreguen nuevas subclases:

1. **En `Vehiculo` (`calcularPrecioFinal()`):** Cada subclase sobrescribe (`@Override`) este método con su propia fórmula impositiva (`Auto` aplica 21% de IVA y descuento eléctrico; `Moto` aplica 10.5% más recargo por cilindrada; `Camioneta` aplica 10.5% más recargo 4x4). En `Concesionaria.calcularValorTotalInventario()`, se recorre la colección `ArrayList<Vehiculo>` invocando `v.calcularPrecioFinal()` de forma uniforme.
2. **En `Persona` (`obtenerResumenPerfil()`):** Cada subclase formatea su propia ficha de datos (`Cliente` muestra su estado de habitualidad; `Vendedor` muestra su legajo y comisiones acumuladas). La clase `Consola` recorre la lista de personas e imprime el resumen sin consultar el tipo concreto.

### Uso de Interfaces

Se definieron dos interfaces propias que establecen contratos de capacidad entre clases que pertenecen a ramas totalmente distintas del modelo:

1. **Interfaz `Facturable`:** Define los métodos `calcularMontoFacturar()` y `generarDetalleFactura()`. Es implementada por `OperacionVenta` y `ServicioPostVenta`. Aunque una venta de vehículo y un servicio de taller no tienen relación de herencia entre sí, ambos representan conceptos que generan ingresos y emiten comprobantes. Esto permite que `Concesionaria` mantenga una única colección `ArrayList<Facturable>` para calcular la facturación global y emitir el listado de comprobantes.
2. **Interfaz `Asegurable`:** Define los métodos `calcularCostoSeguroMensual()` y `requiereInspeccionPrevia()`. Es implementada por `Vehiculo` (y sus subclases) y por `ServicioPostVenta` (para asegurar garantías extendidas de reparaciones). Gracias a este contrato, `Concesionaria.calcularCostoTotalSegurosMensuales()` consolida el gasto mensual de cobertura recorriendo `ArrayList<Asegurable>` sin importar si el objeto asegurado es un rodado o un trabajo de taller.

---

## 4. Tabla de trazabilidad (RM-01 a RM-29)

| Código | Requisito | Clase(s) donde se cumple | Método(s) / Implementación |
| --- | --- | --- | --- |
| **RM-01** | Compilación y ejecución por consola con Java estándar | Todas las clases en `src/` | Compilado con `javac` y ejecutado con `java Main` sin librerías externas. |
| **RM-02** | Mínimo 6 clases de dominio (8+ para grupos) | `Vehiculo`, `Auto`, `Moto`, `Camioneta`, `Motor`, `Persona`, `Cliente`, `Vendedor`, `OperacionVenta`, `ServicioPostVenta` | 10 clases de dominio puras (excluyendo `Main`, `Concesionaria` y `Consola`). |
| **RM-03** | Organización en 3 capas (Dominio, Gestora, Consola) | Dominio (10 clases) / `Concesionaria` / `Consola` | Separación estricta de responsabilidades entre paquetes/archivos. |
| **RM-04** | Dominio sin `Scanner` ni `System.out` | Todas las clases de dominio e interfaces | Ninguna clase de dominio realiza E/S; solo devuelven datos o `toString()`. |
| **RM-05** | `main` breve sin lógica de negocio | `Main` | `main(String[] args)` solo instancia `Concesionaria`, precarga datos y lanza `Consola.iniciar()`. |
| **RM-06** | Todos los atributos de dominio `private` | Todas las clases de dominio | Declaración `private` (y `private final` en identificadores) en todos los campos. |
| **RM-07** | Getters y setters justificados | `Vehiculo`, `Persona`, `Cliente`, `Motor` | Sin setters en atributos inmutables (`patente`, `dni`, `legajo`, `codigoOperacion`). |
| **RM-08** | Validación de estado en métodos modificadores | `Vehiculo`, `Persona`, `Cliente` | `setPrecioBase()`, `marcarVendido()`, `setTelefono()`, `setEmail()` validan antes de asignar. |
| **RM-09** | Operaciones expresadas como verbos de acción | `Vehiculo`, `Vendedor`, `Concesionaria` | `marcarVendido()`, `registrarVenta()`, `concretarVenta()`. |
| **RM-10** | Constructores sobrecargados con `this(...)` | `Vehiculo` | Segundo constructor `Vehiculo(patente, marca, modelo, precioBase, motor)` llama a `this(...)` con año por defecto. |
| **RM-11** | Relación de agregación o composición | `Vehiculo` / `Concesionaria` | Composición: `Vehiculo` contiene `Motor`. Agregación: `Concesionaria` agrupa `ArrayList<Vehiculo>` y `ArrayList<Persona>`. |
| **RM-12** | Relación de asociación entre clases de dominio | `OperacionVenta`, `ServicioPostVenta` | `OperacionVenta` asocia `Vehiculo`, `Cliente` y `Vendedor`. |
| **RM-13** | Colaboración entre objetos | `Concesionaria`, `OperacionVenta`, `Vendedor`, `Vehiculo` | `concretarVenta()` coordina verificación de disponibilidad, cálculo de precio y acreditación de comisión. |
| **RM-14** | Superclase abstracta con al menos 2 subclases | `Vehiculo` y `Persona` | `Vehiculo` (`Auto`, `Moto`, `Camioneta`) y `Persona` (`Cliente`, `Vendedor`). |
| **RM-15** | Prueba "es un/a" justificada | `Auto`, `Moto`, `Camioneta`, `Cliente`, `Vendedor` | Documentada en la Sección 2 de este README. |
| **RM-16** | Llamada a `super(...)` en constructores hijos | `Auto`, `Moto`, `Camioneta`, `Cliente`, `Vendedor` | Primera instrucción de todos los constructores de subclases. |
| **RM-17** | Especialización en cada subclase | `Auto`, `Moto`, `Camioneta`, `Cliente`, `Vendedor` | Atributos propios (`cilindrada`, `esElectrico`, `traccion4x4`, `legajo`, etc.) y lógica específica. |
| **RM-18** | Sobrescritura de `toString()` con `@Override` | `Vehiculo`, `Motor`, `Persona` | `@Override public String toString()` en las clases base de dominio. |
| **RM-19** | Método abstracto implementado distinto en subclases | `Vehiculo`, `Persona` | `calcularPrecioFinal()` y `obtenerResumenPerfil()` implementados con `@Override` en cada hija. |
| **RM-20** | Recorrido polimórfico real sin `instanceof` | `Concesionaria` | `calcularValorTotalInventario()`, `calcularFacturacionTotal()` y `calcularCostoTotalSegurosMensuales()`. |
| **RM-21** | Interfaz implementada por ramas distintas | `Facturable`, `Asegurable` | `Facturable` en `OperacionVenta` y `ServicioPostVenta`; `Asegurable` en `Vehiculo` y `ServicioPostVenta`. |
| **RM-22** | Uso justificado de `instanceof` (si aplica) | `Concesionaria` | `concretarVenta()` verifica que los DNI buscados en `ArrayList<Persona>` correspondan efectivamente a un `Cliente` y un `Vendedor`. |
| **RM-23** | Menú interactivo cíclico en consola | `Consola` | Bucle `do-while` en `iniciar()` hasta seleccionar la opción `0`. |
| **RM-24** | Opciones completas (alta, baja, modif., listado, búsqueda, operación, reporte) | `Consola` | Opciones `1` a `12` en `mostrarMenu()` y `procesarOpcion()`. |
| **RM-25** | Datos de prueba precargados al iniciar | `Main` | Carga inicial de 2 autos, 1 moto, 1 camioneta, 1 cliente y 1 vendedor. |
| **RM-26** | Manejo robusto de entradas inválidas | `Consola` | `leerEntero()` y `leerDouble()` validan con `hasNextInt()` / `hasNextDouble()` sin lanzar excepciones no controladas. |
| **RM-27** | Convenciones de nomenclatura Java | Todo el proyecto | `PascalCase` en clases/interfaces, `camelCase` en métodos/variables. |
| **RM-28** | Comentarios Javadoc en clases y métodos públicos | Clases de dominio y `Concesionaria` | Bloques `/** ... */` describiendo responsabilidades y retornos. |
| **RM-29** | Código limpio sin duplicación y constantes | Todo el proyecto | Reutilización de métodos de búsqueda y cálculos encapsulados en cada clase. |

---

## 5. Instrucciones para compilar y ejecutar

### Requisitos previos

* Tener instalado **Java Development Kit (JDK) 17** o superior.
* Verificar la instalación ejecutando en la terminal:
```bash
java -version
javac -version

```



### Compilación por consola

Ubicado en la carpeta raíz del proyecto (donde se encuentra el directorio `src/`), ejecutar el siguiente comando para compilar todos los archivos `.java` y guardar los binarios `.class` en una carpeta `out/`:

```bash
javac -d out src/*.java

```

### Ejecución

Una vez compilado sin errores, iniciar la aplicación ejecutando la clase principal `Main`:

```bash
java -cp out Main

```

---

IMAGEN DE REGISTRO DE UN VEHICULO DESDE LA CONSOLA:
<img width="400" height="562" alt="image" src="https://github.com/user-attachments/assets/18dcb48d-132c-4c56-b89a-86ce2b684e9f" />

IMAGEN DEL RECHAZO DE UNA VENTA POR DATOS DEL CLIENTE Y VENDEDOR INCORRECTOS:
<img width="585" height="408" alt="image" src="https://github.com/user-attachments/assets/1d2c0e70-c04f-426c-aa20-d912d5f97ac8" />


