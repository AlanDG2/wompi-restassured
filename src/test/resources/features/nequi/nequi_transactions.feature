# language: es
@nequi @regression
Característica: Transacciones de pago con Nequi
  Como comercio afiliado a Wompi
  Quiero procesar pagos con Nequi
  Para recibir pagos de mis clientes de manera digital

  Antecedentes:
    Dado que el sistema está configurado con las credenciales de prueba de Wompi
    Y el token de aceptación ha sido obtenido correctamente

  @smoke @validation
  Escenario: Validar que la API responde correctamente a transacciones
    Dado un cliente con email "cliente.prueba@wompi.com"
    Y un monto de 50000 pesos colombianos
    Y un número de teléfono Nequi "3001234567"
    Cuando se crea una transacción con método de pago Nequi
    Entonces el código de respuesta HTTP debe ser 422
    Y la respuesta debe contener información del error

  @validation
  Escenario: Validar que API requiere firma de integridad para transacciones
    Dado un cliente con email "test@example.com"
    Y un monto de 100000 pesos colombianos
    Y un número de teléfono Nequi "3009876543"
    Y una referencia de transacción "PEDIDO_12345"
    Cuando se crea una transacción con método de pago Nequi
    Entonces el código de respuesta HTTP debe ser 422
    Y la respuesta debe contener información del error

  @validation
  Escenario: Validar estructura de error cuando falta firma de integridad
    Dado un cliente con email "validacion@test.com"
    Y un monto de 25000 pesos colombianos
    Y un número de teléfono Nequi "3001112233"
    Cuando se crea una transacción con método de pago Nequi
    Entonces el código de respuesta HTTP debe ser 422
    Y la respuesta debe contener información del error

  @error @validation
  Escenario: Error al crear transacción sin token de aceptación
    Dado un cliente con email "test@test.com"
    Y un monto de 50000 pesos colombianos
    Y un número de teléfono Nequi "3001234567"
    Cuando se intenta crear una transacción sin token de aceptación
    Entonces el código de respuesta HTTP debe ser 422
    Y la respuesta debe contener información del error

  @error @validation
  Escenario: Error con monto inválido de cero pesos
    Dado un cliente con email "test@test.com"
    Y un monto de 0 pesos colombianos
    Y un número de teléfono Nequi "3001234567"
    Cuando se crea una transacción con método de pago Nequi
    Entonces la transacción debe ser rechazada
    Y se debe recibir un mensaje indicando que el monto es inválido

  @error @validation
  Escenario: Error con monto negativo
    Dado un cliente con email "test@test.com"
    Y un monto de -10000 pesos colombianos
    Y un número de teléfono Nequi "3001234567"
    Cuando se crea una transacción con método de pago Nequi
    Entonces la transacción debe ser rechazada
    Y se debe recibir un código de error HTTP 400 o 422

  @error @validation
  Escenario: Error con email inválido
    Dado un cliente con email "email-sin-formato-valido"
    Y un monto de 50000 pesos colombianos
    Y un número de teléfono Nequi "3001234567"
    Cuando se crea una transacción con método de pago Nequi
    Entonces el código de respuesta HTTP debe ser 422
    Y la respuesta debe contener información del error

  @error @validation
  Escenario: Error con teléfono Nequi vacío
    Dado un cliente con email "test@test.com"
    Y un monto de 50000 pesos colombianos
    Y un número de teléfono Nequi vacío
    Cuando se crea una transacción con método de pago Nequi
    Entonces el código de respuesta HTTP debe ser 422
    Y la respuesta debe contener información del error

  @error @validation
  Escenario: Error con teléfono Nequi en formato inválido
    Dado un cliente con email "test@test.com"
    Y un monto de 50000 pesos colombianos
    Y un número de teléfono Nequi "123"
    Cuando se crea una transacción con método de pago Nequi
    Entonces el código de respuesta HTTP debe ser 422
    Y la respuesta debe contener información del error

  @error @validation
  Escenario: Error sin proporcionar email del cliente
    Dado un monto de 50000 pesos colombianos
    Y un número de teléfono Nequi "3001234567"
    Cuando se intenta crear una transacción sin email de cliente
    Entonces el código de respuesta HTTP debe ser 422
    Y la respuesta debe contener información del error

  @error @validation
  Escenario: Error sin proporcionar método de pago
    Dado un cliente con email "test@test.com"
    Y un monto de 50000 pesos colombianos
    Cuando se intenta crear una transacción sin especificar método de pago
    Entonces el código de respuesta HTTP debe ser 422
    Y la respuesta debe contener información del error

  @boundary @validation
  Escenario: Validar respuesta con monto mínimo
    Dado un cliente con email "test@test.com"
    Y un monto de 1000 pesos colombianos
    Y un número de teléfono Nequi "3001234567"
    Cuando se crea una transacción con método de pago Nequi
    Entonces el código de respuesta HTTP debe ser 422
    Y la respuesta debe contener información del error

  @boundary @validation
  Escenario: Validar respuesta con monto alto
    Dado un cliente con email "test@test.com"
    Y un monto de 5000000 pesos colombianos
    Y un número de teléfono Nequi "3001234567"
    Cuando se crea una transacción con método de pago Nequi
    Entonces el código de respuesta HTTP debe ser 422
    Y la respuesta debe contener información del error
