package ut4POO.profesores;

public class ProfesorTitular extends Profesor {

    private int aniosAntiguedad;

    public ProfesorTitular(String dniProfesor, String nombre, String apellidos,
                           int edad, Asignaturas asignatura, int aniosAntiguedad) {
        super(dniProfesor, nombre, apellidos, edad, asignatura);
        this.aniosAntiguedad = aniosAntiguedad;
    }

    @Override
    public void importeNomina(float sueldobase, float complementos) {
        this.setNomina(sueldobase + complementos - (this.aniosAntiguedad * 10));
    }
}
