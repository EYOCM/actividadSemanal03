
package sistemagestiongym;

public class Entrenador extends Persona {
    private String especialidad;
    
        public Entrenador(String nombre, String dpi, String telefono, String especialidad) {
        super(nombre, dpi, telefono);
        this.especialidad = especialidad;
    }
            public void dirigirClase(Clase clase) {
        clase.setEntrenador(this);
    }
}
