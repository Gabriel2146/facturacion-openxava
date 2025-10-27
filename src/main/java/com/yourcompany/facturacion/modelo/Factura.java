package com.yourcompany.facturacion.modelo;

import java.util.Collection;

import javax.persistence.Entity;
import javax.persistence.OneToMany;

import org.openxava.annotations.CollectionView;
import org.openxava.annotations.View;

import lombok.Getter;
import lombok.Setter;

/**
 * Entidad Factura que extiende DocumentoComercial.
 * Demuestra herencia y polimorfismo en el sistema de facturación.
 *
 * Una factura puede contener múltiples pedidos asociados, creando
 * una relación maestro-detalle compleja.
 *
 * Laboratorio 1: Herencia y Polimorfismo - Factura hereda todas las
 * propiedades y comportamientos de DocumentoComercial, demostrando
 * cómo OpenXava maneja automáticamente el polimorfismo en las
 * interfaces generadas.
 *
 * Características específicas de Factura:
 * - Contiene una colección de pedidos asociados
 * - Vistas personalizadas que incluyen/excluyen pedidos según el contexto
 * - Relación bidireccional con Pedido
 */
@Entity @Getter @Setter
@View( extendsView="super.DEFAULT", // La vista por defecto
members="pedidos { pedidos } "
)
@View( name="SinClienteNiPedidos", // Una vista llamada SinClienteNiPedidos
members=                       // que no incluye cliente ni pedidos
    "anyo, numero, fecha;" +   // Ideal para usarse desde Pedido
    "detalles;" +
    "observaciones"
)
public class Factura extends DocumentoComercial{

    /**
     * Colección de pedidos asociados a esta factura.
     * Relación uno-a-muchos bidireccional con Pedido.
     * Se visualiza usando la vista "SinClienteNiFactura" de Pedido.
     * Laboratorio 1: Herencia y Polimorfismo - Los pedidos heredan
     * propiedades de DocumentoComercial, pero se visualizan de forma
     * específica cuando están asociados a una factura.
     */
	@OneToMany(mappedBy="factura")
    @CollectionView("SinClienteNiFactura") // Esta vista se usa para visualizar pedidos
    private Collection<Pedido> pedidos;
}
