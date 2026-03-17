package ejercicio_pub;

public class Refresco extends Bebida {
  private Double nivelCafeina;

  public Refresco (String nombre, String marca, double precioBase, Double calorias, Sabor sabor){
    super(nombre, marca, precioBase, calorias, sabor);
  }

  public Double getNivelCafeina() {
    return nivelCafeina;
  }

  public void setNivelCafeina(Double nivelCafeina) {
    this.nivelCafeina = nivelCafeina;
  }

  @Override
  public String toString() {
    return "Refresco{" +
        "nivelCafeina=" + nivelCafeina +
        "} " + super.toString();
  }
}
