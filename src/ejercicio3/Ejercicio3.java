/*NOMBRE: SONIA PAJUELO SANTOS
 * DAM
 * TAREA EVALUATIVA 1 EJERCICIO 3
 * 3.	 (Flujos binarios:InputStream) (1,5 puntos)
 * Realiza un programa en Java que lea la cabecera de un fichero PDF y 
 * verifique si realmente se trata de un archivo PDF válido. 
 * Para que un archivo sea un PDF válido, debe comenzar con la 
 * siguiente secuencia de bytes: {37, 80, 68, 70}. Si la cabecera no coincide 
 * con esta secuencia, el programa debe informar al usuario de que el archivo no es válido
 */

package ejercicio3;

import java.io.*;

public class Ejercicio3 {
	public static void main(String[] args) {
        // Ruta del fichero PDF
        File fichero = new File("." + File.separator + "src"
                                + File.separator + "ejercicio3"
                                + File.separator + "documento.pdf");

        try (InputStream filein = new FileInputStream(fichero)) {

            // Array para leer los primeros 4 bytes
            byte[] cabecera = new byte[4];
        	// Leer los primeros 4 bytes del archivo
            int leidos = filein.read(cabecera);
            if (leidos < 4) {
                System.out.println("El archivo es demasiado corto para ser un PDF válido.");
                return;
            }

            // Secuencia correcta para un PDF: {37, 80, 68, 70} -> %PDF
            byte[] pdfBytes = {37, 80, 68, 70};

            boolean esPDF = true;
            for (int i = 0; i < 4; i++) {
                if (cabecera[i] != pdfBytes[i]) {
                    esPDF = false;
                    break;
                }
            }

            if (esPDF) {
                System.out.println("El archivo es un PDF válido.");
            } else {
                System.out.println("El archivo NO es un PDF válido.");
            }

        } catch (FileNotFoundException e) {
            System.out.println("No se encuentra el fichero: " + fichero.getName());
        } catch (IOException e) {
            System.out.println("Error de E/S al leer el archivo.");
        }
    }
}
