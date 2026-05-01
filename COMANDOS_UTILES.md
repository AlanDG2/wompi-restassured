# Comandos Útiles - Wompi Automation Screenplay

## 🚀 Comandos de Ejecución

### Compilar el proyecto

```bash
# Compilar sin ejecutar tests
mvn clean compile

# Compilar e instalar (incluye tests)
mvn clean install

# Compilar saltando tests
mvn clean install -DskipTests
```

### Ejecutar Pruebas

```bash
# Ejecutar TODAS las pruebas y generar reportes Serenity
mvn clean verify

# Ejecutar solo tests (sin reportes pesados)
mvn clean test

# Ejecutar con logs detallados
mvn clean verify -X
```

### Ejecutar por Tags

```bash
# Solo tests de smoke
mvn verify -Dcucumber.filter.tags="@smoke"

# Solo happy path
mvn verify -Dcucumber.filter.tags="@happy_path"

# Solo casos de error
mvn verify -Dcucumber.filter.tags="@error"

# Solo boundary tests
mvn verify -Dcucumber.filter.tags="@boundary"

# Solo tests de Nequi
mvn verify -Dcucumber.filter.tags="@nequi"

# Excluir tests ignorados
mvn verify -Dcucumber.filter.tags="not @ignore"

# Combinar tags (AND)
mvn verify -Dcucumber.filter.tags="@nequi and @smoke"

# Combinar tags (OR)
mvn verify -Dcucumber.filter.tags="@smoke or @happy_path"
```

### Generar Reportes

```bash
# Generar solo reportes Serenity (sin ejecutar tests de nuevo)
mvn serenity:aggregate

# Ejecutar tests y generar reportes
mvn clean verify serenity:aggregate
```

### Abrir Reportes

```bash
# Windows
start target\site\serenity\index.html

# macOS
open target/site/serenity/index.html

# Linux
xdg-open target/site/serenity/index.html

# Reporte Cucumber HTML
start target\cucumber-reports\cucumber.html
```

---

## 🔧 Comandos de Desarrollo

### Limpiar proyecto

```bash
# Eliminar carpeta target
mvn clean

# Limpiar todo (incluye cache de Maven)
mvn clean && rm -rf target
```

### Validar código

```bash
# Compilar sin ejecutar tests (rápido para validar sintaxis)
mvn clean compile

# Validar todas las fases hasta test
mvn clean test
```

### Ver dependencias

```bash
# Listar todas las dependencias del proyecto
mvn dependency:tree

# Verificar si hay dependencias desactualizadas
mvn versions:display-dependency-updates
```

---

## 🐛 Troubleshooting

### Problemas de compilación

```bash
# Forzar actualización de dependencias
mvn clean install -U

# Compilar con stack trace completo
mvn clean install -e

# Modo debug (muy verboso)
mvn clean install -X
```

### Problemas con caché de Maven

```bash
# Limpiar repositorio local de Maven (drástico)
rm -rf ~/.m2/repository

# Luego reinstalar
mvn clean install
```

### Tests fallan pero localmente pasan

```bash
# Ejecutar en modo single-thread (evita problemas de concurrencia)
mvn clean verify -Dfailsafe.rerunFailingTestsCount=0

# Aumentar timeout de tests
mvn clean verify -Dsurefire.timeout=600
```

---

## 📊 Comandos de Reporting

### Diferentes formatos de reporte

```bash
# Solo generar JSON (para CI/CD)
mvn verify -Dcucumber.plugin="json:target/cucumber.json"

# Generar múltiples formatos
mvn verify -Dcucumber.plugin="pretty,html:target/cucumber.html,json:target/cucumber.json"
```

### Ver estadísticas

```bash
# Ver resumen de ejecución
mvn surefire-report:report

# Abrir reporte surefire
start target/site/surefire-report.html
```

---

## 🔍 Comandos de Análisis

### Cobertura de código (si se agrega JaCoCo)

```bash
# Generar reporte de cobertura
mvn clean verify jacoco:report

# Ver reporte
open target/site/jacoco/index.html
```

### Análisis de código estático (si se agrega SonarQube)

```bash
# Análisis local con SonarQube
mvn clean verify sonar:sonar
```

---

## 🐳 Comandos Docker (Si se dockeriza)

### Construcción de imagen

```bash
# Crear Dockerfile primero, luego:
docker build -t wompi-automation .

# Ejecutar tests en Docker
docker run --rm wompi-automation mvn clean verify
```

---

## 📦 Comandos Git

### Commits

```bash
# Ver estado
git status

# Agregar todos los cambios
git add .

# Commit con mensaje
git commit -m "Descripción del cambio"

# Ver historial
git log --oneline

# Ver cambios
git diff
```

### Branches

```bash
# Crear nueva rama para feature
git checkout -b feature/pse-transactions

# Volver a main
git checkout main

# Mergear rama
git merge feature/pse-transactions
```

### Tags (para releases)

