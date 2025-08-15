import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Se calculara la distancia y la ecuación de una recta");
        
        //Crea el obejeto para la lectura de datos de entrada
        Scanner lector = new Scanner(System.in);

        //leer datos de la primera entrada
        System.out.println("Coordenadas del primer punto");
        System.out.print("x1?");
        double x1 = lector.nextDouble();
        System.out.print("y1?");
        double y1 = lector.nextDouble();

                //leer datos de la segunda entrada
        System.out.println("Coordenadas del segundo punto");
        System.out.print("x2?");
        double x2 = lector.nextDouble();
        System.out.print("y2?");
        double y2 = lector.nextDouble();


        //Calculos 
        //Math.pow sirve para elevar al cuadrado u otra potencia
        //Calcular distancia
        double distancia = Math.sqrt(Math.pow(y2-y1, 2) + Math.pow(x2-x1, 2));

        //calcular pendiente
        double m = (y2-y1)/(x2-x1);

        //Calcular la constante b
        double b = y2-m*x2; 

        //Calcular la ecuación 
        String ecuacion = "y = " +m+ "*x + "+b;

        //Salidas 
        System.out.println("La distancia entre los puntos es "+ distancia+ " unidades");
        System.out.println("La ec de la recta es: " +ecuacion);
    }
}
