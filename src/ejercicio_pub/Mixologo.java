package ejercicio_pub;

import java.util.ArrayList;

public class Mixologo extends Camarero {
  private ArrayList<Coctel> cartaEspecialidades = new ArrayList<>();

  public Mixologo(String nombre, String fechaNacimiento, double salarioBase) {
    super(nombre, fechaNacimiento, salarioBase);
    this.cartaEspecialidades = cartaEspecialidades;
  }

  @Override
  public void servir(Bebida b) {
    if (b instanceof Coctel){
      Bebida.setTotalBebidasServidas(Bebida.getTotalBebidasServidas()+1);
      Bebida.setRecaudacionTotalBar(Bebida.getRecaudacionTotalBar()+b.getPrecioVenta());
      setPropinasAcumuladas(getPropinasAcumuladas() + (b.getPrecioVenta()*0.1));
      System.out.printf("\nSoy %s y te he servido %s por %.2f €", this.getNombre(), b.getNombre(), b.getPrecioVenta());
    } else {
      super.servir(b);
    }
  }

  public ArrayList<Coctel> getCartaEspecialidades() {
    return cartaEspecialidades;
  }

  public void setCartaEspecialidades(ArrayList<Coctel> cartaEspecialidades) {
    this.cartaEspecialidades = cartaEspecialidades;
  }

  @Override
  public String toString() {
    return "Mixologo{" +
        "cartaEspecialidades=" + cartaEspecialidades +
        "} " + super.toString();
  }
}
