
package Entidades;
public class Persona {

 protected String nombre;
 protected String apellidos;
 protected String dni;
 protected String id;
 protected int grado;
 protected String seccion;

  public Persona (String nombre,String apellidos, String dni, String id,int grado,String seccion){
    this.nombre=nombre;
    this.apellidos=apellidos;
    this.dni=dni;
    this.id=id;
    this.grado=grado;
    this.seccion=seccion;}

 public String getNombre(){
     return nombre;}
 public void setNombre(String nombre){
     this.nombre=nombre;}
 public String getApellidos(){
     return apellidos;}
 public void setApellidos(String apellidos){
     this.apellidos=apellidos;}
 public String getdni(){
     return dni;}
 public void setdni(String dni){
     this.dni=dni;}
 public String getID(){
     return id;}
 public void setID(String id){
     this.id=id;}
 public int getGrado(){
     return grado;}
 public void setGrado(int grado){
     this.grado=grado;}
 public String getSeccion(){
     return seccion;}
 public void setSeccion(String seccion){
     this.seccion=seccion;}
 public String NomCompleto(){
     return nombre + " " + apellidos;}
 
 @Override
 public String toString(){
     return "\n |Nombre: "+ this.getNombre() +
            "\n |Apellido: "+ this.getApellidos()+
            "\n |DNI: "+ this.getdni()+
            "\n |ID: "+ this.getID() + 
            "\n |Grado : "+ this.getGrado() +
            "\n |Sección : " + this.getSeccion(); }
}
