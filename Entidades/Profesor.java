
package Entidades;

public class Profesor extends Persona{

private String curso;

public Profesor(String curso, String nombre,String apellidos, String dni, String id,int grado,String seccion){
super(nombre,apellidos, dni, id,grado,seccion);
this.curso=curso;}

public String getCurso(){
     return curso;}
public void setCurso(String curso ){
     this.curso=curso;}

public void registrarNota(Profesor estudiante, int bimestre, double nota){}
public void registrarAsistencia(Profesor studiante, boolean asistio){}

@Override
public String toString(){
    return  super.toString() +
            "\n |Curso: " + this.curso;
}
}
