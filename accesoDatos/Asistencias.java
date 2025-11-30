package accesoDatos;

import Entidades.Estudiante;
import java.util.ArrayList;

public class Asistencias {

    private ArrayList<Estudiante> estudiantes;

    // Constructor
    public Asistencias() {
        estudiantes = new ArrayList<>();
    }

    public void agregarEstudiante(Estudiante estudiante) {
        if (!estudiantes.contains(estudiante)) {
            estudiantes.add(estudiante);
        }
    }

    public void registrarAsistencia(Estudiante estudiante, boolean asistio) {
        if (estudiantes.contains(estudiante)) {
            estudiante.setTotalClases(estudiante.getTotalClases() + 1);
            if (asistio) {
                estudiante.setTotalAsistencias(estudiante.getTotalAsistencias() + 1);
            }
        } else {
            System.out.println("Estudiante no registrado en asistencias.");
        }
    }

    public double calcularAsistencia(Estudiante estudiante) {
        if (estudiante.getTotalClases() == 0) {
            return 0;
        }
        return (double) estudiante.getTotalAsistencias() / estudiante.getTotalClases() * 100;
    }

    public void asignarPuntosPorAsistencia(Estudiante estudiante) {
        double porcentaje = calcularAsistencia(estudiante);
        if (porcentaje >= 90) {
            double nuevaNota = estudiante.getNota() + 1;
            estudiante.setNota(nuevaNota);
        }
    }

    public ArrayList<Estudiante> getEstudiantes() {
        return estudiantes;
    }

    public void setEstudiantes(ArrayList<Estudiante> estudiantes) {
        this.estudiantes = estudiantes;
    }
}