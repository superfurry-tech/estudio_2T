package mas_ejercicios_ppo.ejercicio_1;

/* Objetivo: Recorrer un ArrayList<Integer> con foreach y filtrar datos con if.
Enunciado: Crea un programa que tenga una lista de niveles de poder de distintos guerreros. Crea un método estático llamado mostrarPoderosos que reciba ese ArrayList. El método debe imprimir solo los niveles de poder que sean mayores a 9000.
*/

import java.util.ArrayList;
import java.util.Arrays;

public class Ejercicio1 {
  static void main(String[] args) {
    ArrayList<Integer> listaNivelesPoder = new ArrayList<>(Arrays.asList(1000, 3000, 5000, 10000, 11500));
    mostrarPoderosos(listaNivelesPoder);


  }
  public static void mostrarPoderosos(ArrayList<Integer> lista){
    for(Integer integer : lista){
      if (integer>9000){
        System.out.println(integer);
      }
    }
  }
}
