package ejercicio_parking;

import java.util.Scanner;

public class Main {
  private static final double PLAZA_MOTO = 0.5;
  private static final double PLAZA_COCHE = 1;
  private static final double PLAZA_CAMION = 3;
  private static int NUMERO_PLAZAS;
  static Scanner sc = new Scanner(System.in);
  static int contadorMotos = 0;
  static int contadorCoches = 0;
  static int contadorCamiones = 0;
  static double plazasOcupadasMotos;
  static double plazasOcupadasCoches;
  static double plazasOcupadasCamiones;
  static double plazasLibres;

  public static void main(String[] args) {

    System.out.println("\n*** BIENVENIDO A TU PROGRAMA PÁRKING-GESTIÓN ***");

    System.out.print("Nº plazas párking: ");
    while (!sc.hasNextInt()){
      System.out.print("Entrada no válida. Introduzca un número: ");
      sc.nextLine();
    }
    NUMERO_PLAZAS = sc.nextInt();
    sc.nextLine();
    System.out.println("Párking de " + NUMERO_PLAZAS + " plazas creado");
    plazasLibres = NUMERO_PLAZAS - plazasOcupadasMotos - plazasOcupadasCoches - plazasOcupadasCamiones;

    introducirVehiculo();
  }

  public static void introducirVehiculo() {
    boolean bandera = true;
    do {
      System.out.println("\nEntrada de vehículo:");
      System.out.println("1. Moto\n2. Coche\n3. Camión\n4. Salir");
      while (!sc.hasNextInt()){
        System.out.print("Entrada no válida. Introduzca un número: ");
        sc.nextLine();
      }
      switch (sc.nextInt()) {

        case 1:
          if (comprobarSiEntraMoto()) {
            introducirMoto();
            contadorMotos++;
            imprimirInforme();
          } else {
            System.out.println("Párking lleno. No hay sitio para su moto");
            break;
          }
          break;

        case 2:
          if (comprobarSiEntraCoche()) {
            introducirCoche();
            contadorCoches++;
            imprimirInforme();
          } else {
            System.out.println("Párking lleno. No hay sitio para su coche");
            break;
          }
          break;

        case 3:
          if (comprobarSiEntraCamion()) {
            introducirCamion();
            contadorCamiones++;
            imprimirInforme();
          } else {
            System.out.println("Párking lleno. No hay sitio para su camión");
            break;
          }
          break;

        case 4:
          System.out.println("Adiós!");
          bandera = false;
          break;

        default:
          System.out.println("Entrada no válida");
      }



    } while (bandera);
  }

  public static Moto introducirMoto() {
    Moto m1 = new Moto();
    System.out.print("Matrícula: ");
    m1.setMatricula(sc.nextLine());
    sc.nextLine();
    System.out.print("Modelo: ");
    m1.setModelo(sc.nextLine());
    System.out.print("Potencia: ");
    while (!sc.hasNextInt()){
      System.out.print("Entrada no válida. Introduzca un número: ");
      sc.nextLine();
    }
    m1.setPotencia(sc.nextInt());
    sc.nextLine();
    boolean entradaInvalida = true;
    do {
      System.out.print("Carenado (S/N): ");
      String respuesta = sc.nextLine();
      if (respuesta.equalsIgnoreCase("S")) {
        m1.setCarenado(true);
        entradaInvalida = false;
      } else if (respuesta.equalsIgnoreCase("N")) {
        m1.setCarenado(false);
        entradaInvalida = false;
      } else {
        System.out.println("Entrada inválida. Debe responder S/N");
      }
    } while (entradaInvalida);
    return m1;
  }

  public static Coche introducirCoche() {
    Coche co1 = new Coche();
    System.out.print("Matrícula: ");
    co1.setMatricula(sc.nextLine());
    sc.nextLine();
    System.out.print("Modelo: ");
    co1.setModelo(sc.nextLine());
    System.out.print("Potencia: ");
    while (!sc.hasNextInt()){
      System.out.print("Entrada no válida. Introduzca un número: ");
      sc.nextLine();
    }
    co1.setPotencia(sc.nextInt());
    sc.nextLine();
    System.out.print("Nº puertas: ");
    co1.setNumeroPuertas(sc.nextInt());
    return co1;
  }

  public static Camion introducirCamion() {
    Camion ca1 = new Camion();
    System.out.print("Matrícula: ");
    ca1.setMatricula(sc.nextLine());
    sc.nextLine();
    System.out.print("Modelo: ");
    ca1.setModelo(sc.nextLine());
    System.out.print("Potencia: ");
    while (!sc.hasNextInt()){
      System.out.print("Entrada no válida. Introduzca un número: ");
      sc.nextLine();
    }
    ca1.setPotencia(sc.nextInt());
    sc.nextLine();
    System.out.print("Nº puertas: ");
    while (!sc.hasNextInt()){
      System.out.print("Entrada no válida. Introduzca un número: ");
      sc.nextLine();
    }
    ca1.setNumeroPuertas(sc.nextInt());
    sc.nextLine();
    boolean entradaInvalida = true;
    do {
      System.out.print("Remolque (S/N): ");
      String respuesta = sc.nextLine();
      if (respuesta.equalsIgnoreCase("S")) {
        ca1.setRemolque(true);
        entradaInvalida = false;
      } else if (respuesta.equalsIgnoreCase("N")) {
        ca1.setRemolque(false);
        entradaInvalida = false;
      } else {
        System.out.println("Entrada inválida. Debe responder S/N");
      }
    } while (entradaInvalida);
    return ca1;
  }

  static void imprimirInforme() {
    System.out.println("\n--- Estado actual párking ---");
    System.out.println("Nº motos: " + contadorMotos);
    System.out.println("Nº coches: " + contadorCoches);
    System.out.println("Nº camiones: " + contadorCamiones);
    System.out.println("Vehículos Totales: " + (contadorMotos + contadorCoches + contadorCamiones));
    sacarPlazasLibres();
  }

  static void sacarPlazasLibres() {
    plazasOcupadasMotos = contadorMotos * PLAZA_MOTO;
    plazasOcupadasCoches = contadorCoches * PLAZA_COCHE;
    plazasOcupadasCamiones = contadorCamiones * PLAZA_CAMION;
    plazasLibres = NUMERO_PLAZAS - plazasOcupadasMotos - plazasOcupadasCoches - plazasOcupadasCamiones;
    System.out.println("Nº Plazas libres: " + plazasLibres);
  }

  static boolean comprobarSiEntraMoto() {
    if (plazasLibres >= 0.5) {
      System.out.println("Bienvenido. Hay sitio para su moto");
      return true;
    } else {
      return false;
    }
  }

  static boolean comprobarSiEntraCoche() {
    if (plazasLibres >= 1) {
      System.out.println("Bienvenido. Hay sitio para su coche");
      return true;
    } else {
      return false;
    }
  }

  static boolean comprobarSiEntraCamion() {
    if (plazasLibres >= 3) {
      System.out.println("Bienvenido. Hay sitio para su camión");
      return true;
    } else {
      return false;
    }
  }
}
