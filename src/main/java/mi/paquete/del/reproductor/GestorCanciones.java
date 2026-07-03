/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author marti
 */
package mi.paquete.del.reproductor;
    import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class GestorCanciones {
    private List<File> listaCanciones = new ArrayList<>();
    private int indiceActual = 0;

    // Busca las canciones en el escritorio según el idioma
    public void cargarCancionesPorIdioma(String idioma) {
        
        String rutaBase = "C:" + File.separator + "reproductor" + File.separator + idioma;
        File carpeta = new File(rutaBase);
        listaCanciones.clear();
        
        if (carpeta.exists() && carpeta.isDirectory()) {
         File[] archivos = carpeta.listFiles((dir, name) -> name.toLowerCase().endsWith(".mp3"));
            if (archivos != null) {
                for (File f : archivos) {
                    listaCanciones.add(f);
                }
            }
        }
        indiceActual = 0;
    }

    public File getCancionActual() {
        if (listaCanciones.isEmpty()) return null;
        return listaCanciones.get(indiceActual);
    }

    public void siguiente() {
        if (!listaCanciones.isEmpty()) {
            indiceActual = (indiceActual + 1) % listaCanciones.size();
        }
    }

    public void anterior() {
        if (!listaCanciones.isEmpty()) {
            indiceActual = (indiceActual - 1 + listaCanciones.size()) % listaCanciones.size();
        }
    }

    // Busca una canción por texto escrito
    public File buscarCancion(String texto) {
        for (int i = 0; i < listaCanciones.size(); i++) {
            if (listaCanciones.get(i).getName().toLowerCase().contains(texto.toLowerCase())) {
                indiceActual = i;
                return listaCanciones.get(i);
            }
        }
        return null;
    }

    public boolean tieneCanciones() {
        return !listaCanciones.isEmpty();
    }
}
    
