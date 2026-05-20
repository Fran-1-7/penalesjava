//Añadimos el Scanner para q funciones en nuestro codigo
import java.util.Scanner; 
//Creamos la Clase(nuestro programa)
public class TandaPenales {
      public static void main(String[] args) {
            //Elige el pateador 
            System.out.println("elija el lugar donde patear su penal");
            System.out.println("1. izquierda");
            System.out.println("2. centro");
            System.out.println("3. derecha");
            //añadimos el Scanner
            Scanner sc = new Scanner(System.in);
            int posicionPateador = sc.nextInt();       

            System.out.println("-------------------------------------"); 

            //Elige el arquero
            System.out.println("Elige donde se tirara para atajar el penal");
            System.out.println("1. izquierda");
            System.out.println("2. centro");
            System.out.println("3. derecha");
            
            int posicionArquero = sc.nextInt();

            System.out.println("Resultado del penal");

            //Comparamos Pateador vs Arquero
            if (posicionArquero == posicionPateador) {
                System.out.println("No Gol");
            } else {
                System.out.println("GOL");
            }
            //Cerramos el Scanner
            sc.close();
     } 
}