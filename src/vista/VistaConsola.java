package vista;

import modelo.ContenidoAudiovisual;
import java.util.List;
import java.util.Scanner;

public class VistaConsola implements IVistaContenido {
    private final Scanner scanner;

    public VistaConsola() {
        this.scanner = new Scanner(System.in);
    }

    @Override
    public int mostrarMenuPrincipal() {
        System.out.println("
=== SISTEMA DE GESTIÓN DE CONTENIDOS AUDIOVISUALES ===");
        System.out.println("1. Listar todos los contenidos");
        System.out.println("2. Registrar nueva Película");
        System.out.println("3. Registrar nueva Serie de TV");
        System.out.println("4. Registrar nuevo Documental");
        System.out.println("5. Guardar catálogo en archivo CSV");
        System.out.println("6. Recargar catálogo desde archivo CSV");
        System.out.println("0. Salir");
        return leerEnteroEnRango("Seleccione una opción: ", 0, 6);
    }

    @Override
    public String leerTexto(String etiqueta) {
        while (true) {
            System.out.print(etiqueta);
            String entrada = scanner.nextLine().trim();
            if (!entrada.isEmpty()) {
                return entrada;
            }
            mostrarError("El valor no puede estar vacío.");
        }
    }

    @Override
    public int leerEnteroPositivo(String etiqueta) {
        while (true) {
            System.out.print(etiqueta);
            try {
                int valor = Integer.parseInt(scanner.nextLine().trim());
                if (valor > 0) {
                    return valor;
                }
                mostrarError("Debe ingresar un número entero mayor a cero.");
            } catch (NumberFormatException e) {
                mostrarError("Entrada inválida. Ingrese un número entero.");
            }
        }
    }

    private int leerEnteroEnRango(String etiqueta, int min, int max) {
        while (true) {
            System.out.print(etiqueta);
            try {
                int valor = Integer.parseInt(scanner.nextLine().trim());
                if (valor >= min && valor <= max) {
                    return valor;
                }
                mostrarError("Ingrese un número entre " + min + " y " + max + ".");
            } catch (NumberFormatException e) {
                mostrarError("Entrada inválida. Ingrese un número entero.");
            }
        }
    }

    @Override
    public void mostrarContenidos(List<ContenidoAudiovisual> contenidos) {
        System.out.println("
--- CATÁLOGO AUDIOVISUAL (" + contenidos.size() + " elementos) ---");
        if (contenidos.isEmpty()) {
            System.out.println("No hay contenidos registrados.");
            return;
        }
        for (ContenidoAudiovisual contenido : contenidos) {
            System.out.println(contenido.obtenerDetalleFormateado());
            System.out.println("--------------------------------------------------------------");
        }
    }

    @Override
    public void mostrarMensaje(String mensaje) {
        System.out.println("[INFO] " + mensaje);
    }

    @Override
    public void mostrarError(String error) {
        System.out.println("[ERROR] " + error);
    }
}
