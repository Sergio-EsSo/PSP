package tcp1;

import java.io.Serializable;

public class Asignatura implements Serializable {

    private String nombre;
    private int curso;
    private double nota;
    private static String[] ASIGNATURAS = {
        "Programación", "Bases de Datos", "Lenguaje de Marcas", "Sistemas Informáticos", "Entornos de Desarrollo", "Sostenibilidad",
        "Diseño de Interfaces", "Programación Multimedia", "Acceso de Datos", "Servicios y Procesos", "Gestión de Empresas", "Digitalización"
    };

    public Asignatura(String nom, int cur, double nota){
        this.nombre = nom;
        this.curso = cur;
        this.nota = nota;
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public int getCurso() {
        return curso;
    }
    public void setCurso(int curso) {
        this.curso = curso;
    }
    public double getNota() {
        return nota;
    }
    public void setNota(double nota) {
        this.nota = nota;
    }
    
}