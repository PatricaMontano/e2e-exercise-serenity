# 📄 Guía de Configuración y Ejecución de Pruebas Automatizadas (Serenity BDD)

Este documento describe los prerrequisitos, pasos de instalación y comandos para configurar y ejecutar las pruebas automatizadas del proyecto.

---

## 1. Prerrequisitos del Entorno

Antes de comenzar, asegúrate de tener instalados y configurados los siguientes elementos en tu sistema:

| Categoría | Requisito | Versión Mínima / Recomendada | Notas |
| :--- | :--- | :--- | :--- |
| **Sistema Operativo** | Windows | 10 o superior | |
| **IDE** | IntelliJ IDEA | 2023.2 o superior | IDE recomendado para el desarrollo. |
| **JDK** | Amazon Corretto o OpenJDK | **17** (Configurado en `JAVA_HOME`) | Necesario para compilar y ejecutar el proyecto. |
| **Gradle** | Wrapper incluido | 7.6.1 | Se utiliza el **Gradle Wrapper (`./gradlew`)**, no requiere instalación manual. |
| **Navegador** | Google Chrome | Versión actual | |

### Dependencias Principales del Proyecto

Las dependencias clave para la ejecución de las pruebas son:

* **Serenity BDD:** `4.1.14`
* **JUnit:** `4.13.2`
* **Selenium Java:** `4.21.0`

---

## 2. Instalación y Descarga de Dependencias

Utiliza el **Gradle Wrapper** para gestionar las dependencias:

| Objetivo | Comando de Terminal (CMD/Bash) | Notas |
| :--- | :--- | :--- |
| **Descargar Dependencias** | `./gradlew clean testClasses` | Descarga las dependencias necesarias y compila las clases de prueba. |
| **Forzar Recarga** | `./gradlew build --refresh-dependencies` | Útil si es la **primera vez** que se ejecuta o si hay problemas de caché con las dependencias. |

---

## 3. Instrucciones de Ejecución de Pruebas

Sigue estos pasos para ejecutar el *test suite* completo:

1.  **Clonación/Copia:** Clona el repositorio o asegura tener el proyecto copiado localmente.
2.  **Apertura del Proyecto:** Abre el proyecto en **IntelliJ IDEA**.
3.  **Verificación de Configuración:** Confirma que el archivo de configuración principal, `serenity.conf`, se encuentre en la ruta: `src/test/resources/`.
4.  **Ejecución:** Desde la terminal integrada del IDE o la línea de comandos (CMD), ejecuta el siguiente comando:

    ```bash
    ./gradlew clean test
    ```

### 📊 Generación y Visualización del Reporte

Una vez que la ejecución de las pruebas ha finalizado, el **Reporte Serenity BDD** se genera automáticamente en la siguiente ruta:

* **Ruta del Reporte:** `build/reports/serenity/index.html`

**Accede al reporte:** Abre el archivo `index.html` en tu navegador web para visualizar el reporte completo de la ejecución.

---

## 4. Estructura y Patrón del Proyecto

El proyecto está diseñado siguiendo el **Patrón de Diseño Screenplay** (Implementado con Serenity BDD), lo que organiza la lógica de las pruebas de la siguiente manera:

* `tasks`: Define las **acciones** que el actor realiza.
* `questions`: Define las **verificaciones** o aserciones sobre el estado del sistema.
* `pages`: Contiene el **mapeo de elementos** e *interfaces* web (*Page Objects*).
* `stepdefinitions`: Clases que asocian los **pasos Gherkin** con el código (Tasks/Questions).
* `models`: Clases para el manejo de **datos**.

| Archivo Clave | Descripción | Ruta |
| :--- | :--- | :--- |
| **Feature Principal** | Define los escenarios de prueba en Gherkin. | `src/test/resources/features/e2e/compra.feature` |
| **Runner Principal** | Clase para ejecutar las pruebas con JUnit/Serenity. | `src/test/java/com/patricamontano/qa/e2eexerciseserenity/runners/CompraRunner.java` |