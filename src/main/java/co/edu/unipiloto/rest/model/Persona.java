/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unipiloto.rest.model;

/**
 *
 * @author j8318
 */
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class Persona {

    private int id;
    private String nombre;
    private int edad;
    private double salario;

    private static final double SALARIO_MINIMO = 1300000;

    public Persona() {}

    public Persona(int id, String nombre, int edad) {
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
        this.salario = calcularSalario();
    }

    private double calcularSalario() {
        return (edad * SALARIO_MINIMO) / 3;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getEdad() { return edad; }
    public void setEdad(int edad) { 
        this.edad = edad;
        this.salario = calcularSalario();
    }

    public double getSalario() { return salario; }
}
