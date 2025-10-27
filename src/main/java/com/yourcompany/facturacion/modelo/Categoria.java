package com.yourcompany.facturacion.modelo;

import javax.persistence.Column;
import javax.persistence.Entity;

import lombok.Getter;
import lombok.Setter;

/**
 * Entidad Categoria que representa categorías de productos.
 * Extiende de Identificable para heredar el OID único.
 *
 * Esta entidad demuestra herencia simple y es utilizada por
 * la entidad Producto para clasificar los productos del catálogo.
 *
 * Laboratorio 1: Herencia y Polimorfismo - Categoria hereda de Identificable,
 * obteniendo automáticamente un OID único generado por UUID. Esto permite
 * que las categorías sean identificadas de manera única en el sistema.
 *
 * Características:
 * - Descripción de la categoría
 * - OID heredado de Identificable
 * - Relación con productos (uno-a-muchos)
 */
@Entity @Getter @Setter
public class Categoria extends Identificable { // Extiende de Identificable

    /**
     * Descripción de la categoría.
     * Campo de texto con longitud máxima de 50 caracteres.
     * Describe el tipo o clasificación de productos.
     */
    @Column(length=50)
    String descripcion;
}
