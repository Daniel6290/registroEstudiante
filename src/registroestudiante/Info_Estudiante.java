
package registroestudiante;


public class Info_Estudiante {
    private String nombre;
    private int cedula;
    private int edad;
    private int grado;
    //cosntructor
    
   public Info_Estudiante(String nombre, int cedula, int edad, int grado){
       this.nombre = nombre;
       this.cedula = cedula;
       this.edad = edad;
       this.grado = grado;
       
   }
   //getter 
   
   public String getNombre(){
       return nombre;
       
   }
   public int getCedula(){
       return cedula;
       
   }
   public int getEdad(){
       return edad;
       
   }
   public int getGrado(){
       return grado;
       
   }
   
   //resumen del estudiante
   
   public String mostrarInfo(){
       return "====Informacion del estudiante====" + "\nNombre: " + nombre + "\nCedula: " + cedula + 
               "\nEdad: " + edad + "\nGrado: " + grado + "\n";
       
   }
    
}
