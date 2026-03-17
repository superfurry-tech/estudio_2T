package ejercicios_listas.ejercicio_2;

/*
 * Instancia un ArrayList de objetos Integer (ya que no puede almacenar tipos primitivos)
 * Haz que el ArrayList se rellene con 5 números que meta el usuario por teclado, ni más, ni menos
 * Haz un método calculoSuma() que calcula la suma del total de los números
 * */

import java.util.ArrayList;
import java.util.Scanner;

public class Ejercicio2 {
  static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    ArrayList<Integer> listaInteger = new ArrayList<>();

    for (int i = 0; i < 5; i++) {
      System.out.print("Número " + (i+1) + ": ");
      Integer numero = sc.nextInt();
      listaInteger.add(numero);
    }

    System.out.println(listaInteger);

    Integer resultadoSuma = calcularSuma(listaInteger);
    System.out.println("\nSuma Total: " + resultadoSuma);



  }
  static Integer calcularSuma (ArrayList<Integer> array){
    int suma = 0;
    for (Integer numero : array){
      suma += numero;
    }
    return suma;
  }
}
