# Guía para la Presentación Técnica (5 minutos)

## Estructura de la Presentación Review - Screenplay Pattern

---

### Slide 1: Introducción (30 segundos)

**Título:** Automatización API Wompi - Screenplay Pattern + Serenity BDD

**Puntos clave:**
- Proyecto de testing automatizado para transacciones Nequi
- **Patrón Screenplay** (avanzado, expresivo, mantenible)
- Java 17 + Serenity BDD + Cucumber + REST Assured
- 13 escenarios de prueba (happy path + errores + boundary)

**Frase de apertura:**
"Desarrollé un framework de automatización para Wompi usando el patrón Screenplay, que modela las pruebas desde la perspectiva del usuario, haciendo el código altamente expresivo y mantenible."

---

### Slide 2: ¿Por qué Screenplay Pattern? (1 minuto)

**Comparación rápida:**

| Aspecto | Page Object | **Screenplay** |
|---------|-------------|----------------|
| Expresividad | Buena | **Excelente** ✨ |
| Mantenibilidad | Buena | **Excelente** ✨ |
| Reporting | Básico | **Avanzado** (Serenity) 📊 |
| Escalabilidad | Buena | **Excelente** ✨ |

**Ventajas Clave:**
- ✅ Código que lee como lenguaje natural
- ✅ Separación de responsabilidades perfecta
- ✅ Reutilización extrema de componentes
- ✅ Reportes visuales impresionantes con Serenity

**Ejemplo de expresividad:**
```java
// Screenplay es extremadamente expresivo
comercio.attemptsTo(
    CreateNequiTransaction.with()
        .amount(50000)
        .email("test@test.com")
        .phone("3001234567")
        .please()
);

comercio.should(
    seeThat("El estado", TheResponse.transactionStatus(), equalTo("PENDING"))
);
```

---

### Slide 3: Arquitectura Screenplay (1.5 minutos)

**Diagrama de Capas:**

```
Feature Files (Gherkin)
         ↓
  Step Definitions
         ↓
    🎭 ACTOR (Comercio Afiliado)
         │
    ┌────┴────┬──────────┬────────────┐
    │         │          │            │
Abilities   Tasks    Questions   Interactions
    │         │          │            │
    └────┬────┴──────────┴────────────┘
         ↓
    Wompi API
```

**Componentes Clave:**

1. **Actor** (Comercio Afiliado)
   - Representa al usuario del sistema
   - Ejecuta Tasks y hace Questions

2. **Abilities** (Habilidades)
   ```java
   comercio.whoCan(CallAnApi.at("https://api.wompi.dev"))
   ```
   - Capacidades del Actor (llamar APIs, usar UIs, etc.)

3. **Tasks** (Tareas de negocio)
   ```java
   GetAcceptanceToken.fromWompi()
   CreateNequiTransaction.with()...
   ```
   - Acciones de alto nivel
   - Encapsulan lógica de negocio

4. **Questions** (Consultas)
   ```java
   TheResponse.statusCode()
   TheResponse.transactionStatus()
   ```
   - Verifican estado del sistema

5. **Interactions** (Interacciones básicas)
   ```java
   Get.resource(), Post.to()
   ```
   - Acciones técnicas de bajo nivel

**Por qué esta arquitectura:**
- 📦 Cada capa tiene responsabilidad única
- 🔄 Componentes reutilizables
- 🛠️ Fácil mantenimiento
- 📈 Escala sin problemas

---

### Slide 4: Diseño de Escenarios - 13 Casos de Prueba (1.5 minutos)

**Cobertura Completa:**

| Categoría | # | Escenarios |
|-----------|---|------------|
| **Happy Path** | 3 | ✅ Transacción exitosa<br>✅ Referencia custom<br>✅ Validación campos |
| **Errores** | 8 | ❌ Sin token<br>❌ Monto 0/negativo<br>❌ Email inválido<br>❌ Teléfono vacío/inválido<br>❌ Sin email/método pago |
| **Boundary** | 2 | 🎯 Monto mínimo (1K)<br>🎯 Monto alto (5M) |
| **TOTAL** | **13** | **Cobertura completa** |

**Ejemplo de Feature File (Gherkin):**
```gherkin
@smoke @happy_path
Escenario: Crear transacción exitosa con Nequi
  Dado que el sistema está configurado
  Y el token de aceptación ha sido obtenido
  Dado un cliente con email "test@test.com"
  Y un monto de 50000 pesos colombianos
  Y un número de teléfono Nequi "3001234567"
  Cuando se crea una transacción con método de pago Nequi
  Entonces la transacción debe ser creada exitosamente
  Y el estado de la transacción debe ser "PENDING"
```

