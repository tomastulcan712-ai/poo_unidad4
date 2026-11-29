package app;

import controlador.ControladorContenido;
import modelo.CatalogoAudiovisual;
import persistencia.ArchivoCsvRepositorio;
import persistencia.IContenidoRepositorio;
import vista.IVistaContenido;
import vista.VistaConsola;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Main {
    public static void main(String[] args) {
        Path rutaCsv = Paths.get("data", "contenidos.csv");
        CatalogoAudiovisual catalogo = new CatalogoAudiovisual();
        IContenidoRepositorio repositorio = new ArchivoCsvRepositorio(rutaCsv);
        IVistaContenido vista = new VistaConsola();

        ControladorContenido controlador = new ControladorContenido(catalogo, repositorio, vista);
        controlador.iniciar();
    }
}
