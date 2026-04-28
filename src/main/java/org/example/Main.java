package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import org.example.archivo.ConcursoArchivo;
import org.example.archivo.InscriptosArchivo;
import org.example.interfaces.RegistroConcursos;
import org.example.interfaces.RegistroInscriptos;
import org.example.UI.RadioCompetition;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                try {
                    new Main().start();
                } catch (Exception e) {
// log exception...
                    System.out.println(e);
                }
            }
        });
    }

    private void start() {
        RegistroConcursos registroConcursos = new ConcursoArchivo();
        RegistroInscriptos registroInscriptos = new InscriptosArchivo();
        new RadioCompetition(registroInscriptos, registroConcursos);
    }

}