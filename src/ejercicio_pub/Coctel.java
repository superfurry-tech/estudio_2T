package ejercicio_pub;

import java.util.ArrayList;

public class Coctel extends Bebida {
  private ArrayList<Bebida> ingredientes = new ArrayList<>();

  public Coctel (String nombre, String marca, double precioBase, Double calorias, Sabor sabor, ArrayList<Bebida> ingredientes){
    super(nombre, marca, precioBase, calorias, sabor);
    this.ingredientes=ingredientes;
  }

  @Override
  public double getPrecioVenta() {
    double precio = 0;
    for (Bebida bebida : ingredientes){
      precio += bebida.getPrecioVenta();
    }
    return precio + 2;
  }

  public ArrayList<Bebida> getIngredientes() {
    return ingredientes;
  }

  public void setIngredientes(ArrayList<Bebida> ingredientes) {
    this.ingredientes = ingredientes;
  }

  @Override
  public String toString() {
    return "Coctel{" +
        "ingredientes=" + ingredientes +
        "} " + super.toString();
  }
}
