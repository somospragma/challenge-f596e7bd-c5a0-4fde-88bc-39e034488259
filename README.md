# Aplicación de principios de POO en un sistema de gestión de productos

Necesitamos desarrollar un sistema que gestione productos en un catálogo. Cada producto tiene atributos como nombre, precio, stock y categoría. El sistema debe permitir la creación de productos, la actualización de sus atributos y la consulta de productos por categoría. Necesitamos asegurarnos de que el sistema siga los principios de la Programación Orientada a Objetos: herencia, polimorfismo, encapsulamiento y abstracción.

## Informacion General

| Campo | Valor |
|-------|-------|
| **Tema** | Programación Orientada a Objetos |
| **Nivel** | junior-l2 |
| **Tipo** | practical |
| **Tiempo estimado** | 3-4 horas |

## Fases del Reto

### Fase 0: Configuración del Proyecto

**Objetivo:** Obtener el proyecto base funcional enviando el Código Base a un asistente de IA, que lo analizará, corregirá errores y generará un ZIP listo para usar.

**Tiempo estimado:** 15-30 minutos

**Instrucciones:**

- Asegúrate de tener instalado para ejecutar el proyecto: Un IDE o editor de código.
- Copia todo el contenido del campo **Código Base** de este reto — incluyendo el texto de instrucciones que aparece al inicio.
- Abre un asistente de IA (Claude en claude.ai, ChatGPT o Gemini — se recomienda Claude), pega el contenido copiado en el chat y envíalo.
- El asistente analizará los archivos, corregirá errores y generará un archivo ZIP descargable. Descárgalo y extráelo en la carpeta donde quieras trabajar.
- Verifica que el proyecto arranca sin errores.

**Entregable:** El proyecto compila/arranca sin errores.

<details>
<summary>Pistas de conocimiento</summary>

- Copia el Código Base completo incluyendo el texto de instrucciones al inicio — esas instrucciones le indican al asistente exactamente qué hacer con los archivos.
- Si el asistente no genera el ZIP automáticamente al terminar el análisis, escríbele: "genera el ZIP ahora".
- Si el proyecto tiene errores al arrancar, comparte el mensaje de error con el mismo asistente para que lo corrija.

</details>

### Fase 1: Definición de clases y atributos

**Objetivo:** Crear las clases base y definir sus atributos según los principios de POO.

**Tiempo estimado:** 1 hora

**Instrucciones:**

- Identifica los atributos comunes y específicos de los productos.
- Define una clase base que encapsule los atributos comunes.
- Crea clases derivadas para productos específicos si es necesario.

**Entregable:** Código con clases y atributos definidos según los principios de POO.

<details>
<summary>Pistas de conocimiento</summary>

- Piensa en cómo los productos pueden compartir atributos y comportamientos.
- Considera cómo la herencia puede simplificar la definición de clases.

</details>

### Fase 2: Implementación de métodos y polimorfismo

**Objetivo:** Implementar métodos en las clases y asegurar el uso de polimorfismo.

**Tiempo estimado:** 1 hora

**Instrucciones:**

- Define métodos para la creación y actualización de productos.
- Asegura que los métodos utilicen polimorfismo para manejar diferentes tipos de productos de manera uniforme.

**Entregable:** Código con métodos implementados y uso de polimorfismo.

<details>
<summary>Pistas de conocimiento</summary>

- Reflexiona sobre cómo los métodos pueden ser genéricos pero aplicados de manera específica.
- Considera cómo el polimorfismo puede mejorar la flexibilidad de tu sistema.

</details>

### Fase 3: Encapsulamiento y abstracción

**Objetivo:** Asegurar que los atributos estén correctamente encapsulados y que las clases ofrezcan una abstracción adecuada.

**Tiempo estimado:** 1 hora

**Instrucciones:**

- Revisa las clases y asegúrate de que los atributos estén correctamente encapsulados.
- Define interfaces o clases abstractas para ofrecer una abstracción adecuada de los productos.

**Entregable:** Código con encapsulamiento y abstracción correctamente implementados.

<details>
<summary>Pistas de conocimiento</summary>

- Piensa en cómo puedes proteger los atributos de accesos no autorizados.
- Considera cómo las interfaces o clases abstractas pueden ofrecer una vista simplificada de los productos.

</details>

## Dimensiones Evaluadas

- **queEs**: ¿Qué es la herencia en POO y cómo la has aplicado en tu diseño?
- **paraQueSirve**: ¿Para qué sirve el polimorfismo en tu sistema de gestión de productos?
- **comoSeUsa**: ¿Cómo has utilizado el encapsulamiento para proteger los atributos de tus clases?
- **erroresComunes**: ¿Qué errores comunes has evitado al aplicar los principios de POO?
- **queDecisionesImplica**: ¿Qué decisiones has tomado al aplicar la abstracción en tu diseño?

## Criterios de Evaluacion

- Definición de clases y atributos según los principios de POO.
- Implementación de métodos con uso de polimorfismo.
- Encapsulamiento correcto de atributos.
- Abstracción adecuada de productos.

---

*Reto generado automaticamente por Challenge Generator - Pragma*
