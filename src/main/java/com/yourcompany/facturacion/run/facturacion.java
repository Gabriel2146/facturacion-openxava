package com.yourcompany.facturacion.run;

import org.openxava.util.AppServer;
import org.openxava.util.DBServer;

/**
 * Clase principal para ejecutar la aplicación de facturación OpenXava.
 *
 * Esta clase inicia el servidor de base de datos HSQLDB embebido y
 * arranca el servidor de aplicaciones OpenXava.
 *
 * Fase 1: Preparación y Configuración - Esta clase permite ejecutar
 * la aplicación completa con un solo comando, facilitando el desarrollo
 * y testing del sistema de facturación.
 *
 * Características:
 * - Inicia servidor de BD HSQLDB automáticamente
 * - Arranca servidor web OpenXava
 * - Configuración lista para desarrollo
 *
 * Para ejecutar: Botón derecho > Run As > Java Application
 */
public class facturacion {

	/**
	 * Método principal que inicia la aplicación.
	 *
	 * @param args Argumentos de línea de comandos (no utilizados)
	 * @throws Exception Si ocurre un error durante el inicio
	 *
	 * Fase 3: Verificación y Testing - Este método permite ejecutar
	 * la aplicación completa para verificar el funcionamiento de
	 * todas las entidades y relaciones implementadas.
	 */
	public static void main(String[] args) throws Exception {
		// Inicia el servidor de base de datos HSQLDB embebido
		// Para usar BD externa, comentar esta línea y configurar context.xml
		DBServer.start("facturacion-db");

		// Arranca el servidor de aplicaciones OpenXava
		// El parámetro "facturacion" indica el nombre del módulo
		AppServer.run("facturacion"); // Usa AppServer.run("") para funcionar en el contexto raíz
	}

}
