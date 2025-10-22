/*
3.14 (La clase Fecha) Cree una clase llamada Fecha, que incluya tres variables de instancia:
un mes (tipo int), un día (tipo int) y un año (tipo int). Su clase debe tener un constructor
que inicialice las tres variables de instancia, y debe asumir que los valores que se proporcionan son correctos.
Proporcione un método establecer y un método obtener para cada variable de instancia.
Proporcione un método mostrarFecha, que muestre el mes, día y año, separados por barras diagonales (/).
Escriba una aplicación de prueba llamada PruebaFecha, que demuestre las capacidades de la clase Fecha

 */

public class Fecha {
    /**Atributos de la clase*/
 private int dia;
 private int mes;
 private int año;

 /** Constructores y Destructores*/

    public Fecha(int mes, int dia, int año) {
        this.dia = dia;
        this.mes = mes;
        this.año = año;
    }

    /**Metodos propios de java*/

    public int getMes() {
        return mes;
    }

    public void setMes(int mes) {
        this.mes = mes;
    }

    public int getDia() {
        return dia;
    }

    public void setDia(int dia) {
        this.dia = dia;
    }

    public int getAño() {
        return año;
    }

    public void setAño(int año) {
        this.año = año;
    }

    /**Metodos propios del desarrollador*/

  public String mostrarFecha(int di, int me, int ao) {

        String fe;

        fe = "Fecha : " + Integer.toString(di) + "/" +  Integer.toString(me) + "/" +  Integer.toString(ao);

        return fe;

  }

  /*public boolean bisiesto(){

      return (this.año % 4 == 0 && this.año % 100 != 0)||(this.año % 400 == 0);
  }

  public int diasMes() {
      if (this.mes == 4 || this.mes == 6 || this.mes == 9 || this.mes == 11) {
          return 30;
      }

      if (this.mes == 2) {
          if (bisiesto()) {
              return 29;
          } else {
              return 28;
          }

      }

      return 31;
  }
*/

}
