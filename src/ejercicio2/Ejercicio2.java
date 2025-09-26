/*NOMBRE: SONIA PAJUELO SANTOS
 * DAM
 * TAREA EVALUATIVA 1 EJERCICIO 2
 * 2.	 Flujos de caracteres: (BufferedReader, BufferedWriter) (1,5 puntos)
Crea un programa en Java que lea un archivo de texto y determine cuál es la palabra más larga que contiene. 
El programa debe mostrar esa palabra por pantalla.
 */

package ejercicio2;

import java.io.*;

public class Ejercicio2 {
	public static void main(String[] args) {

		File fic = new File(
				"." + File.separator + "src" + File.separator + "ejercicio2" + File.separator + "fichero2.txt");// declara
																												// fichero

		File ficheroSalida2 = new File(
				"." + File.separator + "src" + File.separator + "ejercicio2" + File.separator + "fichero2_salida.txt");

		try (BufferedReader br = new BufferedReader(new FileReader(fic));
				BufferedWriter bw = new BufferedWriter(new FileWriter(ficheroSalida2))) {

			String linea;
			String palabraMasLarga = "";

			while ((linea = br.readLine()) != null) {
				// Dividir la linea en palabras
				String[] palabras = linea.split("\\s+");
				for (String palabra : palabras) {
					if (palabra.length() > palabraMasLarga.length()) {
						palabraMasLarga = palabra;
					}
				}
			}
			// Mostrar palabra por consola
			System.out.println(palabraMasLarga);

			// Escribir la palabra mas larga en el fichero de salida
			bw.write(palabraMasLarga);

		} catch (FileNotFoundException fn) {
			System.out.println("No se encuentra el fichero");
		} catch (IOException io) {
			System.out.println("Error de E/S ");
		}

	}
}
