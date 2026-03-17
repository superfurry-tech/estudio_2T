package ejercicio_parking;

public class Moto extends Vehiculo {
  private boolean carenado;

  public Moto(){
    super();
  }


  public Moto(String matricula, String modelo, int potencia, boolean carenado){
    super(matricula, modelo, potencia);
    this.carenado=carenado;
  }

  public boolean isCarenado() {
    return carenado;
  }

  public void setCarenado(boolean carenado) {
    this.carenado = carenado;
  }


  @Override
  public String toString() {
    return "Vehiculo-MOTO{" +
        "matricula='" + getMatricula() + '\'' +
        ", modelo='" + getModelo() + '\'' +
        ", potencia=" + getPotencia() +
        ", carenado=" + carenado +
        "} ";
  }


}
