package ejercicio_pub;

import java.util.ArrayList;

public class Combinado extends Bebida {
  private Bebida alcohol;
  private Bebida mezclador;

  public Combinado (String nombre, String marca, double precioBase, Double calorias, Sabor sabor, Bebida alcohol, Bebida mezclador){
    super(nombre, marca, precioBase, calorias, sabor);
    this.alcohol = alcohol;
    this.mezclador = mezclador;
  }


  @Override
  public double getPrecioVenta(Bebida alcohol, Bebida mezclador) {
    return super.getPrecioVenta();
  }



}
