package com.yourcompany.facturacion.modelo;

import javax.persistence.Column;
import javax.persistence.Embeddable;

import lombok.Getter;
import lombok.Setter;

/**
 * Clase embebida que representa una dirección postal.
 * Se utiliza dentro de la entidad Cliente para almacenar información de dirección.
 *
 * Esta clase demuestra el patrón de composición en JPA, donde una entidad
 * contiene otra clase como parte de sus datos. Los campos de Direccion
 * se almacenan en la misma tabla que Cliente.
 *
 * Campos incluidos:
 * - Vía pública (calle, avenida, etc.)
 * - Código postal
 * - Municipio
 * - Provincia
 *
 * Laboratorio 3: Validación Avanzada - Podría beneficiarse de validaciones
 * personalizadas para códigos postales específicos de países o formatos
 * de dirección particulares.
 */
@Embeddable // Usamos @Embeddable en vez de @Entity
@Getter @Setter
public class Direccion {

    /**
     * Nombre de la vía pública (calle, avenida, plaza, etc.).
     * Longitud máxima de 30 caracteres.
     */
    @Column(length = 30) // Los miembros se anotan igual que en las entidades
    String viaPublica;

    /**
     * Código postal de la dirección.
     * Valor entero con longitud máxima de 5 dígitos.
     */
    @Column(length = 5)
    int codigoPostal;

    /**
     * Municipio o ciudad de la dirección.
     * Longitud máxima de 20 caracteres.
     */
    @Column(length = 20)
    String municipio;

    /**
     * Provincia o estado de la dirección.
     * Longitud máxima de 30 caracteres.
     */
    @Column(length = 30)
    String provincia;

}
