package ejercicios_listas.ejercicio_3;

import java.util.ArrayList;
import java.util.Scanner;

/*
 * Con el ArrayList ya instanciado e inicializado con esos 5 números
 * Haz un método que calcule el número mayor y el número menor devolviendo una lista de 2 números
 * */

public class Ejercicio3 {
  static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    ArrayList<Integer> listaInteger = new ArrayList<>();

    for (int i = 0; i < 5; i++) {
      System.out.print("Número " + (i+1) + ": ");
      Integer numero = sc.nextInt();
      listaInteger.add(numero);
    }

    System.out.println("Lista completa: " + listaInteger);

    System.out.println("Números mayor y menor: " + devolverMaximoYMinimo(listaInteger));

  }
  static ArrayList<Integer> devolverMaximoYMinimo (ArrayList<Integer> listaArray){
    ArrayList<Integer> listaMayorYMenor = new ArrayList<>();
    int mayor = listaArray.getFirst();
    int menor = listaArray.getFirst();
    for (Integer numero : listaArray){
      if (numero > mayor){
        mayor = numero;
      }
      if (numero < menor) {
        menor = numero;
      }
    }
    listaMayorYMenor.add(menor);
    listaMayorYMenor.add(mayor);
    return listaMayorYMenor;
  }
}
