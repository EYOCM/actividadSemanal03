
package sistemagestiongym;

import java.util.ArrayList;
import java.util.List;

public class Clase {
     private String nombre;
    private int duracion; 
    private Horario horario; 
    private Entrenador entrenador;
    private List<Cliente> clientes = new ArrayList<>();

    public Clase(String nombre, int duracion, Horario horario) {
        this.nombre = nombre;
        this.duracion = duracion;
        this.horario = horario;
}
public void setEntrenador(Entrenador entrenador) {
        this.entrenador = entrenador;
    }

    public void agregarCliente(Cliente cliente) {
        if (!clientes.contains(cliente)) {
            clientes.add(cliente);
        }
    }

    public String obtenerInfo() {
        return nombre + " - Duración: " + duracion + " mins - " + horario.getHorario();
    }
}
