package ejercicio_gimnasio;

import java.util.Scanner;

public class Main {

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.println("\n*** BIENVENIDO AL GESTOR DEL GIMNASIO ***");

    System.out.print("Nombre: ");
    String nombre = sc.nextLine();
    System.out.print("Edad: ");
    int edad = sc.nextInt();
    sc.nextLine();
    System.out.print("Cuota Mensual: ");
    double cuotaMensual = sc.nextDouble();
    sc.nextLine();

    Socio s1 = new Socio(nombre, edad, cuotaMensual);
    Socio s2 = new Socio();
    System.out.println(s1 + "\n" + s2);


  }
}
