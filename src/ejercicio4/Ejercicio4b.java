/*
 *NOMBRE: Sonia Pajuelo Santos
 *DAM
 *Tarea Evaluativa 1 Unidad 1 Tarea 4b 
 * 
 * b). Desde la editorial quieren tener controlado el peso de sus personajes, ya que últimamente han hecho algún exceso que otro. 
 * Realiza un programa en java que te permita modificar los datos de un personaje. 
 * El programa recibe desde la línea de comandos el dni y el peso del último mes. 
 * Si el personaje no existe devolverá un mensaje de error,
 * sino mostrará en la consola el nombre del personaje y cuantos kilos ha engordado, 
 * adelgazado o si se mantiene en su peso. (1,5 puntos)

 */

package ejercicio4;

import java.io.*;
import java.util.*;

public class Ejercicio4b {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduzca el DNI (con letra) del personaje para control de peso: ");
        String dniBuscado = sc.nextLine().trim();

        System.out.print("Introduzca su peso actual: ");
        int pesoActual;
        try {
            pesoActual = Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Peso inválido.");
            return;
        }

        // Listas para almacenar los datos del archivo
        List<String> dnis = new ArrayList<>();
        List<String> noms = new ArrayList<>();
        List<Integer> pesos = new ArrayList<>();

        // Leer datos del archivo
        try (BufferedReader br = new BufferedReader(new FileReader("." + File.separator + "src" + File.separator + "ejercicio4" + File.separator + "ArraysTareaEvaluativa.txt"))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                linea = linea.trim();
                if (linea.startsWith("String[] dnis")) dnis = parseStringArray(linea);
                else if (linea.startsWith("String[] noms")) noms = parseStringArray(linea);
                else if (linea.startsWith("int[] pesos")) pesos = parseIntArray(linea);
            }
        } catch (IOException e) {
            System.out.println("Error leyendo el archivo: " + e.getMessage());
            return;
        }

        // Buscar el personaje por DNI
        int index = dnis.indexOf(dniBuscado);
        if (index == -1) {
            System.out.println("No existe ningún personaje con DNI " + dniBuscado + " en el fichero.");
            return;
        }

        String nombre = noms.get(index);
        int pesoAnterior = pesos.get(index);

        // Comparar peso
        if (pesoActual > pesoAnterior) {
            System.out.println(nombre + " ha engordado " + (pesoActual - pesoAnterior) + " kilos.");
        } else if (pesoActual < pesoAnterior) {
            System.out.println(nombre + " ha adelgazado " + (pesoAnterior - pesoActual) + " kilos.");
        } else {
            System.out.println(nombre + " se mantiene en su peso anterior.");
        }
        sc.close();
    }

    // Métodos para parsear arrays del archivo
    public static List<String> parseStringArray(String linea) {
        List<String> lista = new ArrayList<>();
        int start = linea.indexOf("{");
        int end = linea.indexOf("}");
        if (start >= 0 && end >= 0) {
            String[] valores = linea.substring(start + 1, end).split(",");
            for (String val : valores) {
                val = val.trim();
                if (val.startsWith("\"") && val.endsWith("\"")) val = val.substring(1, val.length() - 1);
                lista.add(val);
            }
        }
        return lista;
    }

    public static List<Integer> parseIntArray(String linea) {
        List<Integer> lista = new ArrayList<>();
        int start = linea.indexOf("{");
        int end = linea.indexOf("}");
        if (start >= 0 && end >= 0) {
            String[] valores = linea.substring(start + 1, end).split(",");
            for (String val : valores) lista.add(Integer.parseInt(val.trim()));
        }
        return lista;
    }
}
