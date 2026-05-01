# language: es
@nequi @regression
Característica: Transacciones de pago con Nequi
  Como comercio afiliado a Wompi
  Quiero procesar pagos con Nequi
  Para recibir pagos de mis clientes de manera digital

  Antecedentes:
    Dado que el sistema está configurado con las credenciales de prueba de Wompi
    Y el token de aceptación ha sido obtenido correctamente

  @smoke @happy_path
  Escenario: Crear transacción exitosa con Nequi y monto válido
    Dado un cliente con email "cliente.prueba@wompi.com"
    Y un monto de 50000 pesos colombianos
    Y un número de teléfono Nequi "3001234567"
    Cuando se crea una transacción con método de pago Nequi
    Entonces la transacción debe ser creada exitosamente
    Y el código de respuesta HTTP debe ser 201
    Y el estado de la transacción debe ser "PENDING"
    Y se debe recibir un ID de transacción válido
    Y la respuesta debe incluir una URL de redirección válida
    Y el monto de la transacción debe ser 5000000 centavos

  @happy_path
  Escenario: Crear transacción con Nequi y referencia personalizada
    Dado un cliente con email "test@example.com"
    Y un monto de 100000 pesos colombianos
    Y un número de teléfono Nequi "3009876543"
    Y una referencia de transacción "PEDIDO_12345"
    Cuando se crea una transacción con método de pago Nequi
    Entonces la transacción debe ser creada exitosamente
    Y la referencia en la respuesta debe coincidir con "PEDIDO_12345"

  @happy_path
  Escenario: Validar campos requeridos en respuesta de transacción Nequi
    Dado un cliente con email "validacion@test.com"
    Y un monto de 25000 pesos colombianos
    Y un número de teléfono Nequi "3001112233"
    Cuando se crea una transacción con método de pago Nequi
    Entonces la transacción debe ser creada exitosamente
    Y la respuesta debe contener el campo "id"
    Y la respuesta debe contener el campo "status"
    Y la respuesta debe contener el campo "reference"
    Y la respuesta debe contener el campo "amount_in_cents"
    Y la respuesta debe contener el campo "currency"
    Y la respuesta debe contener el campo "payment_method_type"

  @error @validation
  Escenario: Error al crear transacción sin token de aceptación
    Dado un cliente con email "test@test.com"
    Y un monto de 50000 pesos colombianos
    Y un número de teléfono Nequi "3001234567"
    Cuando se intenta crear una transacción sin token de aceptación
    Entonces la transacción debe fallar
    Y se debe recibir un código de error HTTP 400 o 422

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
    Entonces la transacción debe ser rechazada
    Y se debe recibir un error de validación de email

  @error @validation
  Escenario: Error con teléfono Nequi vacío
    Dado un cliente con email "test@test.com"
    Y un monto de 50000 pesos colombianos
    Y un número de teléfono Nequi vacío
    Cuando se crea una transacción con método de pago Nequi
    Entonces la transacción debe fallar
    Y se debe indicar que el número de teléfono es requerido

  @error @validation
  Escenario: Error con teléfono Nequi en formato inválido
    Dado un cliente con email "test@test.com"
    Y un monto de 50000 pesos colombianos
    Y un número de teléfono Nequi "123"
    Cuando se crea una transacción con método de pago Nequi
    Entonces la transacción debe fallar
    Y se debe recibir un error indicando formato de teléfono inválido

  @error @validation
  Escenario: Error sin proporcionar email del cliente
    Dado un monto de 50000 pesos colombianos
    Y un número de teléfono Nequi "3001234567"
    Cuando se intenta crear una transacción sin email de cliente
    Entonces la transacción debe ser rechazada
    Y se debe recibir un mensaje indicando que el email es requerido

  @error @validation
  Escenario: Error sin proporcionar método de pago
    Dado un cliente con email "test@test.com"
    Y un monto de 50000 pesos colombianos
    Cuando se intenta crear una transacción sin especificar método de pago
    Entonces la transacción debe fallar
    Y se debe indicar que el método de pago es requerido

  @boundary
  Escenario: Transacción con monto mínimo permitido
    Dado un cliente con email "test@test.com"
    Y un monto de 1000 pesos colombianos
    Y un número de teléfono Nequi "3001234567"
    Cuando se crea una transacción con método de pago Nequi
    Entonces la transacción debe ser creada exitosamente
    Y el monto de la transacción debe ser 100000 centavos

  @boundary
  Escenario: Transacción con monto alto
    Dado un cliente con email "test@test.com"
    Y un monto de 5000000 pesos colombianos
    Y un número de teléfono Nequi "3001234567"
    Cuando se crea una transacción con método de pago Nequi
    Entonces la transacción debe ser creada exitosamente
    Y el monto de la transacción debe ser 500000000 centavos
