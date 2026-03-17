package ejercicio_parking;

public class Coche extends Vehiculo {
  private int numeroPuertas;

  public Coche(){
    super();
  }

  public Coche (String matricula, String modelo, int potencia, int numeroPuertas){
    super(matricula, modelo, potencia);
    this.numeroPuertas=numeroPuertas;
  }

  public int getNumeroPuertas() {
    return numeroPuertas;
  }

  public void setNumeroPuertas(int numeroPuertas) {
    this.numeroPuertas = numeroPuertas;
  }

  @Override
  public String toString() {
    return "Vehiculo-COCHE{" +
        "matricula='" + getMatricula() + '\'' +
        ", modelo='" + getModelo() + '\'' +
        ", potencia=" + getPotencia() +
        ", numeroPuertas=" + numeroPuertas +
        "} ";
  }
}
