package ejercicios_listas.ejercicio_1;

/*
 * Instancia un ArrayList de objetos Integer (ya que no puede almacenar tipos primitivos)
 * Haz un método de tal forma que el ArrayList se rellene con 5 números que meta el usuario
 * por teclado, ni más, ni menos y devuelva el ArrayList completo con los números
 * */

import java.util.ArrayList;
import java.util.Scanner;

public class Ejercicio1 {
  static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    ArrayList<Integer> listaInteger = new ArrayList<>();

    for (int i = 0; i < 5; i++) {
      System.out.print("Número " + (i+1) + ": ");
      Integer numero = sc.nextInt();
      listaInteger.add(numero);
    }

    System.out.println(listaInteger);

  }


}
