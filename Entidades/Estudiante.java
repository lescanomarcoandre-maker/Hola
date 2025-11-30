package Entidades;
public class Estudiante extends Persona{

private double nota;
private int totalAsistencias;
private int totalClases;

public Estudiante(double nota,int totalAsistencias,int totalClases,String nombre,String apellidos, String dni, String id,int grado,String seccion){
    super(nombre,apellidos, dni, id,grado,seccion);
    this.nota=nota;
    this.totalAsistencias=totalAsistencias;
    this.totalClases=totalClases;}

    public double getNota() {
        return nota;
    }
    public void setNota(double nota) {
        this.nota = nota;
    }
    public int getTotalAsistencias() {
        return totalAsistencias;
    }
    public void setTotalAsistencias(int totalAsistencias) {
        this.totalAsistencias = totalAsistencias;
    }
    public int getTotalClases() {
        return totalClases;
    }
    public void setTotalClases(int totalClases) {
        this.totalClases = totalClases;
    }

    @Override
public String toString(){
    return  super.toString() +
            "\n |Nota: " + this.nota +
            "\n |Total de asistencias: " + this.totalAsistencias +
            "\n |Total de clases: " + this.totalClases;

}
}
