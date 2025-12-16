# 📊 Configuración de Umbrales de Cobertura con JaCoCo

## 🎯 Ubicación de la Configuración

Los umbrales de cobertura se configuran en el archivo **`pom.xml`** dentro de la ejecución `jacoco-check` del plugin JaCoCo.

### 📍 Ruta en pom.xml:

```xml
<build>
  <plugins>
    <plugin>
      <groupId>org.jacoco</groupId>
      <artifactId>jacoco-maven-plugin</artifactId>
      <version>0.8.11</version>
      <executions>
        <!-- ... otras ejecuciones ... -->
        
        <execution>
          <id>jacoco-check</id>
          <goals>
            <goal>check</goal>
          </goals>
          <configuration>
            <rules>
              <!-- AQUÍ SE CONFIGURAN LOS UMBRALES -->
            </rules>
          </configuration>
        </execution>
      </executions>
    </plugin>
  </plugins>
</build>
```

---

## ⚙️ Configuración Actual (80% de Cobertura)

### 📋 Regla 1: Cobertura General del Proyecto (BUNDLE)

```xml
<rule>
  <element>BUNDLE</element>
  <limits>
    <limit>
      <counter>LINE</counter>
      <value>COVEREDRATIO</value>
      <minimum>0.80</minimum>  <!-- 80% de líneas -->
    </limit>
    <limit>
      <counter>BRANCH</counter>
      <value>COVEREDRATIO</value>
      <minimum>0.80</minimum>  <!-- 80% de ramas -->
    </limit>
  </limits>
</rule>
```

**Aplica a**: Todo el proyecto completo  
**Verifica**: 80% de líneas y ramas cubiertas en todo el código

---

### 📦 Regla 2: Cobertura por Paquete (PACKAGE)

```xml
<rule>
  <element>PACKAGE</element>
  <limits>
    <limit>
      <counter>LINE</counter>
      <value>COVEREDRATIO</value>
      <minimum>0.80</minimum>  <!-- 80% de líneas -->
    </limit>
    <limit>
      <counter>INSTRUCTION</counter>
      <value>COVEREDRATIO</value>
      <minimum>0.80</minimum>  <!-- 80% de instrucciones -->
    </limit>
  </limits>
</rule>
```

**Aplica a**: Cada paquete individualmente  
**Verifica**: 80% de líneas e instrucciones por paquete

---

### 🏷️ Regla 3: Cobertura por Clase (CLASS)

```xml
<rule>
  <element>CLASS</element>
  <limits>
    <limit>
      <counter>LINE</counter>
      <value>COVEREDRATIO</value>
      <minimum>0.70</minimum>  <!-- 70% de líneas -->
    </limit>
    <limit>
      <counter>METHOD</counter>
      <value>COVEREDRATIO</value>
      <minimum>0.70</minimum>  <!-- 70% de métodos -->
    </limit>
  </limits>
  <!-- Excluir clases de infraestructura -->
  <excludes>
    <exclude>*.infrastructure.*</exclude>
  </excludes>
</rule>
```

**Aplica a**: Cada clase individualmente (excepto infraestructura)  
**Verifica**: 70% de líneas y métodos por clase

---

## 📊 Tipos de Contadores (COUNTER)

JaCoCo ofrece diferentes métricas para medir la cobertura:

| Counter | Descripción | Cuándo usar |
|---------|-------------|-------------|
| **LINE** | Líneas de código ejecutadas | ✅ Más común y fácil de entender |
| **BRANCH** | Ramas de decisión (if, switch) | ✅ Garantiza prueba de todos los caminos |
| **INSTRUCTION** | Instrucciones bytecode | 🔍 Más preciso pero menos intuitivo |
| **METHOD** | Métodos invocados | ✅ Asegura que todos los métodos se prueben |
| **CLASS** | Clases instanciadas | 📦 Útil para detectar clases sin usar |
| **COMPLEXITY** | Complejidad ciclomática | 🎯 Para código con muchas decisiones |

---

## 🎚️ Ejemplos de Configuraciones Comunes

### 🟢 Configuración Básica (50%)

```xml
<rule>
  <element>BUNDLE</element>
  <limits>
    <limit>
      <counter>LINE</counter>
      <value>COVEREDRATIO</value>
      <minimum>0.50</minimum>  <!-- 50% -->
    </limit>
  </limits>
</rule>
```

**Uso**: Proyectos legacy o en etapa inicial de testing

---

### 🟡 Configuración Intermedia (70%)

```xml
<rule>
  <element>BUNDLE</element>
  <limits>
    <limit>
      <counter>LINE</counter>
      <value>COVEREDRATIO</value>
      <minimum>0.70</minimum>  <!-- 70% -->
    </limit>
    <limit>
      <counter>BRANCH</counter>
      <value>COVEREDRATIO</value>
      <minimum>0.60</minimum>  <!-- 60% -->
    </limit>
  </limits>
</rule>
```

**Uso**: Proyectos con buenos tests pero no exhaustivos

---

### 🔴 Configuración Estricta (90%)

```xml
<rule>
  <element>BUNDLE</element>
  <limits>
    <limit>
      <counter>LINE</counter>
      <value>COVEREDRATIO</value>
      <minimum>0.90</minimum>  <!-- 90% -->
    </limit>
    <limit>
      <counter>BRANCH</counter>
      <value>COVEREDRATIO</value>
      <minimum>0.85</minimum>  <!-- 85% -->
    </limit>
  </limits>
</rule>
```

**Uso**: Proyectos críticos (banca, salud, seguridad)

---

### 💎 Configuración Premium (100%)

