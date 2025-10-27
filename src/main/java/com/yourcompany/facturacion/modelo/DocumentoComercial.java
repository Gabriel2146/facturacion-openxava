package com.yourcompany.facturacion.modelo;

import java.time.LocalDate;
import java.util.Collection;

import javax.persistence.Column;
import javax.persistence.ElementCollection;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.ManyToOne;

import org.openxava.annotations.DefaultValueCalculator;
import org.openxava.annotations.ListProperties;
import org.openxava.annotations.PropertyValue;
import org.openxava.annotations.ReferenceView;
import org.openxava.annotations.Required;
import org.openxava.annotations.TextArea;
import org.openxava.annotations.View;
import org.openxava.calculators.CurrentLocalDateCalculator;
import org.openxava.calculators.CurrentYearCalculator;

import com.yourcompany.facturacion.calculadores.CalculadorSiguienteNumeroParaAnyo;

import lombok.Getter;
import lombok.Setter;

/**
 * Clase abstracta base para documentos comerciales (Factura, Pedido).
 * Demuestra herencia y polimorfismo en OpenXava.
 *
 * Esta clase define propiedades comunes a todos los documentos comerciales:
 * - Identificación (año, número, fecha)
 * - Cliente asociado
 * - Detalles del documento
 * - Observaciones
 *
 * Utiliza calculadores automáticos para generar valores por defecto.
 * Las subclases Factura y Pedido heredan estas propiedades y comportamientos.
 *
 * Laboratorio 1: Herencia y Polimorfismo - Esta clase abstracta es la base
 * de la jerarquía de documentos comerciales, permitiendo polimorfismo
 * en las operaciones CRUD generadas automáticamente por OpenXava.
 */
@View(members= // Esta vista no tiene nombre, por tanto será la vista usada por defecto
"anyo, numero, fecha;" + // Separados por coma significa en la misma línea
"cliente;" + // Punto y coma significa nueva línea
"detalles;" +
"observaciones"
)

@Entity @Getter @Setter
@View(members=
"anyo, numero, fecha," + // Los miembros para la cabecera en una línea
"datos {" + // Una pestaña 'datos' para los datos principales del documento
    "cliente;" +
    "detalles;" +
    "observaciones" +
"}"
)
abstract public class DocumentoComercial extends Identificable{

    /**
     * Año del documento.
     * Se calcula automáticamente con el año actual.
     * Laboratorio 2: Lógica de Negocio Básica - Calculador automático.
     */
    @Column(length=4)
    @DefaultValueCalculator(CurrentYearCalculator.class) // Año actual
    int anyo;

    /**
     * Número secuencial del documento dentro del año.
     * Se calcula automáticamente usando CalculadorSiguienteNumeroParaAnyo.
     * Garantiza números únicos por año.
     * Laboratorio 2: Lógica de Negocio Básica - Calculador personalizado.
     */
    @Column(length=6)
    @DefaultValueCalculator(value=CalculadorSiguienteNumeroParaAnyo.class,
        properties=@PropertyValue(name="anyo") // Para inyectar el valor de anyo de Factura
                                               // en el calculador antes de llamar a calculate()
    )
    int numero;

    /**
     * Fecha del documento.
     * Obligatoria, se calcula automáticamente con la fecha actual.
     * Laboratorio 2: Lógica de Negocio Básica - Calculador automático.
     */
    @Required
    @DefaultValueCalculator(CurrentLocalDateCalculator.class) // Fecha actual
    LocalDate fecha;

    /**
     * Observaciones adicionales del documento.
     * Campo de texto largo.
     */
    @TextArea
    String observaciones;

    /**
     * Cliente asociado al documento.
     * Relación obligatoria muchos-a-uno con carga diferida.
     * Se visualiza usando la vista "Simple" del cliente.
     * Laboratorio 3: Validación Avanzada - Relación obligatoria.
     */
    @ManyToOne(fetch=FetchType.LAZY, optional=false)
    @ReferenceView("Simple") // La vista llamada 'Simple' se usará para visualizar esta referencia
    Cliente cliente;

    /**
     * Colección de detalles del documento.
     * Cada detalle incluye producto y cantidad.
     * Se visualiza como lista con propiedades específicas.
     */
    @ElementCollection
    @ListProperties("producto.numero, producto.descripcion, cantidad")
    Collection<Detalle> detalles;
}
