package org.example.archivo;

import org.example.interfaces.RegistroInscriptos;
import org.example.modelo.Inscripto;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.List;

public class InscriptosArchivo implements RegistroInscriptos {
    private void registrarInscriptosArchivo(String apellido, String nombre, int dni,
                                           String telefono, String email, int idConcurso){
        try {
            String inscripto = apellido + ", " + nombre + ", " + dni + ", " + telefono + ", " + email + ", " + idConcurso;
            Files.writeString(Paths.get("inscriptos.txt"),
                    inscripto + System.lineSeparator(),
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND);
        }catch (Exception e){
            throw new RuntimeException("Error al cargar el inscripto" + e);
        }
    }

    /*
    public List<Inscripto> listaDeIscriptos(){
        try {
            return Files.readAllLines(Paths.get("inscriptos.txt")).stream().
                    map(linea -> {
                        String[] partes = linea.split(", ");
                        return new Inscripto(partes[0],
                                partes[1],
                                Integer.parseInt(partes[2]),
                                partes[3],
                                partes[4],
                                Integer.parseInt(partes[5]));
                    }).toList();
        }catch (Exception e){
            throw new RuntimeException("algo salio mal: " + e );
        }
    }

     */


    @Override
    public void crearInscripto(Inscripto iscripto) {
        registrarInscriptosArchivo(iscripto.apellidoInscripto(), iscripto.nombreInscripto(), iscripto.dni(),
                iscripto.telefono(), iscripto.email(), iscripto.idConcurso());
    }
}