```bash
# Crear tag de versión
git tag -a v1.0.0 -m "Release 1.0.0: Nequi automation complete"

# Push de tags
git push origin --tags

# Listar tags
git tag
```

---

## 🔐 Variables de Entorno (Opcional)

Si quieres externalizar credenciales:

```bash
# Linux/Mac
export WOMPI_PUBLIC_KEY="pub_stagtest_..."
export WOMPI_PRIVATE_KEY="prv_stagtest_..."
mvn clean verify

# Windows PowerShell
$env:WOMPI_PUBLIC_KEY="pub_stagtest_..."
$env:WOMPI_PRIVATE_KEY="prv_stagtest_..."
mvn clean verify

# Windows CMD
set WOMPI_PUBLIC_KEY=pub_stagtest_...
set WOMPI_PRIVATE_KEY=prv_stagtest_...
mvn clean verify
```

Luego modificar `WompiConfig.java` para leer de env vars.

---

## 📝 Comandos de IDE

### IntelliJ IDEA

```bash
# Generar archivos de proyecto IntelliJ
mvn idea:idea

# Limpiar archivos de proyecto
mvn idea:clean
```

### Eclipse

```bash
# Generar archivos de proyecto Eclipse
mvn eclipse:eclipse

# Limpiar archivos de proyecto
mvn eclipse:clean
```

---

## ⚡ Comandos Rápidos (Aliases)

Crea aliases en tu shell para comandos frecuentes:

```bash
# Linux/Mac (~/.bashrc o ~/.zshrc)
alias wt='mvn clean verify'                           # Wompi Test
alias wts='mvn verify -Dcucumber.filter.tags="@smoke"' # Wompi Test Smoke
alias wtr='open target/site/serenity/index.html'       # Wompi Test Report

# Windows PowerShell ($PROFILE)
function wt { mvn clean verify }
function wts { mvn verify -Dcucumber.filter.tags="@smoke" }
function wtr { start target\site\serenity\index.html }
```

Luego solo escribes `wt` en lugar de todo el comando.

---

## 🎯 Comandos para Presentación

### Preparar demo

```bash
# 1. Compilar todo
mvn clean install -DskipTests

# 2. Ejecutar smoke test (rápido)
mvn verify -Dcucumber.filter.tags="@smoke"

# 3. Abrir reporte
start target\site\serenity\index.html
```

### Durante la demo

```bash
# Ejecutar solo un escenario smoke (más rápido)
mvn verify -Dcucumber.filter.tags="@smoke and @happy_path"
```

---

## 📚 Comandos de Documentación

### Generar Javadoc

```bash
# Generar documentación Java
mvn javadoc:javadoc

# Abrir Javadoc
open target/site/apidocs/index.html
```

### Generar site completo

```bash
# Generar site Maven con toda la info
mvn site

# Abrir site
open target/site/index.html
```

---

## 🚀 Workflow Completo de Desarrollo

### Flujo típico de trabajo

```bash
# 1. Pull latest changes
git pull origin main

# 2. Crear rama para nueva feature
git checkout -b feature/nueva-funcionalidad

# 3. Hacer cambios en código...

# 4. Compilar y verificar sintaxis
mvn clean compile

# 5. Ejecutar tests
mvn clean verify

# 6. Si todo pasa, commit
git add .
git commit -m "feat: Implementar nueva funcionalidad"

# 7. Push
git push origin feature/nueva-funcionalidad

# 8. Crear Pull Request (via GitHub/GitLab)
```

---

## 🔄 Comandos CI/CD

### Para GitHub Actions

```yaml
# .github/workflows/tests.yml
- name: Run tests
  run: mvn clean verify
```

### Para Jenkins

```groovy
stage('Test') {
    steps {
        sh 'mvn clean verify'
    }
}
```

### Para GitLab CI

```yaml
test:
  script:
    - mvn clean verify
  artifacts:
    paths:
      - target/site/serenity
```

---

## 💡 Tips y Trucos

### Ejecutar test específico por nombre

```bash
# Aunque Cucumber usa tags, si necesitas ejecutar escenario por nombre:
mvn verify -Dcucumber.options="--name 'Crear transacción exitosa'"
```

### Skip Serenity aggregate (más rápido en desarrollo)

```bash
# Ejecutar tests sin generar reporte completo de Serenity
mvn clean test
```

### Ver solo tests fallidos

```bash
mvn verify | grep -A 10 "FAILED"
```

### Ejecutar con reintento automático

```bash
# Reintentar tests fallidos automáticamente (útil para tests flaky)
mvn verify -Dsurefire.rerunFailingTestsCount=2
```

---

## 📖 Documentación de Comandos

Para más detalles sobre comandos Maven:

```bash
# Ver ayuda de un plugin específico
mvn help:describe -Dplugin=serenity

# Ver todas las fases de Maven
mvn help:describe -Dcmd=clean

# Ver propiedades disponibles
mvn help:effective-pom
```

---

**Estos comandos cubren el 99% de casos de uso del proyecto.** 🎯
