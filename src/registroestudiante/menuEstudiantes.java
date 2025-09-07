
package registroestudiante;

import javax.swing.JOptionPane;

public class menuEstudiantes {
    public void mostrarMenu(){
        Estudiante estudiante = null;
        boolean salir = false;
        
        while (!salir) {
            String opc = JOptionPane.showInputDialog(
            "=====Registro Estudiantes=====\n"+ 
                    "1. Registrar Estudiante\n" + 
                    "2. Consultar Estudiante\n" +
                    "3. Mostrar Estudiantes por Grado\n"+
                    "4. Salir");
            
            switch (opc) {
                case "1":
                    int cantidad = Integer.parseInt(JOptionPane.showInputDialog("¿Cuántos estudiantes desea registrar? :"));
                    estudiante = new Estudiante(cantidad);
                    estudiante.registrarEstudiantes();
                    break;
                    
                    
                case "2":
                    if (estudiante == null){
                        JOptionPane.showMessageDialog(null, "No hay estudiantes regitrados.");                        
                    }
                    else{
                        estudiante.consultarEstudiante();
                        
                    }
                    break;
                    
                case "3":
                    if (estudiante == null){
                        JOptionPane.showMessageDialog(null, "No hay estudiantes regitrados.");                        
                    }
                    else{
                        estudiante.mostrarPorGrado();
                        
                    }
                    break;
                    
                case "4":
                    salir = true;
                    break;
                    
                default:
                    JOptionPane.showMessageDialog(null, "Opcion invalida intentelo nuevamente.");
            }
        }
        
        JOptionPane.showMessageDialog(null, "Nos vemos pronto");
    }
    
}
