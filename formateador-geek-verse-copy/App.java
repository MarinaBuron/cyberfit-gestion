
/**
 * Método main que simula la aplicación
 * 
 * @author Marina 
 * @version 1.0
 */
public class App{
   public static void main(String[] ars){
       
       Socio socio1 = new Socio(1, "Ana");
       Socio socio2 = new Socio(2, "Luis");
        
       System.out.println(socio1.obtenerFicha());
       System.out.println(socio2.obtenerFicha());
   }
}