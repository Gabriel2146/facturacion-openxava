package com.yourcompany.facturacion.modelo;

import javax.persistence.Embeddable;
import javax.persistence.FetchType;
import javax.persistence.ManyToOne;

import lombok.Getter;
import lombok.Setter;

/**
 * Clase embebida que representa el detalle de un documento comercial.
 * Contiene la información de un producto específico en un documento (Factura/Pedido).
 *
 * Esta clase demuestra composición en JPA, siendo embebida dentro de
 * DocumentoComercial. Cada documento puede tener múltiples detalles.
 *
 * Características:
 * - Cantidad del producto en el documento
 * - Referencia al producto específico
 * - Relación opcional con Producto (puede no existir producto asignado)
 *
 * Laboratorio 3: Validación Avanzada - Aunque no tiene validaciones explícitas
 * en esta implementación, podría extenderse con validadores personalizados
 * para cantidades mínimas/máximas o productos específicos.
 */
@Embeddable @Getter @Setter
public class Detalle {

    /**
     * Cantidad del producto en este detalle.
     * Valor entero que representa cuántas unidades del producto.
     */
    int cantidad;

    /**
     * Producto asociado a este detalle.
     * Relación muchos-a-uno opcional con Producto.
     * Carga diferida para optimizar rendimiento.
     */
    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    Producto producto;

}
