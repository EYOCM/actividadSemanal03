
package sistemagestiongym;

public class SistemaGestionGym {

    public static void main(String[] args) {
          // Crear horario
        Horario horario1 = new Horario("Lunes", "8:00", "9:00");

        // Crear clase
        Clase claseYoga = new Clase("Yoga", 60, horario1);

        // Crear entrenador y asignarlo
        Entrenador entrenador1 = new Entrenador("Ana López", "123456789", "5555-1111", "Yoga");
        claseYoga.setEntrenador(entrenador1);

        // Crear cliente y registrarlo a la clase
        Cliente cliente1 = new Cliente("Carlos Ruiz", "987654321", "5555-2222", "Premium");
        cliente1.registrarAClase(claseYoga);

        // Crear sucursal y agregar clase y entrenador
        Sucursal sucursal1 = new Sucursal("Zona 1", "2222-3333");
        sucursal1.agregarClase(claseYoga);
        sucursal1.agregarEntrenador(entrenador1);

        // Mostrar información
        System.out.println("Clases en la sucursal:");
        sucursal1.listarClases();

        System.out.println("Entrenadores en la sucursal:");
        sucursal1.listarEntrenadores();
}

    }
    
          