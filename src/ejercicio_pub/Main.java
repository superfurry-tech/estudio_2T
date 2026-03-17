package ejercicio_pub;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

import static ejercicio_pub.Bebida.Sabor.*;

public class Main {
  static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    Bebida cola = new Refresco("COLA", "COCA-COLA", 2.50, 100.0, NEUTRO);
    Bebida ginebra = new Bebida ("GINEBRA", "LARIOS", 5.00, 200.0, AMARGO);
    Bebida tonica = new Bebida("TÓNICA","SCHWEPPES", 2.00, 50.0, CITRICO);
    Bebida ron = new Bebida("RON", "NEGRITA", 4.00, 200.0, DULCE);

    Camarero paco = new Camarero ("PACO", "01/01/2000", 2000.0);
    Mixologo elena = new Mixologo("ELENA", "31/12/1999", 2500.0);

    Coctel lagunaAzul = new Coctel("Laguna Azul", "DE-LA-CASA", 0.0, 300.0, DULCE, new ArrayList<>(Arrays.asList(ron, cola)));

    Combinado ginTonic = new Combinado("GIN TONIC", "DE-LA-CASA", 6.50, 250.0, CITRICO, ginebra, tonica);

    abrirBar();
    paco.servir(cola);
    paco.servir(ginTonic);
    paco.servir(lagunaAzul);
    elena.servir(lagunaAzul);
    System.out.println("\nRon pasa a 8 € (+4 €)");
    ron.setPrecioBase(8.0);
    elena.servir(lagunaAzul);
    cerrarBar(paco, elena);





  }
  static void cerrarBar (Camarero camarero, Mixologo mixologo){
    System.out.println("\n*** BAR SE CIERRA ***");
    System.out.println("Bebidas totales servidas esta noche: " + Bebida.getTotalBebidasServidas());
    System.out.printf("Recaudación total de la caja: %.2f €", Bebida.getRecaudacionTotalBar());
    System.out.printf("\nPropinas de %s: %.2f €", camarero.getNombre(), camarero.getPropinasAcumuladas());
    System.out.printf("\nPropinas de %s: %.2f €", mixologo.getNombre(), mixologo.getPropinasAcumuladas());
  }

  static void abrirBar(){
    System.out.println("\n*** BAR SE ABRE ***");
  }


}
