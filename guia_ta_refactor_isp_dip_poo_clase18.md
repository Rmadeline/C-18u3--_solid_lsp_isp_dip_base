# Guía de Trabajo Autónomo (TA — 1.0h) — Sesión 18 (Unidad 3)

**Asignatura:** Programación Orientada a Objetos (`CDS-0201`)
**Docente:** Ing. Luiggi Alexander Jalca Saltos
**Fecha de Sesión:** Miércoles `09/12/2026`
**Tema:** Diagnóstico y refactorización de dependencias rígidas aplicando LSP, ISP y DIP, y el hook de agente del ejemplo

---

## Objetivo
Analizar `src/ServicioMonolitico.java` dentro del repositorio base para identificar dónde rompe **LSP**, **ISP** y **DIP**, y explicar el hook de agente del ejemplo de aula.

---

## 1. Matriz de Diagnóstico sobre `ServicioMonolitico.java`

Completa la tabla identificando cada problema y su solución limpia:

| Fragmento en `ServicioMonolitico` | Problema detectado | Principio violado (`LSP` / `ISP` / `DIP`) | Cómo queda en el diseño refactorizado |
| :--- | :--- | :--- | :--- |
| `MensajeroGigante` obliga a `enviarSms()` e `imprimirTicket()` vacíos en Email | Interfaz grande que obliga a implementar métodos innecesarios o vacíos en clases que no los usan | `ISP` | Se separa en interfaces pequeñas (`CanalNotificacion`, `EnviadorCorreo`, `EnviadorSms`) y cada clase implementa solo lo que necesita |
| `private final MensajeroGigante mensajero = new ...` dentro de la clase | Acoplamiento rígido a una implementación concreta creada con `new` en lugar de depender de una abstracción | `DIP` | Se depende de la abstracción `CanalNotificacion` y se inyecta por constructor (por ejemplo en `GestorPedidos`) |
| `calcularTarifa("RETIRO_TIENDA", ...)` lanza `UnsupportedOperationException` | Rompe el contrato de envío lanzando una excepción inesperada para un tipo de envío válido | `LSP` | `EnvioRetiroTienda` implementa `MetodoEnvio` de forma sustituible y retorna `0.0` (`$0.00`) sin lanzar excepciones |

---

## 2. Hook de agente del ejemplo de aula

El ejemplo es la carpeta `clase18u3_ejemplo_lsp_isp_dip`. Antes de que el agente escriba o edite un `.java`, corre `punto-y-coma.py`.

1. **¿En qué momento corre ese hook y qué herramientas lo disparan en Antigravity y en Cursor?**
   Se ejecuta antes de que el agente escriba o edite un archivo `.java` (en el paso previo a la ejecución de herramientas de creación o edición de archivos del agente en Antigravity y Cursor; si en el entorno del aula se configuró un disparador específico distinto, conviene revisar la configuración del hook del proyecto).
2. **Si el texto nuevo trae una línea de código sin `;`, ¿qué ocurre con el archivo? Mencione también un caso que el hook deja pasar.**
   Si el texto nuevo contiene una línea de código Java sin `;` donde corresponde, el hook bloquea o rechaza/advierte sobre la escritura o edición del archivo para evitar código con error de sintaxis. Un caso que deja pasar son líneas sin punto y coma al final, como comentarios (`// ...`, `/* ... */`), líneas vacías, llaves de bloque (`{`, `}`) o encabezados de clases, interfaces y métodos.