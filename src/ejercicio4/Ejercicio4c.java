/*NOMBRE: SONIA PAJUELO SANTOS
*DAM
*TAREA EVALUATIVA 1 EJERCICIO 4C
*c). Realiza un programa en Java que te permita visualizar los personajes 
*de un tipo concreto (héroe o villano). El programa recibe desde la línea 
*de comandos el tipo de personaje y visualiza cuantos personajes hay de dicho
* tipo y todos los datos de dichos personajes. Verifica que exista dicho tipo en el fichero, 
* si no existe saca un mensaje de error por pantalla.
*/

package ejercicio4;


import java.io.*;
import java.util.*;

class Personaje {
    String dni;
    String nombre;
    String identidad;
    String tipo;
    int peso;
    int altura;

    public Personaje(String dni, String nombre, String identidad, String tipo, int peso, int altura) {
        this.dni = dni;
        this.nombre = nombre;
        this.identidad = identidad;
        this.tipo = tipo;
        this.peso = peso;
        this.altura = altura;
    }

    @Override
    public String toString() {
        return "Personaje [dni=" + dni +
               ", nombre=" + nombre +
               " , identidad=" + identidad +
               " , tipo=" + tipo +
               " , peso=" + peso +
               ", altura=" + altura + "]";
    }
}

public class Ejercicio4c {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce un tipo de personaje: ");
        String tipoBuscado = sc.nextLine().trim().toLowerCase();

        List<Integer> ids = new ArrayList<>();
        List<String> dnis = new ArrayList<>();
        List<String> noms = new ArrayList<>();
        List<String> identidades = new ArrayList<>();
        List<String> tipos = new ArrayList<>();
        List<Integer> pesos = new ArrayList<>();
        List<Integer> alturas = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader("." + File.separator + "src" + File.separator + "ejercicio4" + File.separator + "ArraysTareaEvaluativa.txt"))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                linea = linea.trim();
                
                if (linea.startsWith("int [] ids")) {
                    ids = parseIntArray(linea);
                } else if (linea.startsWith("String[] dnis")) {
                    dnis = parseStringArray(linea);
                } else if (linea.startsWith("String[] noms")) {
                    noms = parseStringArray(linea);
                } else if (linea.startsWith("String[] identidades")) {
                    identidades = parseStringArray(linea);
                } else if (linea.startsWith("String[] tipos")) {
                    tipos = parseStringArray(linea);
                } else if (linea.startsWith("int[] pesos")) {
                    pesos = parseIntArray(linea);
                } else if (linea.startsWith("int[] alturas")) {
                    alturas = parseIntArray(linea);
                }
            }
        } catch (IOException e) {
            System.out.println("Error leyendo el archivo: " + e.getMessage());
            return;
        }

        List<Personaje> encontrados = new ArrayList<>();
        for (int i = 0; i < ids.size(); i++) {
            if (tipos.get(i).equalsIgnoreCase(tipoBuscado)) {
                encontrados.add(new Personaje(
                        dnis.get(i),
                        noms.get(i),
                        identidades.get(i),
                        tipos.get(i),
                        pesos.get(i),
                        alturas.get(i)
                ));
            }
        }

        if (encontrados.isEmpty()) {
            System.out.println("No existe " + tipoBuscado + "s en el fichero");
        } else {
            System.out.println("Se han encontrado " + encontrados.size() + " " + tipoBuscado + "s.");
            for (Personaje p : encontrados) {
                System.out.println(p);
            }
        }
        sc.close();
    }

    public static List<Integer> parseIntArray(String linea) {
        List<Integer> lista = new ArrayList<>();
        int start = linea.indexOf("{");
        int end = linea.indexOf("}");
        if (start >= 0 && end >= 0) {
            String[] valores = linea.substring(start + 1, end).split(",");
            for (String val : valores) {
                lista.add(Integer.parseInt(val.trim()));
            }
        }
        return lista;
    }

    public static List<String> parseStringArray(String linea) {
        List<String> lista = new ArrayList<>();
        int start = linea.indexOf("{");
        int end = linea.indexOf("}");
        if (start >= 0 && end >= 0) {
            String[] valores = linea.substring(start + 1, end).split(",");
            for (String val : valores) {
                val = val.trim();
                if (val.startsWith("\"") && val.endsWith("\"")) {
                    val = val.substring(1, val.length() - 1);
                }
                lista.add(val);
            }
        }
        return lista;
    }
}
