package com.yourcompany.facturacion.modelo;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;

import org.openxava.annotations.DescriptionsList;
import org.openxava.annotations.Files;
import org.openxava.annotations.Required;
import org.openxava.annotations.TextArea;

import lombok.Getter;
import lombok.Setter;

/**
 * Entidad Producto que representa un producto en el sistema de facturación.
 * Esta clase demuestra herencia y polimorfismo, ya que puede ser extendida
 * para crear especializaciones de productos con validaciones específicas.
 *
 * En el contexto de OpenXava, esta entidad genera automáticamente:
 * - Interfaz CRUD completa
 * - Formularios de alta, baja, modificación y consulta
 * - Validaciones automáticas basadas en anotaciones
 *
 * Laboratorio 1: Herencia y Polimorfismo - Esta clase base puede ser extendida
 * para crear productos especializados (ej: ProductoFisico, ProductoDigital)
 * con validaciones específicas para cada tipo.
 */
@Entity @Getter @Setter
public class Producto {

    /**
     * Número identificador único del producto.
     * Es la clave primaria de la entidad.
     * Validación: Campo obligatorio implícito por ser @Id.
     */
    @Id @Column(length=9)
    int numero;

    /**
     * Descripción del producto.
     * Campo obligatorio con longitud máxima de 50 caracteres.
     * Validación: @Required asegura que no puede estar vacío.
     */
    @Column(length=50) @Required
    String descripcion;

    /**
     * Categoría a la que pertenece el producto.
     * Relación muchos-a-uno con carga diferida (lazy loading).
     * Se visualiza como un combo desplegable en la interfaz.
     * Validación: Puede ser opcional (optional=true).
     */
    @ManyToOne( // La referencia se almacena como una relación en la base de datos
            fetch=FetchType.LAZY, // La referencia se carga bajo demanda
            optional=true) // La referencia puede estar sin valor
    @DescriptionsList // Así la referencia se visualiza usando un combo
    Categoria categoria; // Una referencia Java convencional

    /**
     * Galería de fotos del producto.
     * Utiliza el sistema de archivos de OpenXava para gestión de imágenes.
     * Almacena una clave de 32 caracteres para la galería.
     */
    @Files// Una galería de fotos completa está disponible
    @Column(length=32) // La cadena de 32 de longitud es para almacenar la clave de la galería
    String fotos;

    /**
     * Observaciones adicionales sobre el producto.
     * Campo de texto largo que se renderiza como área de texto.
     */
    @TextArea // Esto es para un texto grande, se usará un área de texto o equivalente
    String observaciones;

    /**
     * Autor o creador del producto.
     * Relación muchos-a-uno con carga diferida.
     * Se visualiza como combo desplegable.
     */
    @ManyToOne(fetch=FetchType.LAZY)
    @DescriptionsList
    Autor autor;
}