```xml
<rule>
  <element>CLASS</element>
  <limits>
    <limit>
      <counter>LINE</counter>
      <value>COVEREDRATIO</value>
      <minimum>1.00</minimum>  <!-- 100% -->
    </limit>
    <limit>
      <counter>BRANCH</counter>
      <value>COVEREDRATIO</value>
      <minimum>1.00</minimum>  <!-- 100% -->
    </limit>
  </limits>
</rule>
```

**Uso**: Componentes críticos específicos (servicios core)

---

## 🚫 Excluir Clases o Paquetes

### Por patrón de nombre:

```xml
<rule>
  <element>CLASS</element>
  <limits>
    <!-- ... límites ... -->
  </limits>
  <excludes>
    <!-- Excluir paquete completo -->
    <exclude>*.infrastructure.*</exclude>
    
    <!-- Excluir clases específicas -->
    <exclude>*Test</exclude>
    <exclude>*Config</exclude>
    <exclude>*DTO</exclude>
    
    <!-- Excluir por sufijo -->
    <exclude>*Builder</exclude>
    <exclude>*Factory</exclude>
  </excludes>
</rule>
```

### Por anotación (configuración avanzada):

```xml
<rule>
  <element>CLASS</element>
  <limits>
    <!-- ... límites ... -->
  </limits>
  <excludes>
    <exclude>*Generated*</exclude>
  </excludes>
</rule>
```

---

## 🔍 Tipos de Elementos (ELEMENT)

| Element | Alcance | Ejemplo de uso |
|---------|---------|----------------|
| **BUNDLE** | Todo el proyecto | Cobertura global mínima |
| **PACKAGE** | Por paquete | Evitar paquetes sin tests |
| **CLASS** | Por clase | Cada clase debe tener tests |
| **SOURCEFILE** | Por archivo fuente | Granularidad máxima |
| **METHOD** | Por método | Métodos críticos específicos |

---

## ⚡ Comandos para Verificar Umbrales

### 1️⃣ Ejecutar tests y verificar umbrales:

```bash
mvn clean test
```

Si no se cumple el umbral, el **BUILD FALLARÁ** ❌

---

### 2️⃣ Solo verificar umbrales (sin ejecutar tests):

```bash
mvn jacoco:check
```

---

### 3️⃣ Generar reporte sin verificar umbrales:

```bash
mvn jacoco:report
```

---

### 4️⃣ Saltar verificación de umbrales temporalmente:

```bash
mvn clean test -Djacoco.skip=true
```

---

## 📈 Estrategia Recomendada

### Incrementar cobertura gradualmente:

```xml
<!-- Fase 1: Proyecto nuevo -->
<minimum>0.50</minimum>  <!-- 50% -->

<!-- Fase 2: Después de 1 mes -->
<minimum>0.65</minimum>  <!-- 65% -->

<!-- Fase 3: Después de 3 meses -->
<minimum>0.80</minimum>  <!-- 80% -->

<!-- Fase 4: Madurez -->
<minimum>0.90</minimum>  <!-- 90% -->
```

---

## 🎯 Mejores Prácticas

1. **✅ Empezar con umbral bajo** (50-60%) e ir subiendo
2. **✅ Priorizar cobertura de LÍNEAS y RAMAS**
3. **✅ Excluir código generado y DTOs**
4. **✅ Aplicar reglas diferentes por capa**:
   - Domain/Application: 90-100%
   - Infrastructure: 60-70%
5. **✅ Usar umbrales en CI/CD** para prevenir regresiones
6. **✅ No obsesionarse con 100%** - calidad > cantidad

---

## 🚨 Qué Pasa si Falla la Verificación

Si el código no cumple el umbral configurado:

```
[ERROR] Coverage checks have not been met. 
[ERROR] Rule violated for bundle clean-dip-mockito: 
        lines covered ratio is 0.72, but expected minimum is 0.80
[INFO] BUILD FAILURE
```

### Soluciones:

1. ✍️ **Agregar más tests** (recomendado)
2. 📉 **Reducir el umbral** (temporal)
3. 🚫 **Excluir clases específicas** (justificado)
4. ⏭️ **Saltar verificación** con `-Djacoco.skip=true` (no recomendado)

---

## 📝 Configuración Completa de Ejemplo

```xml
<execution>
  <id>jacoco-check</id>
  <goals>
    <goal>check</goal>
  </goals>
  <configuration>
    <rules>
      <!-- Global: 80% -->
      <rule>
        <element>BUNDLE</element>
        <limits>
          <limit>
            <counter>LINE</counter>
            <value>COVEREDRATIO</value>
            <minimum>0.80</minimum>
          </limit>
          <limit>
            <counter>BRANCH</counter>
            <value>COVEREDRATIO</value>
            <minimum>0.75</minimum>
          </limit>
        </limits>
      </rule>
      
      <!-- Por paquete: 70% -->
      <rule>
        <element>PACKAGE</element>
        <limits>
          <limit>
            <counter>LINE</counter>
            <value>COVEREDRATIO</value>
            <minimum>0.70</minimum>
          </limit>
        </limits>
      </rule>
      
      <!-- Por clase: 60% (excepto infraestructura) -->
      <rule>
        <element>CLASS</element>
        <limits>
          <limit>
            <counter>LINE</counter>
            <value>COVEREDRATIO</value>
            <minimum>0.60</minimum>
          </limit>
        </limits>
        <excludes>
          <exclude>*.infrastructure.*</exclude>
          <exclude>*Config</exclude>
          <exclude>*DTO</exclude>
        </excludes>
      </rule>
    </rules>
  </configuration>
</execution>
```

---

## 🔗 Referencias

- [Documentación oficial de JaCoCo](https://www.jacoco.org/jacoco/trunk/doc/check-mojo.html)
- [Maven JaCoCo Plugin](https://www.eclemma.org/jacoco/trunk/doc/maven.html)

---

**Última actualización**: Diciembre 2025

