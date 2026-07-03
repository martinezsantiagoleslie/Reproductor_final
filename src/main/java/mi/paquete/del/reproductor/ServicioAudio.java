/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mi.paquete.del.reproductor;
/**
 *
 * @author marti
 */
import javazoom.jl.player.advanced.AdvancedPlayer;
import java.io.File;
import java.io.FileInputStream;

public class ServicioAudio {
    private AdvancedPlayer player;
    private Thread playerThread;
    private File archivoActual;
    private boolean isPaused = false;
    
    // Guardamos la posición exacta en milisegundos con el reloj del sistema
    private long tiempoInicio = 0;
    private long tiempoTranscurrido = 0;

    public void reproducir(File archivo, Runnable alTerminar) {
        if (archivo == null || !archivo.exists()) return;
        
        // Si cambias de canción, reiniciamos el tiempo desde cero
        if (archivoActual == null || !archivoActual.getAbsolutePath().equals(archivo.getAbsolutePath())) {
            archivoActual = archivo;
            tiempoTranscurrido = 0;
            isPaused = false;
        }

        detenerAudioLimpio();
        isPaused = false;
        tiempoInicio = System.currentTimeMillis(); // Guardamos cuándo empezó a sonar

        playerThread = new Thread(() -> {
            try {
                FileInputStream fis = new FileInputStream(archivoActual);
                player = new AdvancedPlayer(fis);
                
                // Convertimos el tiempo transcurrido a frames aproximados (38 frames por segundo)
                int frameAIniciar = (int) ((tiempoTranscurrido / 1000.0) * 38);
                
                // JLayer saltará al frame instantáneamente sin retrasos
                player.play(frameAIniciar, Integer.MAX_VALUE);
                
                if (!isPaused && alTerminar != null) {
                    archivoActual = null;
                    tiempoTranscurrido = 0;
                    alTerminar.run();
                }
            } catch (Exception e) {
                System.out.println("Aviso: " + e.getMessage());
            }
        });
        playerThread.start();
    }

    public void pausar() {
        if (archivoActual == null) return;
        isPaused = true;
        
        // Calculamos cuánto tiempo real se escuchó en este turno
        long tiempoEscuchado = System.currentTimeMillis() - tiempoInicio;
        tiempoTranscurrido += tiempoEscuchado; // Lo acumulamos
        
        detenerAudioLimpio();
    }

    public void detener() {
        isPaused = false;
        archivoActual = null;
        tiempoTranscurrido = 0;
        detenerAudioLimpio();
    }

    private void detenerAudioLimpio() {
        if (player != null) {
            player.close(); // close() es el método más seguro, nunca se queda colgado
        }
        if (playerThread != null && playerThread.isAlive()) {
            playerThread.interrupt();
        }
    }

    public boolean estaPausado() {
        return isPaused;
    }
}