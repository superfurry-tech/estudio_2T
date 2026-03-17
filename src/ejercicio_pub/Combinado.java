package ejercicio_pub;

public class Combinado extends Bebida {
  private Bebida alcohol;
  private Bebida mezclador;

  public Combinado (String nombre, String marca, double precioBase, Double calorias, Sabor sabor, Bebida alcohol, Bebida mezclador){
    super(nombre, marca, precioBase, calorias, sabor);
    this.alcohol = alcohol;
    this.mezclador = mezclador;
  }


  @Override
  public double getPrecioVenta() {
    return (alcohol.getPrecioVenta() + mezclador.getPrecioVenta())*1.1;
  }

  public Bebida getAlcohol() {
    return alcohol;
  }

  public void setAlcohol(Bebida alcohol) {
    this.alcohol = alcohol;
  }

  public Bebida getMezclador() {
    return mezclador;
  }

  public void setMezclador(Bebida mezclador) {
    this.mezclador = mezclador;
  }

  @Override
  public String toString() {
    return "Combinado{" +
        "alcohol=" + alcohol +
        ", mezclador=" + mezclador +
        "} " + super.toString();
  }
}
