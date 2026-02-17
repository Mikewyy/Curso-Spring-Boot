package cursoSpring.Estudiantes.controllers;

import cursoSpring.Estudiantes.domain.Estudiante;
import org.springframework.web.bind.annotation.*;

import java.sql.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/estudiantes")
public class EstudiantesControllers {

    private List<Estudiante> estudiantes = new ArrayList<>(Arrays.asList(
            new Estudiante(123,"Mike","mikezgrain@gmail.com",19,"primero"),
            new Estudiante(456,"Jesus","jesuszgrain@gmail.com",13,"tercero"),
            new Estudiante(789,"Miguel","miguellopez@gmail.com",18,"cuarto"),
            new Estudiante(987,"Pepe","pepemasd@gmail.com",20,"noveno")
    ));

    //retorna lista de estudiantes
    @GetMapping
    public List<Estudiante> getEstudiantes(){
        return estudiantes;
    }

    //busca un estudiante por su email
    @GetMapping("/{email}")
    public Estudiante getEstudiante(@PathVariable String email){
        for (Estudiante c: estudiantes){
            if(email.equalsIgnoreCase(c.getEmail()))
                return c;
        }
        return null;
    }

    //añade un estudiante
    @PostMapping
    public Estudiante postEstudiante(@RequestBody Estudiante estudiante){
        estudiantes.add(estudiante);
        return estudiante;
    }

    //modifica un estudiante
    @PutMapping
    public Estudiante putCliente(@RequestBody Estudiante estudiante){
        for(Estudiante c: estudiantes){
            if(estudiante.getID() == c.getID()){
                c.setID(estudiante.getID());
                c.setNombre(estudiante.getNombre());
                c.setEmail(estudiante.getEmail());
                c.setEdad(estudiante.getEdad());
                c.setCurso(estudiante.getCurso());
                return c;//mostramos el objeto completo
            }
        }
        return null;
    }

    //modificamos parcialmente al estudiante
    @PatchMapping
    public Estudiante pathEstudiante(@RequestBody Estudiante estudiante){
        for(Estudiante c:estudiantes){
            if(c.getID() == estudiante.getID() ){
                if(estudiante.getNombre() != null)
                    c.setNombre(estudiante.getNombre());
                if(estudiante.getEmail() != null)
                    c.setEmail(estudiante.getEmail());
                if(estudiante.getEdad() != null)
                    c.setEdad(estudiante.getEdad());
                if(estudiante.getCurso() != null)
                    c.setCurso(estudiante.getCurso());
                return c;
            }
        }
        return null;
    }

    //Eliminamos un estudiante
    @DeleteMapping("/{id}")
    public Estudiante deleteEstudiante(@PathVariable int id){
        for(Estudiante c:estudiantes){
            if(id==c.getID()){
                estudiantes.remove(c);
                return c;
            }
        }
        return null;
    }

}
