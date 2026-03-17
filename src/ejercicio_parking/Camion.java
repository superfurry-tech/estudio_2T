package ejercicio_parking;

public class Camion extends Vehiculo {
  private int numeroPuertas;
  private boolean remolque;

  public Camion(){
    super();
  }

  public Camion(String matricula, String modelo, int potencia, int numeroPuertas, boolean remolque) {
    super(matricula, modelo, potencia);
    this.numeroPuertas = numeroPuertas;
    this.remolque = remolque;
  }

  public int getNumeroPuertas() {
    return numeroPuertas;
  }

  public void setNumeroPuertas(int numeroPuertas) {
    this.numeroPuertas = numeroPuertas;
  }

  public boolean isRemolque() {
    return remolque;
  }

  public void setRemolque(boolean remolque) {
    this.remolque = remolque;
  }

  @Override
  public String toString() {
    return "Vehiculo-CAMIÓN{" +
        "matricula='" + getMatricula() + '\'' +
        ", modelo='" + getModelo() + '\'' +
        ", potencia=" + getPotencia() + '\'' +
        ", numeroPuertas=" + numeroPuertas +
        ", remolque=" + remolque +
        "} ";
  }
}
