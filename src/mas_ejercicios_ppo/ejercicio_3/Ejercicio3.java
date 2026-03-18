package mas_ejercicios_ppo.ejercicio_3;

/*
Objetivo: Encontrar el valor máximo en un ArrayList<Double> usando foreach.
Enunciado: La Marina tiene una lista con las recompensas (en millones de Berries) de varios piratas. Crea un método estático buscarRecompensaMaxima que reciba la lista y devuelva el valor más alto usando un bucle. Si la lista está vacía, debe devolver 0.0.
 */

import java.util.ArrayList;
import java.util.Arrays;

public class Ejercicio3 {
  static void main(String[] args) {
    ArrayList<Double> listaMarina = new ArrayList<>(Arrays.asList(1000.0, 200.0, 300.0, 400.0, 900.0, 450.0));
    System.out.printf("\nRecompensa máxima: %.2f millones de Berries\n", buscarRecompensaMaxima(listaMarina));



  }

  static Double buscarRecompensaMaxima(ArrayList<Double> lista) {
    Double maximo = lista.getFirst();
    for (Double d : lista) {
      if (d > maximo) {
        maximo = d;
      }
    }
    return maximo;
  }
}
