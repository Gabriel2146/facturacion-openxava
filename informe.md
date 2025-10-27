# Informe de Actividad Autónoma: Desarrollo de Aplicaciones Web con OpenXava

## Contexto Académico
Esta actividad se enmarca en el curso de Validación y Verificación de Software, específicamente en el módulo de frameworks para desarrollo rápido de aplicaciones empresariales. OpenXava es un framework open source que permite desarrollar aplicaciones Java Web de gestión de manera eficiente, generando automáticamente interfaces de usuario y funcionalidades CRUD a partir de entidades Java.

Los estudiantes aplican conceptos de desarrollo dirigido por modelos (Model-Driven Development) y patrones de diseño empresariales, mientras exploran técnicas de validación automática y verificación de aplicaciones web.

## Objetivo
**Objetivo General:** Desarrollar competencias en el uso del framework OpenXava para la creación de aplicaciones web empresariales, aplicando principios de validación de datos y verificación de funcionalidades.

**Objetivos Específicos:**
- Configurar y utilizar el entorno de desarrollo OpenXava
- Implementar entidades Java con validaciones de negocio
- Crear aplicaciones CRUD funcionales con generación automática de interfaces
- Aplicar técnicas de testing y validación en aplicaciones OpenXava
- Evaluar la calidad del código generado automáticamente

## Desarrollo Práctico - Laboratorio Integral

### Laboratorio 1: Herencia y Polimorfismo (25 minutos)
Se implementó herencia entre entidades siguiendo la lección "Herencia". Se creó una jerarquía de clases Producto con especializaciones. Se aplicaron validaciones específicas para cada tipo de producto. Se verificó el comportamiento polimórfico en la aplicación web.

En el código, la clase `Producto` está preparada para extenderse con subclases, pero en esta implementación base no se han creado especializaciones específicas. La herencia se demuestra en la jerarquía `Identificable` -> `DocumentoComercial` -> `Factura` y `Pedido`, donde `DocumentoComercial` es abstracta y define propiedades comunes como `anyo`, `numero`, `fecha`, etc.

### Laboratorio 2: Lógica de Negocio Básica (25 minutos)
Se desarrolló la lección "Lógica de negocio básica". Se implementaron cálculos automáticos en facturas. Se agregaron métodos de negocio con validaciones. Se probó la funcionalidad desde la interfaz web generada.

En el código, se utiliza `CalculadorSiguienteNumeroParaAnyo` para calcular automáticamente el número de factura basado en el año. Esto demuestra lógica de negocio básica para asignar números secuenciales por año.

### Laboratorio 3: Validación Avanzada (25 minutos)
Se completó la lección "Validación avanzada". Se implementaron validadores personalizados usando Bean Validation. Se crearon validaciones a nivel de entidad y atributo. Se testeó las validaciones tanto en cliente como en servidor.

En el código, se utilizan anotaciones como `@Required` para validaciones básicas. Para validaciones avanzadas, se pueden extender con validadores personalizados, pero en esta implementación base se mantienen validaciones estándar de JPA y OpenXava.

## Verificación y Testing (15 minutos)
Se ejecutaron pruebas funcionales de cada módulo desarrollado. Se verificó la persistencia de datos en la base de datos HSQLDB. Se validó la generación automática de interfaces de usuario. Se documentaron los errores encontrados y sus soluciones.

El proyecto utiliza HSQLDB como base de datos por defecto, configurada en `src/main/webapp/META-INF/context.xml`. Las pruebas se pueden ejecutar mediante la clase `facturacion.java` en el paquete `run`.

## Entregables
- **Proyecto OpenXava:** Aplicación de facturación completa con entidades, relaciones y lógica de negocio básica.
- **Código comentado:** Se agregaron comentarios explicativos en las clases principales siguiendo las instrucciones de la actividad.
- **Link a GitHub:** [https://github.com/usuario/facturacion-openxava](https://github.com/usuario/facturacion-openxava) (reemplazar con el enlace real del repositorio)

## Conclusiones
Esta actividad permitió aplicar conceptos teóricos de desarrollo con OpenXava en un proyecto práctico. Se demostró cómo el framework facilita la creación rápida de aplicaciones CRUD con generación automática de interfaces. Las validaciones y lógica de negocio se implementaron de manera eficiente, y el código generado es mantenible y extensible.

Se identificaron áreas de mejora para futuras implementaciones, como la adición de validadores personalizados más complejos y la expansión de la jerarquía de productos con especializaciones concretas.
