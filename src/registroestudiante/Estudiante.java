
package registroestudiante;

import javax.swing.JOptionPane;


public class Estudiante {
    Info_Estudiante[] arregloEstudiante;
    int cantidad;
    
    public Estudiante(int cantidad){
        this.cantidad = cantidad;
        arregloEstudiante = new Info_Estudiante[cantidad];
       
    }
    public void registrarEstudiantes(){
        for (int i = 0; i < cantidad; i++){
            String nombre = JOptionPane.showInputDialog("Porfavor ingrese el nombre del estudiante #" + (i + 1));
            int cedula = Integer.parseInt(JOptionPane.showInputDialog("Porfavor ingrese la cedula del estudiante " + nombre));
            int edad = Integer.parseInt(JOptionPane.showInputDialog("Porfavor ingrese la edad del estudiante " + nombre));
            int grado = Integer.parseInt(JOptionPane.showInputDialog("Porfavor ingrese el grado del estudiante " + nombre));
            
            arregloEstudiante [i] = new Info_Estudiante(nombre, cedula, edad, grado);
            
        }
        JOptionPane.showMessageDialog(null, "Estudiante registrado exitosamente");
    }
    
    
    public void consultarEstudiante(){
        String datos = "Lista de estudiantes registrados:\n\n" ;
        for (int i = 0; i < cantidad; i++){
            datos += arregloEstudiante[i].mostrarInfo()+ "\n" ;
        }
    }
            
            
            
    public void mostrarPorGrado(){
        int gradoSolicitado = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el grado que desea buscar: "));
        String resultado = "Estudiantes del grado " + gradoSolicitado + " son:\n\n";
        boolean encontrado = false;
        
        for (int i = 0; i < cantidad; i++ ){
            if (arregloEstudiante[i].getGrado() == gradoSolicitado ){
                resultado += arregloEstudiante[i].mostrarInfo() + "\n";
                encontrado = true;
            }
        }
        if (!encontrado){
            resultado += "No se encontraron estudiantes en este grado.";
        }
        JOptionPane.showMessageDialog(null, resultado);
        
    }
    
}
