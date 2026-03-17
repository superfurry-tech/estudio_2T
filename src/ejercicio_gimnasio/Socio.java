package ejercicio_gimnasio;


import java.util.Scanner;

public class Socio {
  static Scanner sc = new Scanner(System.in);

  static int contadorSocios = 0;

  private int id;
  private String nombre;
  private int edad;
  private double cuotaMensual;
  static final int EDAD_INVITADO = 18;

  public Socio() {
    this.id = contadorSocios++;
    this.nombre = "Invitado";
    this.edad = EDAD_INVITADO;
    this.cuotaMensual = 0.0;
  }

  public Socio(String nombre, int edad, double cuotaMensual) {
    this.id = contadorSocios++;
    this.nombre = nombre;
    this.edad = setEdad(edad);
    this.cuotaMensual = setCuotaMensual(cuotaMensual);
  }

  public static int getContadorSocios() {
    return contadorSocios;
  }

  public static void setContadorSocios(int contadorSocios) {
    Socio.contadorSocios = contadorSocios;
  }

  public int getId() {
    return id;
  }

  public void setId(int id) {
    this.id = id;
  }

  public String getNombre() {
    return nombre;
  }

  public void setNombre(String nombre) {
    this.nombre = nombre;
  }

  public int getEdad() {
    return edad;
  }

  public int setEdad(int edad) {
    if (edad < 14 || edad > 100) {
      System.out.println("Edad no puede ser menor de 14 ni mayor de 100. A " + getNombre() + " se le asignan 18 años");
      return this.edad = 18;
    }
    return this.edad = edad;
  }

  public double getCuotaMensual() {
    return cuotaMensual;
  }

  public double setCuotaMensual(double cuotaMensual) {
    while (cuotaMensual<0){
      System.out.print("Cuota mensual de no puede ser negativa. Introduzca de nuevo la cuota Mensual de " + getNombre() +": ");
      cuotaMensual = sc.nextDouble();
    }
    return this.cuotaMensual = cuotaMensual;
  }


  // "Socio: [Nombre], Edad: [X], Cuota: [Y]€"

  @Override
  public String toString() {
    return "Socio: " + getNombre() + ", Edad: " + getEdad() + ", Cuota: " + getCuotaMensual() + " €";
  }
}
