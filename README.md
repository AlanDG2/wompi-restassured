# Wompi API Automation - Screenplay Pattern

Proyecto de automatización de pruebas para la API de Wompi utilizando **Screenplay Pattern**, **Serenity BDD**, **Cucumber** y **REST Assured**.

## 🎯 Descripción del Proyecto

Este proyecto implementa pruebas automatizadas para validar transacciones de pago con el método **Nequi** en la plataforma Wompi. Las pruebas cubren escenarios exitosos (happy path), casos de error y validaciones de borde, utilizando el patrón Screenplay para un diseño altamente expresivo y mantenible.

## 🏗️ Patrón de Diseño: Screenplay Pattern

El proyecto utiliza el **Screenplay Pattern**, un patrón avanzado de automatización que modela las pruebas desde la perspectiva del usuario/actor, haciendo el código más expresivo, mantenible y escalable.

### Conceptos Clave de Screenplay

```
Actor (Comercio Afiliado)
   │
   ├── Abilities (Habilidades)
   │   └── CallAnApi - Capacidad de interactuar con la API de Wompi
   │
   ├── Tasks (Tareas de alto nivel)
   │   ├── GetAcceptanceToken - Obtener token de aceptación
   │   └── CreateNequiTransaction - Crear transacción con Nequi
   │
   ├── Questions (Consultas sobre el estado del sistema)
   │   ├── TheResponse.statusCode()
   │   ├── TheResponse.transactionStatus()
   │   └── TheResponse.transactionId()
   │
   └── Interactions (Interacciones básicas)
       ├── Get.resource()
       └── Post.to()
```

### Ejemplo de Código Screenplay

```java
// El comercio afiliado obtiene el token de aceptación
comercio.attemptsTo(
    GetAcceptanceToken.fromWompi()
);

// El comercio crea una transacción con Nequi
comercio.attemptsTo(
    CreateNequiTransaction.with()
        .acceptanceToken(token)
        .amount(50000)
        .email("cliente@test.com")
        .phone("3001234567")
        .please()
);

// Verificamos que la transacción fue exitosa
comercio.should(
    seeThat("El estado de la transacción",
        TheResponse.transactionStatus(),
        equalTo("PENDING"))
);
```

### Ventajas del Patrón Screenplay

✅ **Alta expresividad**: El código lee como lenguaje natural
✅ **Mantenibilidad**: Cambios en la API solo afectan capas específicas
✅ **Reutilización**: Tasks y Questions son reutilizables entre escenarios
✅ **Escalabilidad**: Fácil agregar nuevos actores, tasks o questions
✅ **Testabilidad**: Cada componente se puede probar de forma aislada
✅ **Reporting**: Serenity genera reportes detallados con screenshots de cada paso

## 🛠️ Tecnologías Utilizadas

| Tecnología | Versión | Propósito |
|------------|---------|-----------|
| **Java** | 17 (LTS) | Lenguaje de programación |
| **Maven** | 3.6+ | Gestión de dependencias y build |
| **Serenity BDD** | 4.0.30 | Framework Screenplay y reportes |
| **Cucumber** | 7.14.0 | BDD con Gherkin |
| **REST Assured** | 5.3.2 | Testing de APIs REST |
| **JUnit** | 5.10.0 | Runner de pruebas |
| **Gson** | 2.10.1 | Serialización JSON |
| **AssertJ** | 3.24.2 | Assertions fluidas |

## 📁 Estructura del Proyecto

```
wompi-automation-screenplay/
├── src/
│   ├── main/
│   │   └── java/com/wompi/
│   │       ├── abilities/
│   │       │   └── CallWompiApi.java         # Habilidades del Actor
│   │       ├── config/
│   │       │   └── WompiConfig.java          # Configuración centralizada
│   │       ├── models/
│   │       │   ├── TransactionRequest.java   # Modelo de transacción (Builder)
│   │       │   └── PaymentMethod.java        # Modelo de método de pago
│   │       ├── tasks/
│   │       │   ├── GetAcceptanceToken.java   # Task: Obtener token
│   │       │   ├── CreateNequiTransaction.java # Task: Crear transacción
│   │       │   └── CreateTransactionWithoutToken.java # Task: Caso de error
│   │       └── questions/
│   │           └── TheResponse.java          # Questions sobre respuestas API
│   └── test/
│       ├── java/com/wompi/
│       │   ├── runners/
│       │   │   └── CucumberTestSuite.java    # Runner Cucumber + Serenity
│       │   └── stepdefinitions/
│       │       └── NequiTransactionSteps.java # Step Definitions
│       └── resources/
│           ├── features/nequi/
│           │   └── nequi_transactions.feature # Escenarios BDD (13 escenarios)
│           └── serenity.properties           # Configuración Serenity
├── pom.xml                                    # Configuración Maven
├── README.md                                  # Este archivo
└── .gitignore                                 # Archivos ignorados por Git
```

