package com.yourcompany.facturacion.modelo;

import javax.persistence.Column;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.MappedSuperclass;

import org.hibernate.annotations.GenericGenerator;
import org.openxava.annotations.Hidden;

import lombok.Getter;
import lombok.Setter;

/**
 * Superclase mapeada base para todas las entidades que requieren identificación única.
 * Proporciona un OID (Object Identifier) generado automáticamente.
 *
 * Esta clase es fundamental en la arquitectura del sistema, ya que:
 * - Todas las entidades heredan de ella para tener un identificador único
 * - El OID se genera automáticamente usando UUID
 * - Está oculto en las interfaces de usuario (@Hidden)
 * - Es la base de la jerarquía de herencia del modelo
 *
 * Laboratorio 1: Herencia y Polimorfismo - Esta clase es la raíz de la
 * jerarquía de herencia, siendo extendida por DocumentoComercial y otras
 * entidades futuras. Demuestra herencia múltiple niveles.
 */
@MappedSuperclass // Marcada como una superclase mapeada en vez de como una entidad
@Getter @Setter
public class Identificable {

    /**
     * Identificador único universal (UUID) para la entidad.
     * Se genera automáticamente y está oculto en la interfaz de usuario.
     * Es la clave primaria para todas las entidades que heredan de Identificable.
     * Laboratorio 1: Herencia y Polimorfismo - Todas las entidades del sistema
     * heredan este OID, permitiendo identificación única y polimorfismo.
     */
    @Id @GeneratedValue(generator="system-uuid") @Hidden
    @GenericGenerator(name="system-uuid", strategy = "uuid")
    @Column(length=32)
    String oid; // La definición de propiedad incluye anotaciones de OpenXava y JPA

}