**Aspectos Validados:**
- ✅ Códigos HTTP (201, 400, 422)
- ✅ Estados de transacción (PENDING, etc.)
- ✅ Estructura de respuesta JSON
- ✅ Mensajes de error descriptivos
- ✅ Campos requeridos y opcionales

---

### Slide 5: Demo en Vivo y Reportes (30 segundos)

**Comandos de Ejecución:**

```bash
# Ejecutar todas las pruebas
mvn clean verify

# Solo smoke tests
mvn verify -Dcucumber.filter.tags="@smoke"

# Ver reporte Serenity (interactivo, hermoso)
open target/site/serenity/index.html
```

**Mostrar en pantalla:**

1. **Terminal**: Ejecución de `mvn verify`
   - Logs de cada step
   - Resultado: 13 tests passed ✅

2. **Reporte Serenity** (si hay tiempo):
   - Dashboard con estadísticas
   - Drill-down de cada escenario
   - Screenshots de cada paso
   - Tiempos de ejecución

**Evidencias:**
- ✅ Todos los tests pasando
- 📊 Reporte visual profesional
- 📝 Trazabilidad completa

---

## Puntos Adicionales (Si sobra tiempo)

### Estructura del Proyecto

```
wompi-automation-screenplay/
├── src/main/java/com/wompi/
│   ├── abilities/    ← Habilidades del Actor
│   ├── tasks/        ← Tareas de negocio
│   ├── questions/    ← Consultas de estado
│   └── models/       ← DTOs con Builder
└── src/test/
    ├── java/stepdefinitions/  ← Orquestación
    └── resources/features/    ← Gherkin BDD
```

### Buenas Prácticas Implementadas

1. **Builder Pattern**
   ```java
   TransactionRequest.builder()
       .withAcceptanceToken(token)
       .withAmountInPesos(50000)
       .build();
   ```

2. **Factory Methods**
   ```java
   PaymentMethod.nequi("3001234567")
   ```

3. **Fluent Assertions**
   ```java
   seeThat(TheResponse.statusCode(), equalTo(201))
   ```

4. **Configuración Externalizada**
   - `serenity.properties` para todas las configs
   - Fácil cambio de ambientes

### Escalabilidad

**Agregar PSE es trivial:**
1. `PaymentMethod.pse(...)`
2. `CreatePSETransaction` Task
3. `pse_transactions.feature`
4. Reutilizar Questions existentes

---

## Tips para la Presentación

### Preparación (Antes de presentar)

```bash
# 1. Compilar proyecto
cd wompi-automation-screenplay
mvn clean install -DskipTests

# 2. Ejecutar tests para generar reportes
mvn clean verify

# 3. Tener abierto en el navegador
target/site/serenity/index.html
```

### Qué mostrar en pantalla

**Pantalla 1: IDE (IntelliJ/VSCode)**
- Estructura de carpetas (10 seg)
- Feature file (15 seg)
- Una Task (CreateNequiTransaction) (15 seg)
- Una Question (TheResponse) (10 seg)

**Pantalla 2: Terminal**
- Ejecutar `mvn verify -Dcucumber.filter.tags="@smoke"` (30 seg)
- Mostrar logs de ejecución

**Pantalla 3: Browser**
- Reporte Serenity interactivo (30 seg)
- Dashboard → Scenario details → Steps

### Timing Estricto

| Sección | Tiempo | Acumulado |
|---------|--------|-----------|
| Intro | 0:30 | 0:30 |
| Why Screenplay | 1:00 | 1:30 |
| Arquitectura | 1:30 | 3:00 |
| Escenarios | 1:30 | 4:30 |
| Demo | 0:30 | 5:00 |

### Frases Clave

- "Implementé el patrón **Screenplay**, que es más expresivo que Page Object"
- "El código lee como **lenguaje natural**: 'el comercio intenta crear transacción'"
- "**13 escenarios** cubren happy path, errores y casos límite"
- "**Serenity BDD** genera reportes visuales impresionantes automáticamente"
- "La arquitectura es **altamente escalable**: agregar PSE sería trivial"
- "Separación de responsabilidades perfecta: **Features → Steps → Tasks → Questions**"

---

## Preguntas Frecuentes - Preparar Respuestas

### Q: ¿Por qué Screenplay en vez de Page Object?

**A:** Screenplay es la evolución natural de Page Object. Ofrece:
- Mayor expresividad (código lee como lenguaje natural)
- Mejor separación de responsabilidades (Actors, Tasks, Questions)
- Reportes automáticos avanzados con Serenity
- Reutilización extrema de componentes

