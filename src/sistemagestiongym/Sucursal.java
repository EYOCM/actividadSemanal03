
package sistemagestiongym;

import java.util.ArrayList;
import java.util.List;

public class Sucursal {
     private String direccion;
    private String telefono;
    private List<Clase> clases = new ArrayList<>();
    private List<Entrenador> entrenadores = new ArrayList<>();

    public Sucursal(String direccion, String telefono) {
        this.direccion = direccion;
        this.telefono = telefono;
    }

    public void agregarClase(Clase clase) {
        clases.add(clase);
    }

    public void agregarEntrenador(Entrenador entrenador) {
        entrenadores.add(entrenador);
    }

    public void listarClases() {
        for (Clase c : clases) {
            System.out.println(c.obtenerInfo());
        }
    }

    public void listarEntrenadores() {
        for (Entrenador e : entrenadores) {
            System.out.println(e.getDatos());
        }
    }
}
