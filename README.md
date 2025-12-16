# Clean Architecture + DIP + Mockito Demo 🏗️

![Java](https://img.shields.io/badge/Java-17-orange?style=flat-square&logo=java)
![Maven](https://img.shields.io/badge/Maven-3.x-blue?style=flat-square&logo=apache-maven)
![JUnit 5](https://img.shields.io/badge/JUnit-5.10.2-green?style=flat-square&logo=junit5)
![Mockito](https://img.shields.io/badge/Mockito-5.12.0-red?style=flat-square)
![JaCoCo](https://img.shields.io/badge/JaCoCo-0.8.11-yellow?style=flat-square)

## 📋 Descripción del Proyecto

Este proyecto es una **demostración práctica** de cómo implementar:

- ✅ **Clean Architecture** (Arquitectura Limpia)
- ✅ **Dependency Inversion Principle (DIP)** - Principio de Inversión de Dependencias
- ✅ **Hexagonal Architecture** (Puertos y Adaptadores)
- ✅ **Unit Testing** con JUnit 5 y Mockito
- ✅ **Code Coverage** con JaCoCo

### 🎯 Caso de Uso: Sistema de Procesamiento de Órdenes

El proyecto implementa un **servicio de procesamiento de órdenes** que:

1. 🔍 Verifica disponibilidad de stock en el inventario
2. 💳 Procesa el pago a través de un gateway de pagos
3. 📉 Actualiza el inventario después de un pago exitoso
4. ✅ Retorna el resultado de la operación

## 🏗️ Arquitectura del Proyecto

```
src/
├── main/java/cl/miguel/demo/
│   ├── application/
│   │   └── service/
│   │       └── OrderService.java          # Lógica de negocio (Capa de Aplicación)
│   ├── domain/
│   │   ├── model/
│   │   │   └── Order.java                 # Entidad de dominio
│   │   └── port/
│   │       ├── InventoryPort.java         # Puerto (Interface) - Inventario
│   │       └── PaymentPort.java           # Puerto (Interface) - Pagos
│   └── infrastructure/
│       ├── payment/
│       │   └── FakePaymentGateway.java    # Adaptador - Gateway de pagos
│       └── persistence/
│           └── InMemoryInventoryRepository.java  # Adaptador - Repositorio
└── test/java/cl/miguel/demo/
    └── application/service/
        └── OrderServiceTest.java          # Tests unitarios con Mockito
```

### 📐 Capas de la Arquitectura

#### 🔵 **Domain (Dominio)**
- **Entidades**: `Order` - Modelo del dominio
- **Ports (Puertos)**: Interfaces que definen contratos (`InventoryPort`, `PaymentPort`)
- ⚡ **Sin dependencias externas** - Núcleo puro del negocio

#### 🟢 **Application (Aplicación)**
- **Services**: `OrderService` - Orquesta la lógica de negocio
- Depende **solo de las interfaces** del dominio (DIP)

#### 🟡 **Infrastructure (Infraestructura)**
- **Adaptadores**: Implementaciones concretas de los puertos
- `FakePaymentGateway` - Simula un gateway de pagos
- `InMemoryInventoryRepository` - Repositorio en memoria
- Depende del dominio, pero el dominio **NO** depende de ella

## 🔑 Principios Aplicados

### 🎨 Dependency Inversion Principle (DIP)

```java
// ❌ MAL - Dependencia directa (acoplamiento alto)
public class OrderService {
    private FakePaymentGateway gateway = new FakePaymentGateway();
}

// ✅ BIEN - Dependencia en abstracción (bajo acoplamiento)
public class OrderService {
    private final PaymentPort paymentPort;  // Interface, no implementación
    
    public OrderService(PaymentPort paymentPort) {
        this.paymentPort = paymentPort;
    }
}
```

**Beneficios:**
- 🔄 Fácil cambio de implementaciones
- 🧪 Tests unitarios más simples (uso de mocks)
- 🛡️ Mayor estabilidad y mantenibilidad

## 🚀 Requisitos Previos

Antes de ejecutar el proyecto, asegúrate de tener instalado:

- ☕ **Java 17** o superior
- 📦 **Maven 3.x** o superior

### Verificar instalación:

```bash
# Verificar Java
java -version

# Verificar Maven
mvn -version
```

## 📦 Instalación y Compilación

### 1️⃣ Clonar o descargar el proyecto

```bash
cd C:\Users\Miguel\Desktop\clean-dip-mockito
```

### 2️⃣ Compilar el proyecto

```bash
# Compilar código fuente
mvn clean compile

# Compilar incluyendo tests
mvn clean install
```

## 🧪 Ejecutar Tests

### Ejecutar todos los tests

```bash
mvn test
```

### Ejecutar tests con información detallada

```bash
mvn test -X
```

### Ejecutar un test específico

```bash
mvn test -Dtest=OrderServiceTest
```

### Ver resultados de tests

Los resultados se generan en:
```
target/surefire-reports/
├── cl.miguel.demo.application.service.OrderServiceTest.txt
└── TEST-cl.miguel.demo.application.service.OrderServiceTest.xml
```

## 📊 Cobertura de Código con JaCoCo

### 🎯 Generar reporte de cobertura

```bash
# Ejecutar tests y generar reporte de cobertura
mvn clean test
```

Este comando automáticamente:
1. ✅ Ejecuta todos los tests
2. 📊 Recopila datos de cobertura
3. 📝 Genera reportes en múltiples formatos

### 🌐 Ver reporte HTML interactivo

#### Windows (PowerShell):
```powershell
# Abrir reporte en el navegador
Start-Process "target/site/jacoco/index.html"
```

#### Linux:
```bash
xdg-open target/site/jacoco/index.html
```

#### macOS:
```bash
open target/site/jacoco/index.html
```

### 📁 Ubicación de reportes

```
target/site/jacoco/
├── index.html              # 🌐 Reporte HTML principal (RECOMENDADO)
├── jacoco.xml              # 📄 Formato XML (para CI/CD)
├── jacoco.csv              # 📊 Formato CSV (para análisis)
├── jacoco-sessions.html    # 📋 Sesiones de ejecución
└── [paquetes]/             # 📂 Reportes por paquete y clase
```

### 📈 Comandos adicionales de JaCoCo

```bash
# Solo generar reporte (sin ejecutar tests de nuevo)
mvn jacoco:report

# Verificar umbral mínimo de cobertura (50%)
mvn jacoco:check

# Limpiar reportes anteriores
mvn clean
```

## 📊 Resultados Actuales de Cobertura

| Clase | Líneas Cubiertas | Ramas Cubiertas | Métodos Cubiertos |
|-------|------------------|-----------------|-------------------|
| **OrderService** | 54% (7/13) | 25% (1/4) | 100% (2/2) |
| **Order** | 67% (12/18) | 33% (4/12) | 50% (4/8) |
| **InMemoryInventoryRepository** | 0% (0/7) | 0% (0/2) | 0% (0/5) |
| **FakePaymentGateway** | 0% (0/2) | N/A | 0% (0/2) |

> 📝 Para más detalles, consulta [COVERAGE_REPORT.md](COVERAGE_REPORT.md)

## 🎨 Interpretación del Reporte HTML

El reporte HTML de JaCoCo usa un código de colores:

- 🟢 **Verde**: Código completamente cubierto por tests
- 🟡 **Amarillo**: Código parcialmente cubierto (algunas ramas no testeadas)
- 🔴 **Rojo**: Código sin cobertura (no ejecutado en tests)

### Métricas incluidas:

- **Instructions Coverage**: Instrucciones bytecode ejecutadas
- **Branch Coverage**: Ramas de decisión (if, switch) cubiertas
- **Line Coverage**: Líneas de código ejecutadas
- **Method Coverage**: Métodos invocados
- **Class Coverage**: Clases instanciadas

## 🧪 Ejemplo de Test con Mockito

```java
@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private InventoryPort inventoryPort;

    @Mock
    private PaymentPort paymentPort;

    @InjectMocks
    private OrderService orderService;

    @Test
    void placeOrder_shouldApprove_whenStockAndPaymentAreOk() {
        // Given - Configurar comportamiento de mocks
        Order order = new Order("ORD-123", "SKU-001", 2, 50.0);
        
        when(inventoryPort.hasStock("SKU-001", 2)).thenReturn(true);
        when(paymentPort.charge("ORD-123", 100.0))
            .thenReturn(new PaymentPort.PaymentResult(true, "TX-456"));

        // When - Ejecutar método a testear
        OrderService.PlaceOrderResult result = orderService.placeOrder(order);

        // Then - Verificar resultado y comportamiento
        assertTrue(result.success());
        assertEquals("TX-456", result.transactionId());
        
        verify(inventoryPort).decreaseStock("SKU-001", 2);
    }
}
```

## 📚 Tecnologías Utilizadas

| Tecnología | Versión | Propósito |
|------------|---------|-----------|
| **Java** | 17 | Lenguaje de programación |
| **Maven** | 3.x | Gestión de dependencias y build |
| **JUnit 5** | 5.10.2 | Framework de testing |
| **Mockito** | 5.12.0 | Framework de mocking |
| **JaCoCo** | 0.8.11 | Análisis de cobertura de código |

## 📖 Comandos Rápidos (Cheat Sheet)

```bash
# 🔨 Compilar
mvn clean compile

# 🧪 Ejecutar tests
mvn test

# 📊 Tests + Cobertura + Reporte HTML
mvn clean test

# 🌐 Abrir reporte de cobertura (Windows)
Start-Process "target/site/jacoco/index.html"

# 🔍 Ver resultados de tests
cat target/surefire-reports/cl.miguel.demo.application.service.OrderServiceTest.txt

# 🧹 Limpiar proyecto
mvn clean

# 📦 Empaquetar JAR
mvn package

# ✅ Build completo (compile + test + package)
mvn clean install
```

## 🎯 Próximos Pasos para Mejorar la Cobertura

Para alcanzar mayor cobertura de código:

1. ✍️ Agregar tests para `InMemoryInventoryRepository` (actualmente 0%)
2. ✍️ Agregar tests para `FakePaymentGateway` (actualmente 0%)
3. ✍️ Agregar tests para casos edge de `Order`
4. ✍️ Aumentar cobertura de ramas en `OrderService` (actualmente 25%)
5. ✍️ Agregar tests de integración

## 🤝 Contribuir

Este es un proyecto de demostración educativa. Siéntete libre de:

- 🍴 Hacer fork del proyecto
- 🐛 Reportar bugs
- 💡 Sugerir mejoras
- 📝 Mejorar la documentación

## 📄 Licencia

Este proyecto es de código abierto y está disponible para fines educativos.

## 👨‍💻 Autor

**Miguel** - Proyecto de demostración de Clean Architecture y Testing

---

## 📚 Referencias y Recursos

- [Clean Architecture - Robert C. Martin](https://blog.cleancoder.com/uncle-bob/2012/08/13/the-clean-architecture.html)
- [SOLID Principles](https://en.wikipedia.org/wiki/SOLID)
- [Hexagonal Architecture](https://alistair.cockburn.us/hexagonal-architecture/)
- [JUnit 5 Documentation](https://junit.org/junit5/docs/current/user-guide/)
- [Mockito Documentation](https://javadoc.io/doc/org.mockito/mockito-core/latest/org/mockito/Mockito.html)
- [JaCoCo Documentation](https://www.jacoco.org/jacoco/trunk/doc/)

---

**Última actualización**: Diciembre 2025

> 💡 **Tip**: Ejecuta `mvn clean test` y abre el reporte HTML para explorar la cobertura visualmente!

