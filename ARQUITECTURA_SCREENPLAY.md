# Arquitectura Screenplay - Wompi Automation

## 📐 Visión General del Patrón Screenplay

El **Screenplay Pattern** es un patrón de diseño avanzado para automatización de pruebas que modela el comportamiento del sistema desde la perspectiva de los actores (usuarios) que interactúan con él.

### Principios Fundamentales

1. **Actor-Centric**: Todo gira alrededor de los Actores y lo que pueden hacer
2. **Task-Oriented**: Las acciones se modelan como tareas de negocio
3. **Question-Driven**: Las verificaciones se hacen mediante preguntas
4. **Layered Architecture**: Separación clara de responsabilidades

## 🏗️ Capas de la Arquitectura

```
┌─────────────────────────────────────────────────────────────┐
│                    FEATURE FILES (Gherkin)                   │
│         Escenarios de negocio en lenguaje natural            │
└────────────────────┬────────────────────────────────────────┘
                     │
                     ▼
┌─────────────────────────────────────────────────────────────┐
│                   STEP DEFINITIONS                           │
│      Orquestan las interacciones del Actor                   │
│      (NequiTransactionSteps.java)                            │
└────────────────────┬────────────────────────────────────────┘
                     │
                     ▼
┌─────────────────────────────────────────────────────────────┐
│                        ACTOR                                 │
│              (Comercio Afiliado)                             │
│                                                              │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐      │
│  │  ABILITIES   │  │    TASKS     │  │  QUESTIONS   │      │
│  └──────────────┘  └──────────────┘  └──────────────┘      │
└─────────────────────┬───────────────────────────────────────┘
                      │
                      ▼
┌─────────────────────────────────────────────────────────────┐
│                     INTERACTIONS                             │
│           (Get, Post - Serenity REST)                        │
└────────────────────┬────────────────────────────────────────┘
                     │
                     ▼
┌─────────────────────────────────────────────────────────────┐
│                    WOMPI REST API                            │
│        https://api-sandbox.co.uat.wompi.dev/v1              │
└─────────────────────────────────────────────────────────────┘
```

## 🎭 Componentes Screenplay

### 1. Actors (Actores)

**Concepto**: Representan a los usuarios/sistemas que interactúan con la aplicación.

**Implementación**:
```java
Actor comercio = Actor.named("Comercio Afiliado");
comercio.whoCan(CallAnApi.at(WompiConfig.getBaseUrl()));
```

**Responsabilidades**:
- Ejecutar Tasks
- Hacer Questions
- Poseer Abilities

**Archivo**: `NequiTransactionSteps.java:28`

---

### 2. Abilities (Habilidades)

**Concepto**: Capacidades que tiene un Actor para interactuar con el sistema.

**Implementación**:
```java
public class CallWompiApi implements Ability {
    private final String baseUrl;

    public static Ability toInteractWithWompiApi() {
        return CallAnApi.at(WompiConfig.getBaseUrl());
    }
}
```

**Responsabilidades**:
- Proveer acceso a sistemas externos (APIs, UIs, DBs)
- Mantener estado específico del Actor

**Archivo**: `src/main/java/com/wompi/abilities/CallWompiApi.java`

**Ejemplo de uso**:
```java
comercio.whoCan(CallAnApi.at("https://api.wompi.dev/v1"));
```

---

### 3. Tasks (Tareas)

**Concepto**: Acciones de alto nivel que un Actor puede realizar. Representan flujos de negocio.

**Implementación**:
```java
public class CreateNequiTransaction implements Task {
    @Override
    public <T extends Actor> void performAs(T actor) {
        TransactionRequest transaction = TransactionRequest.builder()
            .withAcceptanceToken(acceptanceToken)
            .withAmountInPesos(amountInPesos)
            .withNequiPayment(phoneNumber)
            .build();

        actor.attemptsTo(
            Post.to("/transactions")
                .with(request -> request.body(transaction))
        );
    }
}
```

**Tasks del Proyecto**:

| Task | Descripción | Archivo |
|------|-------------|---------|
| `GetAcceptanceToken` | Obtiene el token de aceptación de Wompi | `tasks/GetAcceptanceToken.java` |
| `CreateNequiTransaction` | Crea una transacción con Nequi | `tasks/CreateNequiTransaction.java` |
| `CreateTransactionWithoutToken` | Caso de error: transacción sin token | `tasks/CreateTransactionWithoutToken.java` |

**Builder Pattern para Tasks**:
```java
comercio.attemptsTo(
    CreateNequiTransaction.with()
        .acceptanceToken(token)
        .amount(50000)
        .email("test@test.com")
        .phone("3001234567")
        .please()
);
```

---

### 4. Questions (Preguntas)

**Concepto**: Consultas sobre el estado del sistema. Permiten al Actor verificar condiciones.

