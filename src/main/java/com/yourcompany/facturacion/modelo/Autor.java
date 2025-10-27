package com.yourcompany.facturacion.modelo;

import java.util.Collection;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.OneToMany;

import org.openxava.annotations.ListProperties;
import org.openxava.annotations.Required;

import lombok.Getter;
import lombok.Setter;

/**
 * Entidad Autor que representa los autores o creadores de productos.
 * Extiende de Identificable para heredar el OID único.
 *
 * Esta entidad gestiona la relación con productos, permitiendo
 * que múltiples productos estén asociados a un mismo autor.
 *
 * Laboratorio 1: Herencia y Polimorfismo - Autor hereda de Identificable,
 * demostrando herencia simple y obteniendo identificación única automática.
 *
 * Características:
 * - Nombre del autor (obligatorio)
 * - Colección de productos asociados
 * - Relación bidireccional con Producto
 *
 * Laboratorio 3: Validación Avanzada - El campo nombre es obligatorio
 * (@Required), generando validaciones automáticas en la interfaz.
 */
@Entity @Getter @Setter
public class Autor extends Identificable{

    /**
     * Nombre del autor o creador.
     * Campo obligatorio con longitud máxima de 50 caracteres.
     * Laboratorio 3: Validación Avanzada - @Required asegura que el campo
     * no puede estar vacío, con validación automática en cliente y servidor.
     */
    @Column(length=50) @Required
    String nombre;

    /**
     * Colección de productos creados por este autor.
     * Relación uno-a-muchos bidireccional con Producto.
     * Se visualiza como lista mostrando numero, descripcion y precio.
     * Laboratorio 1: Herencia y Polimorfismo - Los productos pueden tener
     * autores asociados, demostrando relaciones entre entidades heredadas.
     */
    @OneToMany(mappedBy="autor")
    @ListProperties("numero, descripcion, precio")
    Collection<Producto> productos;
}
