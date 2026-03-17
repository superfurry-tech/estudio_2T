package ejercicio_pub;

public class Camarero extends Trabajador {
  private double propinasAcumuladas;

  public Camarero(String nombre, String fechaNacimiento, double salarioBase){
    super(nombre, fechaNacimiento, salarioBase);
    this.propinasAcumuladas = 0;
  }

  public void servir (Bebida b){
    if (b instanceof Coctel){
      System.out.println("\nLo siento, soy un camarero estándar y no sé preparar cócteles");
    } else {
      Bebida.setTotalBebidasServidas(Bebida.getTotalBebidasServidas()+1);
      Bebida.setRecaudacionTotalBar(Bebida.getRecaudacionTotalBar()+b.getPrecioVenta());
      this.propinasAcumuladas += b.getPrecioVenta()*0.05;
      System.out.printf("\nSoy %s y te he servido %s por %.2f €", this.getNombre(), b.getNombre(), b.getPrecioVenta());
    }
  }

  public double getPropinasAcumuladas() {
    return propinasAcumuladas;
  }

  public void setPropinasAcumuladas(double propinasAcumuladas) {
    this.propinasAcumuladas = propinasAcumuladas;
  }

  @Override
  public String toString() {
    return "Camarero{" +
        "propinasAcumuladas=" + propinasAcumuladas +
        "} " + super.toString();
  }
}
