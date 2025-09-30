# Simulación de Cajeros Bancarios con Concurrencia

Este proyecto simula una cuenta bancaria siendo accedida por múltiples cajeros simultáneamente, demostrando el uso de sincronización en Java.

## Diferencias entre código sincronizado y no sincronizado

### Sin sincronización (`synchronized`)
Cuando los métodos `depositar()` y `retirar()` no están sincronizados:
- Pueden ocurrir condiciones de carrera
- Múltiples hilos pueden acceder simultáneamente al saldo
- El saldo final puede ser incorrecto
- Se pueden producir retiros exitosos incluso cuando no hay saldo suficiente
- No hay garantía de consistencia en los datos

### Con sincronización (`synchronized`)
Cuando los métodos están sincronizados como en este proyecto:
- Solo un hilo puede acceder a los métodos críticos a la vez
- El saldo se mantiene consistente
- Las operaciones son atómicas
- Se garantiza que no se pueda retirar más dinero del disponible
- El saldo final siempre es correcto

## Ejemplo práctico
En nuestra simulación, tenemos una cuenta con 1000 y tres cajeros intentando retirar 500 cada uno. 
- Con sincronización: Solo dos cajeros podrán retirar exitosamente (1000 - 500 - 500 = 0), y el tercero recibirá un error de saldo insuficiente.
- Sin sincronización: Podría darse el caso de que los tres cajeros vean un saldo de 1000 simultáneamente y todos realicen el retiro, dejando un saldo negativo o inconsistente.
