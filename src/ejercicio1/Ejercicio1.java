/* NOMBRE: SONIA PAJUELO SANTOS
 * DAM
 * TAREA EVALUATIVA 1 EJERCICIO 1
 * 
 * 1.	Flujos de caracteres: (FileReader, FileWriter) (1,5 puntos)
Escribe un programa en Java que lea una línea de texto desde un archivo y devuelva la misma línea, 
pero con las palabras invertidas individualmente. Es decir, si el archivo contiene "Hola Mundo", 
el archivo de salida debería contener "aloH odnuM".
 */

package ejercicio1;

import java.io.*;

public class Ejercicio1 {

	public static void main(String[] args) throws IOException {
		File fichero = new File(
				"." + File.separator + "src" + File.separator + "ejercicio1" + File.separator + "fichero1.txt");
		FileReader fic = new FileReader(fichero); // crear el flujo de entrada

		File ficheroSalida = new File(
				"." + File.separator + "src" + File.separator + "ejercicio1" + File.separator + "ficheroSalida.txt");
		FileWriter salida = new FileWriter(ficheroSalida); // crear el flujo de salida

		// Leer el contenido y guardarlo en un String
		int i;
		StringBuilder linea = new StringBuilder();
		while ((i = fic.read()) != -1 && i != '\n' && i != '\r') {
			linea.append((char) i);
		}
		// Invertir cada palabra de manera individual
		String[] palabras = linea.toString().split(" ");
		StringBuilder resultado = new StringBuilder();
		for (int j = 0; j < palabras.length; j++) {
			String invertida = new StringBuilder(palabras[j]).reverse().toString();
			resultado.append(invertida);

			if (j < palabras.length - 1) {
				resultado.append(" ");
			}
		}
		// Mostrar en consola
		System.out.println("\"" + resultado + "\"");

		// Escribir en el fichero de salida
		salida.write(resultado.toString());

		// Cerrar flujos
		fic.close();
		salida.close();
	}
}
