/*NOMBRE: SONIA PAJUELO SANTOS
 * DAM
 * TAREA EVALUATIVA 1 EJERCICIO 4A
 * 4.	 (Acceso Aleatorio: RandomAccessFile)
 * Desde la editorial Marvel te han contratado para hacer una aplicación que 
 * gestione los datos de sus superhéroes y supervillanos. Para almacenar la
 * información han decidido utilizar ficheros de distintas clases.
 * 
 * a). Realiza un programa en java para guardar datos de personajes en un fichero aleatorio, 
 * dale el nombre Marvel.dat. Introduce la información de los personajes a partir de los arrays 
 * que se te proporcionan en la plataforma Moodle. Cuando termine de realizar la carga de datos 
 * deberá informar al usuario de que la carga se ha realizado satisfactoriamente o no. 
 */

package ejercicio4;

import java.io.*;

public class Ejercicio4a {

    // Escribir cadenas con longitud fija
    public static void writeFixedString(String text, int length, RandomAccessFile raf) throws IOException {
        StringBuilder sb = new StringBuilder(text);
        sb.setLength(length); // rellena con espacios
        raf.writeChars(sb.toString());
    }

    // Convertir línea a int[]
    public static int[] parseIntArray(String line) {
        line = line.substring(line.indexOf("{") + 1, line.indexOf("}"));
        String[] parts = line.split(",");
        int[] arr = new int[parts.length];
        for (int i = 0; i < parts.length; i++) arr[i] = Integer.parseInt(parts[i].trim());
        return arr;
    }

    // Convertir línea a String[]
    public static String[] parseStringArray(String line) {
        line = line.substring(line.indexOf("{") + 1, line.indexOf("}"));
        String[] parts = line.split(",");
        for (int i = 0; i < parts.length; i++) parts[i] = parts[i].trim().replace("\"", "");
        return parts;
    }

    public static void main(String[] args) {
        String inputFile = "." + File.separator + "src" + File.separator + "ejercicio4" + File.separator + "ArraysTareaEvaluativa.txt";
        String outputFile = "." + File.separator + "src" + File.separator + "ejercicio4" + File.separator + "Marvel.dat";

        try (BufferedReader br = new BufferedReader(new FileReader(inputFile));
             RandomAccessFile raf = new RandomAccessFile(outputFile, "rw")) {

            // Leer las 7 líneas de arrays directamente
            String[] lines = new String[7];
            int index = 0;
            String line;
            while ((line = br.readLine()) != null && index < 7) {
                if (line.contains("=")) lines[index++] = line;
            }

            // Parsear arrays
            int[] ids = parseIntArray(lines[0]);
            String[] dnis = parseStringArray(lines[1]);
            String[] noms = parseStringArray(lines[2]);
            String[] identidades = parseStringArray(lines[3]);
            String[] tipos = parseStringArray(lines[4]);
            int[] pesos = parseIntArray(lines[5]);
            int[] alturas = parseIntArray(lines[6]);

            // Limpiar fichero antes de escribir
            raf.setLength(0);

            // Escribir registros
            for (int i = 0; i < ids.length; i++) {
                raf.writeInt(ids[i]);
                writeFixedString(dnis[i], 9, raf);
                writeFixedString(noms[i], 10, raf);
                writeFixedString(identidades[i], 20, raf);
                writeFixedString(tipos[i], 10, raf);
                raf.writeInt(pesos[i]);
                raf.writeInt(alturas[i]);
            }

            System.out.println("La carga de los personajes ha terminado correctamente.");

        } catch (Exception e) {
            System.out.println("Error al cargar datos: " + e.getMessage());
            e.printStackTrace();
        }
    }
}