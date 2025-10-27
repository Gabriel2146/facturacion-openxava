package com.yourcompany.facturacion.calculadores;

import javax.persistence.Query;

import org.openxava.calculators.ICalculator;
import org.openxava.jpa.XPersistence;

import lombok.Getter;
import lombok.Setter;

/**
 * Calculador personalizado para generar números secuenciales de documentos por año.
 * Implementa lógica de negocio básica para asignar números únicos dentro de cada año.
 *
 * Este calculador se utiliza en la entidad DocumentoComercial para el campo 'numero'.
 * Busca el último número asignado para el año especificado y devuelve el siguiente.
 *
 * Laboratorio 2: Lógica de Negocio Básica - Demuestra cómo implementar calculadores
 * personalizados que encapsulan reglas de negocio complejas, como la numeración
 * secuencial por año.
 *
 * Características:
 * - Thread-safe (cada instancia maneja un año específico)
 * - Manejo de casos donde no existen documentos previos en el año
 * - Utiliza consultas JPQL para acceder a la base de datos
 */
public class CalculadorSiguienteNumeroParaAnyo implements ICalculator { // Un calculador tiene que implementar ICalculator

    /**
     * Año para el cual se calculará el siguiente número.
     * Este valor se inyecta automáticamente por OpenXava antes de llamar a calculate().
     */
    @Getter @Setter
    int anyo; // Este valor se inyecta antes de calcular

    /**
     * Calcula el siguiente número disponible para el año especificado.
     *
     * @return El siguiente número secuencial (1 si es el primer documento del año)
     * @throws Exception Si ocurre un error en la consulta a la base de datos
     *
     * Laboratorio 2: Lógica de Negocio Básica - Implementa la regla de negocio
     * de numeración secuencial, consultando la base de datos para determinar
     * el último número utilizado.
     */
    public Object calculate() throws Exception {
        // Consulta JPQL para encontrar el máximo número del año especificado
        Query query = XPersistence.getManager().createQuery(
            "select max(f.numero) from " +
            "DocumentoComercial f " + // DocumentoComercial en vez de Factura
            "where f.anyo = :anyo");

        // Inyecta el parámetro del año en la consulta
        query.setParameter("anyo", anyo);

        // Ejecuta la consulta y obtiene el último número
        Integer ultimoNumero = (Integer) query.getSingleResult();

        // Retorna 1 si no hay documentos previos, o el siguiente número
        return ultimoNumero == null ? 1 : ultimoNumero + 1;
    }

}
