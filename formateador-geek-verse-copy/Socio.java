
/**
 * Describe la clase socio con sus atributos, dentro del proyecto cyberfit-gestion
 * 
 * @author Marina 
 * @version 1.0
 */
public class Socio{
    //Atributos de la clase
    private int id;
    private String nombre;

    /**
     * Constructor para la clase Socio
     * @param idSocio indica el id del socio
     * @param nombreSocio indica el nombre del socio
     * @param fichaSocio indica la ficha del socio
     */
    public Socio (int idSocio, String nombreSocio){
        id = idSocio;
        
        if (nombreSocio == null){
            nombre = "Anónimo";
            System.out.println("Error, debe añadir un nombre");
        }else if(nombreSocio.isBlank()){
            nombre = "Anónimo";
            System.out.println(nombre);
        }else{
            nombre = nombreSocio;
        }
        
    }
    
    /**
     * Método getter de id del socio
     * @return id del socio
     */
    public int getId(){
        return id;
    }
    
    /**
     * Método getter del nombre del socio
     * @return nombre del socio
     */
    public String getNombre(){
        return nombre;
    }
    
    /**
     * Método setter del id del socio
     * @param idSocio indica el id que el usuario indica al ser pedido
     */
    public void setId(int idSocio){
        id = idSocio;
    }
    
    /**
     * Método setter del nombre del socio
     * @param nombreSocio indica el nombre que el usuario indica al ser pedido
     */
    public void setNombre(String nombreSocio){
        if (nombreSocio == null){
            nombre = "Anónimo";
            System.out.println(nombre);
        }else if (nombreSocio.isBlank()){
            nombre = "Anónimo";
            System.out.println("Error, debe añadir un nombre");
        }else{
            nombre = nombreSocio;
        }
    }
    
    /**
     * Método getter para obtener la ficha del socio
     * @return la ficha del socio con su id y su nombre
     */
    public String obtenerFicha(){
        return "Socio #" + id + ": " + nombre;
    }
}