import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        /** Creacion de objetos de la clase Fecha*/
        Fecha f1 = new Fecha(0, 0, 0);
        Scanner sc = new Scanner(System.in);

        int entradaDia;
        int entradaMes;
        int entradaAño;
        int maxDias = 31;


        /** Leer dia mes y fecha*/
        System.out.println("--- Fecha ---");

        do {

            do {

                System.out.print("ingresa el dia : ");
                entradaDia = sc.nextInt();

                if (entradaDia <= 0) {
                    System.out.println("El dia debe ser positivo");
                }

            } while (entradaDia <= 0);

            do {


                System.out.print("ingresa el mes: ");
                entradaMes = sc.nextInt();

                if (entradaMes <= 0) {
                    System.out.println("El mes debe ser positivo");
                }

            } while (entradaMes <= 0);

            do {


                System.out.print("ingresa el año: ");
                entradaAño = sc.nextInt();

                if (entradaAño <= 0) {
                    System.out.println("El año debe ser positivo");
                }
            } while (entradaAño <= 0);

            if (entradaMes == 4 || entradaMes == 6 || entradaMes == 9 || entradaMes == 11) {
                maxDias = 30;

            } else if (entradaMes == 2) {

                if ((entradaAño % 4 == 0 && entradaAño % 100 != 0)||(entradaAño % 400 == 0)) {
                    maxDias = 29;
                }else  {
                    maxDias = 28;
                }

            }

            if(entradaDia > maxDias){
                System.out.println("El dia no es valido, ingresa la fecha de nuevo");
            }


        }while (entradaDia > maxDias);

        /** Llamada al metodo y despliegue*/

        f1.setDia(entradaDia);
        f1.setMes(entradaMes);
        f1.setAño(entradaAño);

        System.out.println("La fecha ingresada es; \n" + f1.mostrarFecha(f1.getDia(), f1.getMes(), f1.getAño()));




    }


}