## ⚙️ Requisitos Previos

- **Java 17 o superior** (LTS)
- **Maven 3.6+**
- Conexión a Internet (para acceder a la API de Wompi en ambiente sandbox)

## 🚀 Instalación

### 1. Clonar el repositorio

```bash
git clone https://github.com/AlanDG2/wompi-restassured.git
cd wompi-restassured
```

### 2. Instalar dependencias

```bash
mvn clean install -DskipTests
```

## ▶️ Ejecución de Pruebas

### Ejecutar todas las pruebas

```bash
mvn clean verify
```

### Ejecutar pruebas por tags

```bash
# Solo pruebas de smoke
mvn verify -Dcucumber.filter.tags="@smoke"

# Solo happy path
mvn verify -Dcucumber.filter.tags="@happy_path"

# Solo casos de error
mvn verify -Dcucumber.filter.tags="@error"

# Solo boundary tests
mvn verify -Dcucumber.filter.tags="@boundary"
```

### Ejecutar en modo desarrollo (sin reportes pesados)

```bash
mvn test
```

## 📊 Reportes

### Reporte Serenity (Recomendado)

Después de ejecutar `mvn clean verify`, el reporte interactivo de Serenity se genera en:

```
target/site/serenity/index.html
```

**Abrir reporte:**

```bash
# Windows
start target/site/serenity/index.html

# Mac/Linux
open target/site/serenity/index.html
```

El reporte Serenity incluye:
- ✅ Resultados detallados de cada escenario
- 📸 Screenshots de cada paso
- 📈 Estadísticas de cobertura
- 🔍 Trazabilidad de requirements
- ⏱️ Tiempos de ejecución

### Reportes Cucumber

También se generan reportes Cucumber en:

- **HTML**: `target/cucumber-reports/cucumber.html`
- **JSON**: `target/cucumber-reports/cucumber.json`
- **XML**: `target/cucumber-reports/cucumber.xml`

## 📝 Escenarios de Prueba

### Total: 13 Escenarios

#### ✅ Happy Path (3 escenarios)

1. Crear transacción exitosa con Nequi y monto válido
2. Crear transacción con referencia personalizada
3. Validar campos requeridos en respuesta

#### ❌ Casos de Error (8 escenarios)

4. Error sin token de aceptación
5. Error con monto inválido (0 pesos)
6. Error con monto negativo
7. Error con email inválido
8. Error con teléfono vacío
9. Error con teléfono en formato inválido
10. Error sin email de cliente
11. Error sin método de pago

#### 🎯 Boundary Tests (2 escenarios)

12. Transacción con monto mínimo (1,000 pesos)
13. Transacción con monto alto (5,000,000 pesos)

## 🏛️ Arquitectura Screenplay - Desglose

### 1. Actors (Actores)

```java
Actor comercio = Actor.named("Comercio Afiliado");
comercio.whoCan(CallAnApi.at(WompiConfig.getBaseUrl()));
```

Los Actors representan a los usuarios del sistema. En este caso, el "Comercio Afiliado" que interactúa con la API de Wompi.

### 2. Abilities (Habilidades)

```java
public class CallWompiApi implements Ability {
    // Permite al Actor interactuar con la API de Wompi
}
```

Las Abilities representan las capacidades que tiene un Actor.

### 3. Tasks (Tareas)

```java
public class CreateNequiTransaction implements Task {
    @Override
    public <T extends Actor> void performAs(T actor) {
        // Lógica de negocio para crear transacción
    }
}
```

Las Tasks representan acciones de negocio de alto nivel.

### 4. Questions (Preguntas)

```java
public class TheResponse {
    public static Question<Integer> statusCode() {
        return actor -> SerenityRest.lastResponse().getStatusCode();
    }
}
```

Las Questions permiten consultar el estado del sistema.

### 5. Interactions (Interacciones)

```java
actor.attemptsTo(
    Post.to("/transactions").with(request -> request.body(transaction))
);
```

Las Interactions son acciones básicas de bajo nivel (provistas por Serenity).

## 🔧 Configuración

### Archivo: serenity.properties

```properties
# Configuración de Wompi
wompi.base.url=https://api-sandbox.co.uat.wompi.dev/v1
wompi.public.key=pub_stagtest_g2u0HQd3ZMh05hsSgTS2lUV8t3s4mOt7
wompi.private.key=prv_stagtest_5i0ZGIGiFcDQifYsXxvsny7Y37tKqFWg

# Configuración de Serenity
serenity.project.name=Wompi API Automation - Screenplay Pattern
serenity.logging=VERBOSE
```

