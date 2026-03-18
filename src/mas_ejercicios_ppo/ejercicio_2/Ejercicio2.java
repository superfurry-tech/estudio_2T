package mas_ejercicios_ppo.ejercicio_2;

/*
Objetivo: Búsqueda en un ArrayList<String> usando un bucle for tradicional y métodos de String.
Enunciado: Tienes una lista de nombres de Pokémon. Crea un método estático contarPorLetra que reciba el ArrayList y una letra (char). El método debe devolver cuántos Pokémon empiezan por esa letra.
 */

import java.util.ArrayList;
import java.util.Arrays;

public class Ejercicio2 {
  static  char letraBuscada = 'A';
  static void main(String[] args) {
    ArrayList<String> nombres = new ArrayList<>(Arrays.asList("Ana", "Blas", "Carlos", "Daniel", "Eduardo", "Asier"));
    System.out.println(nombres);

    System.out.println("Nombres que empiezan por la letra " + letraBuscada + ": " + contarPorLetra(nombres, letraBuscada));
  }

  static int contarPorLetra(ArrayList<String> lista, char c) {
    int contador = 0;
    for (String nombre : lista) {
      if (nombre.toUpperCase().charAt(0) == letraBuscada) {
        contador++;
      }
    }
    return contador;
  }
}
