package ut4POO.profesores;

import java.util.Calendar;

public class ProfesorInterino extends Profesor {

    private Calendar fechaInicioInterinidad;

    public ProfesorInterino(String dniProfesor, String nombre, String apellidos,
                            int edad, Asignaturas asignatura,
                            Calendar fechaInicioInterinidad) {
        super(dniProfesor, nombre, apellidos, edad, asignatura);
        this.fechaInicioInterinidad = fechaInicioInterinidad;
    }

    @Override
    public void importeNomina(float sueldobase, float complementos) {
        this.setNomina(sueldobase + complementos - 100);
    }
}