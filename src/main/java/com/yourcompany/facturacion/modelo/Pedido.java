package com.yourcompany.facturacion.modelo;

import javax.persistence.Entity;
import javax.persistence.ManyToOne;

import org.openxava.annotations.ReferenceView;
import org.openxava.annotations.View;

import lombok.Getter;
import lombok.Setter;

/**
 * Entidad Pedido que extiende DocumentoComercial.
 * Demuestra herencia y polimorfismo en el sistema de facturación.
 *
 * Un pedido puede estar asociado a una factura, creando una relación
 * maestro-detalle. Los pedidos heredan todas las propiedades de
 * DocumentoComercial pero tienen comportamientos específicos.
 *
 * Laboratorio 1: Herencia y Polimorfismo - Pedido hereda todas las
 * propiedades y métodos de DocumentoComercial, pero añade la capacidad
 * de asociarse a una factura. Esto demuestra cómo las subclases pueden
 * extender la funcionalidad base manteniendo compatibilidad.
 *
 * Características específicas de Pedido:
 * - Referencia opcional a una factura
 * - Vistas que incluyen/excluyen la factura según el contexto
 * - Participa en relaciones bidireccionales
 */
@Entity @Getter @Setter
@View( extendsView="super.DEFAULT", // La vista por defecto
members="factura { factura } "
)
@View( name="SinClienteNiFactura", // Una vista llamada SinClienteNiFactura
members=                       // que no incluye cliente ni factura
    "anyo, numero, fecha;" +   // Ideal para ser usada desde Factura
    "detalles;" +
    "observaciones"
)
public class Pedido extends DocumentoComercial{

    /**
     * Factura a la que está asociado este pedido.
     * Relación muchos-a-uno opcional con Factura.
     * Se visualiza usando la vista "SinClienteNiPedidos" de Factura.
     * Laboratorio 1: Herencia y Polimorfismo - Tanto Pedido como Factura
     * heredan de DocumentoComercial, permitiendo que un documento pueda
     * referenciar a otro del mismo tipo base.
     */
	@ManyToOne
    @ReferenceView("SinClienteNiPedidos") // Esta vista se usa para visualizar factura
    private Factura factura;
}
