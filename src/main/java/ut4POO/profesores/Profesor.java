package ut4POO.profesores;

public abstract class Profesor {

    public enum Asignaturas {
        BBDD, MARCAS, PROGRAMACION, ENTORNOS, INTERFACES
    }

    private String dniProfesor;
    private String nombre;
    private String apellidos;
    private int edad;
    private float nomina;
    protected Asignaturas asignatura;

    public Profesor(String dniProfesor, String nombre, String apellidos,
                    int edad, Asignaturas asignatura) {
        this.dniProfesor = dniProfesor;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.edad = edad;
        this.asignatura = asignatura;
    }

    public abstract void importeNomina(float sueldobase, float complementos);

    @Override
    public boolean equals(Object objeto) {
        if (this == objeto)
            return true;
        if (!(objeto instanceof Profesor))
            return false;
        Profesor profesor2 = (Profesor) objeto;
        return this.getNomina() == profesor2.getNomina();
    }


    public float getNomina() {
        return nomina;
    }

    public void setNomina(float nomina) {
        this.nomina = nomina;
    }

    @Override
    public String toString() {
        return "Profesor [dniProfesor=" + dniProfesor + ", nombre=" + nombre
                + ", apellidos=" + apellidos + ", edad=" + edad
                + ", nomina=" + nomina + ", modulo=" + asignatura + "]";
    }
}
	
	
	
	
	
