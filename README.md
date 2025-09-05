# camel-processor-testing-no-context

Este proyecto utiliza **Quarkus**, el framework de Java Supersónico y Subatómico, junto con **Apache Camel** para implementar un procesador que genera objetos `Employee` a partir de datos proporcionados en un intercambio (`Exchange`). Además, se ha integrado el plugin de **JaCoCo** para medir el porcentaje de cobertura de pruebas unitarias.

## Tecnologías Utilizadas

Quarkus: Framework para aplicaciones Java.<br/>
Apache Camel: Integración y procesamiento de mensajes.<br/>
JaCoCo: Herramienta de cobertura de código.<br/>
JUnit 5: Framework para pruebas unitarias.<br/>
Maven: Herramienta de construcción y gestión de dependencias.<br/>

## Descripción del Proyecto

El proyecto está compuesto por las siguientes clases principales:

### Clases DTO
- **`Job`**: Representa un trabajo con atributos como título (`title`) y salario (`salary`).
- **`Employee`**: Representa un empleado con atributos como edad (`age`) y un trabajo asociado (`job`).

### Clase Processor
- **`GenerateEmployeeProcessor`**: Es un procesador de Apache Camel que toma un intercambio (`Exchange`) y genera un objeto `Employee` basado en:
  - El encabezado `age` (edad) del intercambio.
  - El cuerpo del intercambio, que debe contener un objeto `Job`.
  - Una propiedad del intercambio que debe contener un objeto `Employee`.

### Clase de Pruebas Unitarias
- **`GenerateEmployeeProcessorTest`**:<br/>
Contiene pruebas unitarias para validar el comportamiento del procesador `GenerateEmployeeProcessor`. Es importante notar que en esta implementación, la clase de prueba no depende del contexto de Quarkus ni de rutas Camel activas — lo que permite **ejecución rápida y aislada**.


   ¿Qué valida el test?<br/>
   Que al setear correctamente el `Exchange` (headers, properties, body), el `Processor` responde con el resultado esperado.<br/>
   Que en todos los caminos alternativos (datos faltantes, inválidos), se lanza la excepción correspondiente.

## ¿Qué es JaCoCo?

**JaCoCo** (Java Code Coverage) es una herramienta que permite medir la cobertura de código en proyectos Java. Proporciona un informe detallado que muestra qué partes del código han sido ejecutadas durante las pruebas, ayudando a identificar áreas no cubiertas.

En este proyecto, JaCoCo se ha integrado mediante el plugin `jacoco-maven-plugin` en el archivo `pom.xml`. Esto permite generar informes de cobertura de código automáticamente al ejecutar las pruebas.

## Ejecución de Pruebas y Generación del Informe de Cobertura

Para ejecutar las pruebas unitarias y generar el informe de cobertura de JaCoCo, sigue estos pasos:

1. Abre una terminal en la raíz del proyecto.
2. Ejecuta el siguiente comando de Maven:

```bash
mvn clean test jacoco:report
```

clean: Limpia los archivos generados previamente.<br/>
test: Ejecuta las pruebas unitarias.<br/>
jacoco:report: Genera el informe de cobertura de código.<br/>

3. Visualización del Informe<br/>
Una vez completada la ejecución, el informe HTML de cobertura estará disponible en la siguiente ruta dentro del proyecto:
target/site/jacoco/index.html

Explora el informe para ver el porcentaje de cobertura de las clases, métodos y líneas de código.

## Enlaces Relacionados

- Camel Core ([guide](https://camel.apache.org/camel-quarkus/latest/reference/extensions/core.html))
- Jacoco - Code Coverage ([guide](https://quarkus.io/guides/tests-with-coverage))