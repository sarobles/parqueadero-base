## Análisis de principios SOLID - Parqueadero Base

Identificación de al menos una violación de cada uno de los cinco principios SOLID en el código base.

--------------------------------------------------------------------------------------------------------------

## 1. SRP — Principio de Responsabilidad Única

**Clase y método identificado:** `ParqueaderoService` / `registrarSalida`

**Problema:**
La clase `ParqueaderoService` acumula múltiples responsabilidades: cálculo de tarifas, aplicación de descuentos, gestión de medios de pago, control de caja, impresión de tiquetes, generación de reportes y envío de correos. Un solo método `registrarSalida` calcula, cobra, imprime y notifica.

**Cambio futuro que se vuelve difícil:**
Cambiar el formato del tiquete, la lógica de impuestos o el canal de notificación obliga a modificar la misma clase que calcula tarifas y maneja la caja, aumentando el riesgo de romper otras funciones.

--------------------------------------------------------------------------------------------------------------

## 2. OCP — Principio Abierto/Cerrado

**Clase y método identificado:** `ParqueaderoService.registrarEntrada` y `ParqueaderoService.registrarSalida`

**Problema:**
Las tarifas, cupos y tipos de vehículo están codificados con `if`/`switch` sobre cadenas (`"CARRO"`, `"MOTO"`, `"BICICLETA"`). Para agregar un nuevo tipo de vehículo hay que modificar estos métodos en lugar de extender el sistema.

**Cambio futuro que se vuelve difícil:**
Añadir, por ejemplo, "CAMIONETA" o "MOTO ELÉCTRICA" obliga a editar varios `switch`/`if` repartidos en la clase; es fácil olvidar uno y generar errores o valores en cero.

--------------------------------------------------------------------------------------------------------------

## 3. LSP — Principio de Sustitución de Liskov

**Clase y método identificado:** `Bicicleta.getPlaca` y `ClienteMensualidad.pagar`

**Problema:**
Las subclases no pueden sustituir a sus clases base: `Bicicleta.getPlaca()` lanza `UnsupportedOperationException` y `ClienteMensualidad.pagar()` también lo lanza, rompiendo el contrato de `Vehiculo` y `Cliente`. El código debe consultar el tipo concreto (`instanceof`) antes de usarlos.

**Cambio futuro que se vuelve difícil:**
Reutilizar `Vehiculo` o `Cliente` de forma genérica (listados, reportes, nuevos módulos) provoca excepciones en tiempo de ejecución; cualquier código nuevo debe conocer y evitar los casos especiales de las subclases.

--------------------------------------------------------------------------------------------------------------

## 4. ISP — Principio de Segregación de Interfaces

**Clase y método identificado:** Interfaz `OperacionesParqueadero` implementada por `Taquillero` y `Administrador`

**Problema:**
Interfaz "gorda" con cinco métodos que no todos los roles necesitan. `Taquillero.cerrarCaja` lanza excepción y `generarReporteMensual`/`enviarCorreoPromocional` quedan vacíos; `Administrador.registrarEntrada`/`registrarSalida` lanzan excepción. Los roles dependen de métodos que no usan.

**Cambio futuro que se vuelve difícil:**
Agregar operaciones nuevas a la interfaz obliga a todos los roles a implementarlas (aunque no apliquen), generando métodos vacíos o excepciones y acoplando roles que deberían ser independientes.

--------------------------------------------------------------------------------------------------------------

## 5. DIP — Principio de Inversión de Dependencias

**Clase y método identificado:** `ParqueaderoService` (campos `repositorio` y `notificador`)

**Problema:**
El servicio instancia directamente las clases concretas `new RepositorioMemoria()` y `new NotificadorCorreo()`, dependiendo de implementaciones y no de abstracciones. No hay interfaces para repositorio ni para notificación.

**Cambio futuro que se vuelve difícil:**
Cambiar el almacenamiento a base de datos o el envío a SMS/WhatsApp exige modificar `ParqueaderoService`; además impide sustituir estas dependencias en pruebas unitarias con dobles de prueba.

--------------------------------------------------------------------------------------------------------------