**IMPORTANTE:** Este archivo contiene credenciales de ambiente de pruebas (sandbox). No usar en producción.

## 🧪 Ejemplo de Ejecución

```bash
$ mvn clean verify

[INFO] -------------------------------------------------------
[INFO] SERENITY TESTS
[INFO] -------------------------------------------------------
[INFO]
[INFO] Test Results:
[INFO]
[INFO] Tests run: 13, Failures: 0, Errors: 0, Skipped: 0
[INFO]
[INFO] SERENITY REPORTS
[INFO]   - Full Report: target/site/serenity/index.html
[INFO]
[INFO] BUILD SUCCESS
```

## 🐛 Troubleshooting

### Error: "Cannot find serenity.properties"

Asegúrate de que el archivo existe en `src/test/resources/serenity.properties`

### Error: Connection timeout

Verifica:
1. Conexión a Internet
2. URL de Wompi accesible: `https://api-sandbox.co.uat.wompi.dev/v1`

### Tests no se ejecutan

```bash
# Limpiar y recompilar
mvn clean install

# Ejecutar con modo verbose
mvn verify -X
```

### Reportes Serenity no se generan

```bash
# Ejecutar el goal específico de Serenity
mvn serenity:aggregate
```

## 📚 Buenas Prácticas Implementadas

### 1. Builder Pattern

```java
TransactionRequest transaction = TransactionRequest.builder()
    .withAcceptanceToken(token)
    .withAmountInPesos(50000)
    .withCustomerEmail("test@test.com")
    .build();
```

### 2. Factory Methods

```java
PaymentMethod nequi = PaymentMethod.nequi("3001234567");
```

### 3. Fluent Assertions

```java
comercio.should(
    seeThat("El estado", TheResponse.transactionStatus(), equalTo("PENDING"))
);
```

### 4. Configuración Externalizada

Todas las configuraciones están en `serenity.properties`, facilitando cambios de ambiente.

### 5. Logging Descriptivo

Serenity automáticamente genera logs detallados de cada step.

### 6. Separación de Responsabilidades

- **Models**: Estructuras de datos
- **Tasks**: Lógica de negocio
- **Questions**: Consultas de estado
- **Steps**: Orquestación de escenarios

## 🔮 Escalabilidad Futura

### Agregar nuevo método de pago (PSE)

1. Crear `PaymentMethod.pse()`
2. Crear `CreatePSETransaction` Task
3. Crear `pse_transactions.feature`
4. Implementar `PSETransactionSteps`

### Integrar con CI/CD

```yaml
# .github/workflows/tests.yml
name: Run Tests
on: [push, pull_request]
jobs:
  test:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v2
      - name: Set up JDK 17
        uses: actions/setup-java@v2
        with:
          java-version: '17'
      - name: Run tests
        run: mvn clean verify
      - name: Publish Serenity Report
        uses: actions/upload-artifact@v2
        with:
          name: serenity-report
          path: target/site/serenity
```

### Agregar validación de schemas JSON

```java
comercio.should(
    seeThatResponse(response ->
        response.body(matchesJsonSchemaInClasspath("schemas/transaction.json"))
    )
);
```

## 📖 Documentación de Referencia

- [Serenity BDD](https://serenity-bdd.info/)
- [Screenplay Pattern](https://serenity-bdd.github.io/theserenitybook/latest/serenity-screenplay.html)
- [Wompi API Docs](https://docs.wompi.co/docs/colombia/inicio-rapido/)
- [Cucumber](https://cucumber.io/docs/cucumber/)
- [REST Assured](https://rest-assured.io/)

## 👨‍💻 Autor

Proyecto desarrollado como parte del reto técnico de automatización de Wompi.

## 📄 Licencia

Este proyecto es solo para fines educativos y de evaluación técnica.

---

## 🎓 Aprendizajes del Patrón Screenplay

### Comparación con Page Object Model

| Aspecto | Page Object | Screenplay |
|---------|-------------|------------|
| Abstracción | Media | Alta |
| Expresividad | Buena | Excelente |
| Reutilización | Buena | Excelente |
| Curva de aprendizaje | Baja | Media |
| Mantenibilidad | Buena | Excelente |
| Reporting | Básico | Avanzado (Serenity) |

### Cuándo usar Screenplay

✅ Proyectos complejos con múltiples actores
✅ Cuando se necesitan reportes detallados para stakeholders
✅ Equipos que valoran código expresivo y mantenible
✅ Proyectos de larga duración que requieren escalabilidad

---

**¡Gracias por revisar este proyecto!** 🚀