**Implementación**:
```java
public class TheResponse {
    public static Question<Integer> statusCode() {
        return actor -> SerenityRest.lastResponse().getStatusCode();
    }

    public static Question<String> transactionStatus() {
        return actor -> SerenityRest.lastResponse()
            .jsonPath()
            .getString("data.status");
    }
}
```

**Questions del Proyecto**:

| Question | Retorna | Descripción |
|----------|---------|-------------|
| `statusCode()` | Integer | Código HTTP de la respuesta |
| `transactionStatus()` | String | Estado de la transacción |
| `transactionId()` | String | ID de la transacción |
| `redirectUrl()` | String | URL de redirección |
| `amountInCents()` | Integer | Monto en centavos |
| `reference()` | String | Referencia de la transacción |
| `hasField(String)` | Boolean | Si existe un campo específico |
| `acceptanceToken()` | String | Token de aceptación |

**Archivo**: `src/main/java/com/wompi/questions/TheResponse.java`

**Uso**:
```java
comercio.should(
    seeThat("El estado de la transacción",
        TheResponse.transactionStatus(),
        equalTo("PENDING"))
);
```

---

### 5. Interactions (Interacciones)

**Concepto**: Acciones básicas de bajo nivel con el sistema.

**Implementación** (provista por Serenity):
```java
Get.resource("/merchants/" + publicKey)
Post.to("/transactions").with(request -> request.body(data))
```

**Interacciones Disponibles** (Serenity REST):
- `Get.resource()`
- `Post.to()`
- `Put.to()`
- `Delete.from()`
- `Patch.to()`

---

### 6. Models (Modelos)

**Concepto**: Representan las estructuras de datos del dominio.

**Implementación con Builder Pattern**:
```java
public class TransactionRequest {
    private String acceptanceToken;
    private Integer amountInCents;
    private String customerEmail;
    private PaymentMethod paymentMethod;

    public static class Builder {
        public Builder withAcceptanceToken(String token) { ... }
        public Builder withAmountInPesos(Integer pesos) { ... }
        public TransactionRequest build() { ... }
    }
}
```

**Modelos del Proyecto**:

| Modelo | Descripción | Archivo |
|--------|-------------|---------|
| `TransactionRequest` | Request para crear transacción | `models/TransactionRequest.java` |
| `PaymentMethod` | Método de pago (Nequi, PSE, etc) | `models/PaymentMethod.java` |

---

## 🔄 Flujo de Ejecución

### Ejemplo: Crear transacción exitosa con Nequi

```gherkin
Escenario: Crear transacción exitosa con Nequi
  Dado que el sistema está configurado
  Y el token de aceptación ha sido obtenido
  Dado un cliente con email "test@test.com"
  Y un monto de 50000 pesos
  Y un número de teléfono Nequi "3001234567"
  Cuando se crea una transacción con método de pago Nequi
  Entonces la transacción debe ser creada exitosamente
  Y el estado debe ser "PENDING"
```

### Flujo en Código:

```
1. STEP DEFINITION (NequiTransactionSteps.java)
   │
   ├─► @Dado("que el sistema está configurado")
   │   └─► Inicializa Actor
   │       comercio = Actor.named("Comercio Afiliado")
   │       comercio.whoCan(CallAnApi.at(baseUrl))
   │
   ├─► @Y("el token de aceptación ha sido obtenido")
   │   └─► comercio.attemptsTo(
   │           GetAcceptanceToken.fromWompi()  ◄──── TASK
   │       )
   │       acceptanceToken = TheResponse.acceptanceToken()
   │                         .answeredBy(comercio)  ◄──── QUESTION
   │
   ├─► @Cuando("se crea una transacción...")
   │   └─► comercio.attemptsTo(
   │           CreateNequiTransaction.with()  ◄──── TASK
   │               .acceptanceToken(token)
   │               .amount(50000)
   │               .email("test@test.com")
   │               .phone("3001234567")
   │               .please()
   │       )
   │       │
   │       └─► DENTRO DE LA TASK:
   │           actor.attemptsTo(
   │               Post.to("/transactions")  ◄──── INTERACTION
   │                   .with(request -> request.body(transaction))
   │           )
   │
   └─► @Entonces("la transacción debe ser creada...")
       └─► comercio.should(
               seeThatResponse(response ->
                   response.statusCode(201))  ◄──── ASSERTION
           )
           comercio.should(
               seeThat(TheResponse.transactionStatus(),  ◄──── QUESTION
                   equalTo("PENDING"))
           )
```

---

## 📊 Separación de Responsabilidades

### Capa 1: Feature Files (BDD)
**Responsabilidad**: Definir WHAT (qué se prueba)
**Lenguaje**: Gherkin (legible por stakeholders)
**Ubicación**: `src/test/resources/features/`