Para proyectos simples, Page Object es suficiente. Para proyectos complejos o de larga duración, Screenplay es superior.

### Q: ¿Es Screenplay más difícil de aprender?

**A:** Tiene una curva de aprendizaje ligeramente más alta, pero:
- Los conceptos son intuitivos (Actor, Task, Question)
- Una vez aprendido, el código es más fácil de escribir y mantener
- La inversión inicial se recupera rápidamente en mantenibilidad

### Q: ¿Cómo agregarías PSE a este proyecto?

**A:** Muy fácil gracias a Screenplay:
1. Agregar `PaymentMethod.pse(bank, userType)`
2. Crear `CreatePSETransaction` Task (copiar y adaptar de Nequi)
3. Crear `pse_transactions.feature` con escenarios
4. Reutilizar todas las Questions existentes
5. Los Steps serían casi idénticos

Tiempo estimado: 1-2 horas para PSE completo.

### Q: ¿Cómo integrarías esto en CI/CD?

**A:** Serenity está listo para CI/CD:

```yaml
# GitHub Actions ejemplo
- name: Run tests
  run: mvn clean verify
- name: Publish Serenity Report
  uses: actions/upload-artifact@v2
  with:
    name: serenity-report
    path: target/site/serenity
```

### Q: ¿Qué pasa si la API de Wompi cambia?

**A:** Gracias a Screenplay, el impacto es mínimo:
- Cambios en endpoints: Solo actualizar Tasks
- Cambios en response: Solo actualizar Questions
- Features y Steps NO cambian
- Recompilamos y listo

### Q: ¿Por qué Serenity BDD?

**A:** Serenity es el framework líder para Screenplay:
- Implementación oficial del patrón
- Reportes visuales impresionantes
- Integración perfecta con Cucumber
- Comunidad activa y bien documentado
- Usado por empresas Fortune 500

---

## Checklist Pre-Presentación

- [ ] Proyecto compila sin errores (`mvn clean install`)
- [ ] Tests pasan (`mvn clean verify`)
- [ ] Reporte Serenity generado y funcional
- [ ] IDE abierto con código visible
- [ ] Terminal lista para comandos
- [ ] Browser con reporte Serenity abierto
- [ ] README.md revisado
- [ ] ARQUITECTURA_SCREENPLAY.md revisado
- [ ] Conocer bien los 5 componentes de Screenplay
- [ ] Practicar timing (cronómetro)
- [ ] Tener backup: screenshots de reporte Serenity

---

## Ejemplo de Narrativa Completa (5 minutos)

### Minuto 0-0:30: Intro

"Buenos días. Desarrollé un framework de automatización para la API de Wompi usando el **patrón Screenplay** con Serenity BDD. Automaticé transacciones con Nequi, cubriendo 13 escenarios entre happy path, casos de error y boundary tests."

### Minuto 0:30-1:30: Why Screenplay

"Elegí Screenplay porque es la evolución de Page Object. *[Mostrar comparación]*. Fíjense cómo el código es extremadamente expresivo: *[Mostrar código ejemplo]*. Esto dice literalmente 'el comercio intenta crear una transacción con estos datos'. No hay ambigüedad."

### Minuto 1:30-3:00: Arquitectura

"La arquitectura tiene 5 capas bien definidas. *[Mostrar diagrama]*. Tenemos un **Actor** (el comercio afiliado) que tiene **Abilities** (puede llamar a la API). El Actor ejecuta **Tasks** de alto nivel como 'obtener token' o 'crear transacción'. Hace **Questions** para verificar el estado, y usa **Interactions** básicas provistas por Serenity. *[Mostrar código de cada capa rapidito]*."

### Minuto 3:00-4:30: Escenarios

"Diseñé 13 escenarios de prueba. *[Mostrar tabla]*. 3 happy path, 8 casos de error y 2 boundary tests. Esto cubre validaciones de códigos HTTP, estados de transacción, manejo de errores, y casos límite. *[Mostrar feature file]* Los escenarios están en Gherkin, legibles por stakeholders no técnicos."

### Minuto 4:30-5:00: Demo

"Ejecuto las pruebas. *[Correr mvn verify]*. Ven los logs de cada paso. Todos los tests pasan. *[Abrir reporte Serenity]*. Serenity genera este reporte interactivo automáticamente con el estado de cada escenario, tiempos de ejecución, y trazabilidad completa. El proyecto está listo para CI/CD y es altamente escalable."

**Cierre:**
"Gracias. ¿Preguntas?"

---

**¡Éxito en tu presentación!** 🚀
