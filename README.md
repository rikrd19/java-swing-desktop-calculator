# Calculadora Desktop — Java Swing GUI

[![Java](https://img.shields.io/badge/Java-25-orange?logo=openjdk&logoColor=white)](https://openjdk.org/)
[![Swing](https://img.shields.io/badge/GUI-Swing-007396)](https://docs.oracle.com/javase/tutorial/uiswing/)
[![Maven](https://img.shields.io/badge/Build-Maven-C71A36?logo=apachemaven&logoColor=white)](https://maven.apache.org/)
[![FlatLaf](https://img.shields.io/badge/Theme-FlatLaf-3DDC84)](https://www.formdev.com/flatlaf/)

Aplicación de escritorio con **Java Swing** que realiza operaciones aritméticas básicas (suma, resta, multiplicación y división). Interfaz diseñada con **IntelliJ GUI Designer**, tema oscuro con **FlatLaf** y validaciones orientadas al usuario.

> Proyecto de aprendizaje / portfolio — demuestra manejo de eventos, componentes Swing y separación entre vista (`.form`) y lógica (`.java`).

---

## Captura de pantalla

<!-- Sustituye la ruta cuando subas tu imagen a docs/screenshot.png -->
![Vista de la calculadora](docs/screenshot.png)

---

## Características

- Operaciones: **Suma**, **Resta**, **Multiplicación**, **División**
- Validación de campos vacíos con `JOptionPane`
- Protección ante **división por cero**
- Botón **Limpiar** para resetear entradas, combo y resultado
- Tema visual **FlatDarculaLaf**
- Ventana centrada en pantalla (`setLocationRelativeTo`)

---

## Stack tecnológico

| Tecnología | Uso |
|------------|-----|
| Java 25 | Lenguaje y lógica de negocio |
| Java Swing | Interfaz gráfica de escritorio |
| IntelliJ GUI Designer | Diseño visual (`Calculadora.form`) |
| Maven | Gestión de dependencias |
| FlatLaf 3.0 | Look & feel moderno |

---

## Estructura del proyecto

```
├── src/main/java/
│   ├── Calculadora.java      # Lógica, eventos y configuración de ventana
│   └── Calculadora.form      # Diseño de la UI (GUI Designer)
├── pom.xml
└── README.md
```

---

## Requisitos

- [JDK 25](https://openjdk.org/) (o compatible con la versión del `pom.xml`)
- [IntelliJ IDEA](https://www.jetbrains.com/idea/) (recomendado — el `.form` se compila con el GUI Designer)
- [Maven](https://maven.apache.org/) (opcional, para compilar por terminal)

---

## Cómo ejecutar

### Opción 1 — IntelliJ IDEA (recomendada)

1. Clona el repositorio e impórtalo como proyecto Maven.
2. Ejecuta **Build → Build Project** (necesario para generar la UI desde `Calculadora.form`).
3. Abre `Calculadora.java` y pulsa **Run** en el método `main`.

### Opción 2 — Terminal con Maven

```bash
git clone https://github.com/TU_USUARIO/java-swing-desktop-calculator.git
cd java-swing-desktop-calculator
mvn compile exec:java -Dexec.mainClass=Calculadora
```

> Si la UI no aparece o `panelPrincipal` es `null`, compila primero desde IntelliJ (**Build Project**). El GUI Designer inyecta el código de la vista al compilar en IDEA.

---

## Flujo de uso

1. Ingresa el **primer** y **segundo** número.
2. Elige la operación en el `JComboBox`.
3. Pulsa **Calcular** para ver el resultado.
4. Pulsa **Limpiar** para vaciar campos y volver al estado inicial.

---

## Conceptos aplicados

- Herencia de `JFrame` y `setContentPane`
- `ActionListener` con lambdas
- `switch` moderno (`case "Suma" ->`)
- Binding de componentes Swing en GUI Designer
- Separación **vista** (`.form`) vs **controlador** (`.java`)
- Mensajes de error con `JOptionPane`

---

## Topics sugeridos en GitHub

Añade estos topics en la configuración del repositorio para mejorar la visibilidad:

`java` `swing` `desktop-app` `gui` `maven` `flatlaf` `intellij-idea` `calculator` `portfolio-project` `object-oriented-programming`

---

## Autor

**Ricardo Ávila** — [GitHub](https://github.com/rikrdo19)

---

## Licencia

Este proyecto es de código abierto con fines educativos y de portfolio. Puedes usarlo como referencia citando el repositorio.
