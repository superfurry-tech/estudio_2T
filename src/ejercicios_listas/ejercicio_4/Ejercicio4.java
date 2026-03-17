package ejercicios_listas.ejercicio_4;

/*
 * Haz un método que calcule de forma aleatoria 5 números entre 1 y 10 sin que puedan repetirse y
 *           los devuelva dentro de una lista
 * */

import java.util.ArrayList;
import java.util.Random;

public class Ejercicio4 {
  static void main(String[] args) {
    Random generador = new Random();
    ArrayList<Integer> listaInteger = new ArrayList<>();
    while (listaInteger.size()<10) {
      int numero = generador.nextInt(10) + 1;
      if (!listaInteger.contains(numero)){
      listaInteger.add(numero);
      }
    }
    System.out.println(listaInteger);
  }
}