### Capa 2: Step Definitions
**Responsabilidad**: Orquestar HOW (cómo se prueba)
**Lenguaje**: Java
**Ubicación**: `src/test/java/com/wompi/stepdefinitions/`

### Capa 3: Tasks
**Responsabilidad**: Encapsular lógica de negocio
**Lenguaje**: Java (expresivo, fluido)
**Ubicación**: `src/main/java/com/wompi/tasks/`

### Capa 4: Questions
**Responsabilidad**: Consultar estado del sistema
**Lenguaje**: Java
**Ubicación**: `src/main/java/com/wompi/questions/`

### Capa 5: Interactions
**Responsabilidad**: Acciones técnicas de bajo nivel
**Lenguaje**: Java (Serenity REST)
**Ubicación**: Provistas por framework

### Capa 6: Models
**Responsabilidad**: Representar estructuras de datos
**Lenguaje**: Java (POJOs con Builder)
**Ubicación**: `src/main/java/com/wompi/models/`

---

## 🎯 Beneficios de esta Arquitectura

### 1. Alta Expresividad
```java
// Código Screenplay lee como lenguaje natural
comercio.attemptsTo(GetAcceptanceToken.fromWompi());
comercio.should(seeThat(TheResponse.statusCode(), equalTo(200)));
```

### 2. Mantenibilidad
- Cambios en la API solo afectan Tasks/Questions
- Steps permanecen estables
- Features no cambian

### 3. Reutilización
- Tasks son reutilizables entre escenarios
- Questions se usan en múltiples assertions
- Abilities se comparten entre Actors

### 4. Testabilidad
- Cada componente se puede testear aisladamente
- Mocks/Stubs fáciles de implementar

### 5. Reporting Avanzado
Serenity genera reportes con:
- Cada step ejecutado
- Screenshots de estado
- Tiempos de ejecución
- Trazabilidad

---

## 🔍 Comparación con Page Object Model

| Aspecto | Page Object | Screenplay |
|---------|-------------|------------|
| **Abstracción** | Media (Pages) | Alta (Actor + Tasks) |
| **Expresividad** | `page.createTransaction()` | `actor.attemptsTo(CreateTransaction.with()...)` |
| **Separación** | Page ↔ Test | Actor → Task → Interaction |
| **Reutilización** | Métodos de Page | Tasks completas |
| **Estado** | En Page Objects | En Actor (Abilities) |
| **Reporting** | Básico | Avanzado (Serenity) |
| **Curva aprendizaje** | Baja | Media |
| **Escalabilidad** | Buena | Excelente |

---

## 📁 Mapa de Archivos

```
wompi-automation-screenplay/
├── src/main/java/com/wompi/
│   ├── abilities/
│   │   └── CallWompiApi.java              ← Habilidad del Actor
│   ├── config/
│   │   └── WompiConfig.java               ← Configuración
│   ├── models/
│   │   ├── TransactionRequest.java        ← Modelo (Builder)
│   │   └── PaymentMethod.java             ← Modelo (Factory)
│   ├── tasks/
│   │   ├── GetAcceptanceToken.java        ← Task nivel 1
│   │   ├── CreateNequiTransaction.java    ← Task nivel 1
│   │   └── CreateTransactionWithoutToken.java ← Task (error)
│   └── questions/
│       └── TheResponse.java               ← Questions (todas)
│
└── src/test/java/com/wompi/
    ├── runners/
    │   └── CucumberTestSuite.java         ← Runner
    └── stepdefinitions/
        └── NequiTransactionSteps.java     ← Step Definitions
```

---

## 🚀 Extensibilidad

### Agregar nuevo método de pago (PSE)

1. **Modelo**:
```java
// PaymentMethod.java
public static PaymentMethod pse(String bank, String userType) {
    return new PaymentMethod("PSE", bank, userType);
}
```

2. **Task**:
```java
public class CreatePSETransaction implements Task {
    // Similar a CreateNequiTransaction
}
```

3. **Feature**:
```gherkin
# pse_transactions.feature
Escenario: Crear transacción con PSE
```

4. **Steps**:
```java
// Reutilizar la mayoría de steps existentes
```

### Agregar nuevo Actor

```java
Actor cliente = Actor.named("Cliente Final");
cliente.whoCan(CallAnApi.at(clientAppUrl));
```

---

## 📚 Referencias

- [Serenity Screenplay Tutorial](https://serenity-bdd.github.io/theserenitybook/latest/serenity-screenplay.html)
- [Screenplay Pattern Explained](https://www.infoq.com/articles/Beyond-Page-Objects-Test-Automation-Serenity-Screenplay/)
- [Serenity BDD Documentation](https://serenity-bdd.info/)

---

**Este documento describe la arquitectura Screenplay implementada en el proyecto Wompi Automation.**
