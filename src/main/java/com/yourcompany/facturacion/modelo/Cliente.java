package com.yourcompany.facturacion.modelo;

import javax.persistence.Column;
import javax.persistence.Embedded;
import javax.persistence.Entity;
import javax.persistence.Id;

import org.openxava.annotations.Required;
import org.openxava.annotations.View;

import lombok.Getter;
import lombok.Setter;

/**
 * Entidad Cliente que representa a los clientes del sistema de facturación.
 * Incluye validaciones avanzadas y vistas personalizadas para OpenXava.
 *
 * Esta entidad demuestra:
 * - Validaciones a nivel de atributo (@Required)
 * - Vistas personalizadas para diferentes contextos
 * - Composición con clases embebidas (Direccion)
 *
 * Laboratorio 3: Validación Avanzada - Implementa validaciones usando
 * anotaciones JPA estándar (@Required) que se traducen automáticamente
 * en validaciones del lado cliente y servidor en OpenXava.
 */
@Entity  // Esto marca la clase Cliente como una entidad
@Getter @Setter // Esto hace los campos a continuación públicamente accesibles
@View(name="Simple", // Esta vista solo se usará cuando se especifique 'Simple'
members="numero, nombre" // Muestra únicamente numero y nombre en la misma línea
)
public class Cliente {

    /**
     * Número identificador único del cliente.
     * Es la clave primaria y es obligatoria por defecto.
     * Longitud máxima de 6 caracteres.
     */
    @Id  // La propiedad numero es la clave.  Las claves son obligatorias (required) por defecto
    @Column(length=6)  // La longitud de columna se usa a nivel UI y a nivel DB
    int numero;

    /**
     * Nombre del cliente.
     * Campo obligatorio con validación automática.
     * Longitud máxima de 50 caracteres.
     * Laboratorio 3: Validación Avanzada - @Required asegura que el campo
     * no puede estar vacío, generando validaciones tanto en cliente como servidor.
     */
    @Column(length=50) // La longitud de columna se usa a nivel UI y a nivel DB
    @Required  // Se mostrará un error de validación si la propiedad nombre se deja en blanco
    String nombre;

    /**
     * Dirección del cliente.
     * Composición con clase embebida Direccion.
     * Los campos de dirección se almacenan en la misma tabla que Cliente.
     */
    @Embedded // Así para referenciar a una clase incrustable
    Direccion direccion; // Una referencia Java convencional
}
