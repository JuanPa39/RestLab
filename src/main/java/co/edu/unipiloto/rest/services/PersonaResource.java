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
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.List;
import co.edu.unipiloto.rest.model.Persona;

@Path("/personas")
public class PersonaResource {

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Persona> getPersonas() {
        return PersonaService.getPersonas();
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public void addPersona(Persona p) {
        PersonaService.addPersona(p);
    }

    @GET
    @Path("/salarioPromedio")
    @Produces(MediaType.APPLICATION_XML)
    public String promedio() {
        double suma = 0;
        List<Persona> lista = PersonaService.getPersonas();

        for (Persona p : lista) {
            suma += p.getSalario();
        }

        return "<promedio>" + (suma / lista.size()) + "</promedio>";
    }

    @GET
    @Path("/sumaSalarios")
    @Produces(MediaType.APPLICATION_JSON)
    public String suma() {
        double suma = 0;

        for (Persona p : PersonaService.getPersonas()) {
            suma += p.getSalario();
        }

        return "{\"suma\":" + suma + "}";
    }
}