/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unipiloto.rest.services;

/**
 *
 * @author j8318
 */
import java.util.ArrayList;
import java.util.List;
import co.edu.unipiloto.rest.model.Persona;

public class PersonaService {

    private static List<Persona> lista = new ArrayList<>();

    static {
        lista.add(new Persona(1, "Juan", 20));
        lista.add(new Persona(2, "Ana", 25));
    }

    public static List<Persona> getPersonas() {
        return lista;
    }

    public static void addPersona(Persona p) {
        lista.add(p);
    }
}
