package mas_ejercicios_ppo.ejercicio_4;

/*
Objetivo: Uso del bucle while para buscar en un ArrayList<String> y detenerse al encontrarlo.
Enunciado: Tienes una lista de "Dones" (Quirks) registrados. Crea un método estático existeDon que reciba la lista y el nombre de un Don a buscar. Usa un bucle while para recorrer la lista. Si lo encuentra, devuelve true inmediatamente. Si llega al final sin encontrarlo, devuelve false.
 */

import java.util.ArrayList;
import java.util.Arrays;

public class Ejercicio4 {
  static String nombre = "Juan";
  static void main(String[] args) {
    ArrayList<String> listaDones = new ArrayList<>(Arrays.asList("Ana", "Blas", "Carlos", "Daniel", "Eduardo", "Fernando"));
    if (existeDon(listaDones, nombre)){
      System.out.println("Encontrado");
    } else {
      System.out.println("No encontrado");
    }
  }

  static boolean existeDon(ArrayList<String> lista, String nombre) {
    for (String n : lista) {
      if (n.equalsIgnoreCase(nombre)){
        return true;
      }
    }
    return false;
  }
}
