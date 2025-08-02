
package sistemagestiongym;

public abstract class Persona {
    protected String nombre;
    protected String dpi;
    protected String telefono;
    
    public Persona(String nombre, String dpi, String telefono){
    this.nombre = nombre;
    this.dpi = dpi;
    this.telefono = telefono;
    }
    public String getDatos() {
        return nombre + " - " + dpi + " - " + telefono;
    }
    
}
