
package sistemagestiongym;

import java.util.ArrayList;
import java.util.List;

public class Cliente extends Persona{
    private String membresia;
    private List<Clase> ClaseInscritas = new ArrayList<>();
    
    public Cliente(String nombre, String dpi, String telefono, String membresia) {
        super(nombre, dpi, telefono);
        this.membresia = membresia;
    }    
        public void registrarAClase(Clase clase) {
         ClaseInscritas.add(clase);
        clase.agregarCliente(this);
    }
    
    
}
