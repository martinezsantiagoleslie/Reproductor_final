package com.mycompany.reproductor;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */


/**
 *
 * @author marti
 */
import javax.swing.*;
import java.awt.*;
import java.io.File;
import mi.paquete.del.reproductor.GestorCanciones;
import mi.paquete.del.reproductor.ServicioAudio;
public class Interfaz extends javax.swing.JFrame {
    private final GestorCanciones gestor = new GestorCanciones();
    private final ServicioAudio audio = new ServicioAudio();
    private final Timer timerSlider;
    
public Interfaz() {
        initComponents();
        gestor.cargarCancionesPorIdioma((String) idiomas.getSelectedItem());
        
        // Temporizador para mover la barra azul
        timerSlider = new Timer(1000, e -> {
            if (!audio.estaPausado()) {
                int valorActual = reproductor.getValue();
                if (valorActual < reproductor.getMaximum()) {
                    reproductor.setValue(valorActual + 1);
                }
            }
        });
    }

    private void actualizarInterfazConCancion(File cancion) {
      if (cancion == null) return;

    // Cargar Portada (.jpg)
    String rutaImagen = cancion.getAbsolutePath().substring(0, cancion.getAbsolutePath().lastIndexOf(".")) + ".jpg";
    File archivoImagen = new File(rutaImagen);
    
    panelimagen.removeAll();
    panelimagen.setLayout(new BorderLayout());
    
    if (archivoImagen.exists()) {
        ImageIcon icono = new ImageIcon(rutaImagen);
        Image imgEscalada = icono.getImage().getScaledInstance(panelimagen.getWidth(), panelimagen.getHeight(), Image.SCALE_SMOOTH);
        panelimagen.add(new JLabel(new ImageIcon(imgEscalada)), BorderLayout.CENTER);
    } else {
        panelimagen.add(new JLabel("Sin Carátula", SwingConstants.CENTER), BorderLayout.CENTER);
    }
    
    panelimagen.revalidate();
    panelimagen.repaint();

    
   if (!audio.estaPausado()) {
    reproductor.setValue(0);
}


audio.reproducir(cancion, () -> timerSlider.stop());
timerSlider.start();
    }


    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        play = new javax.swing.JToggleButton();
        siguiente = new javax.swing.JToggleButton();
        anterior = new javax.swing.JToggleButton();
        reproductor = new javax.swing.JSlider();
        panelimagen = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        buscador = new javax.swing.JTextArea();
        buscadorPlay = new javax.swing.JToggleButton();
        volumen = new javax.swing.JSpinner();
        pausa = new javax.swing.JToggleButton();
        idiomas = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(51, 51, 51));

        play.setBackground(new java.awt.Color(0, 0, 0));
        play.setFont(new java.awt.Font("Cooper Black", 0, 12)); // NOI18N
        play.setForeground(new java.awt.Color(255, 255, 255));
        play.setText("||");
        play.addActionListener(this::playActionPerformed);

        siguiente.setBackground(new java.awt.Color(0, 0, 0));
        siguiente.setFont(new java.awt.Font("Cooper Black", 0, 12)); // NOI18N
        siguiente.setForeground(new java.awt.Color(255, 255, 255));
        siguiente.setText(">");
        siguiente.addActionListener(this::siguienteActionPerformed);

        anterior.setBackground(new java.awt.Color(0, 0, 0));
        anterior.setFont(new java.awt.Font("Cooper Black", 0, 12)); // NOI18N
        anterior.setForeground(new java.awt.Color(255, 255, 255));
        anterior.setText("<");
        anterior.addActionListener(this::anteriorActionPerformed);

        reproductor.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                reproductorMouseReleased(evt);
            }
        });

        javax.swing.GroupLayout panelimagenLayout = new javax.swing.GroupLayout(panelimagen);
        panelimagen.setLayout(panelimagenLayout);
        panelimagenLayout.setHorizontalGroup(
            panelimagenLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 292, Short.MAX_VALUE)
        );
        panelimagenLayout.setVerticalGroup(
            panelimagenLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 158, Short.MAX_VALUE)
        );

        jLabel1.setFont(new java.awt.Font("Cooper Black", 0, 12)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Buscar");

        buscador.setColumns(20);
        buscador.setRows(5);
        jScrollPane1.setViewportView(buscador);

        buscadorPlay.setBackground(new java.awt.Color(0, 0, 0));
        buscadorPlay.setFont(new java.awt.Font("Cooper Black", 0, 12)); // NOI18N
        buscadorPlay.setForeground(new java.awt.Color(255, 255, 255));
        buscadorPlay.setText("?");
        buscadorPlay.addActionListener(this::buscadorPlayActionPerformed);

        volumen.setFont(new java.awt.Font("Cooper Black", 0, 12)); // NOI18N

        pausa.setBackground(new java.awt.Color(0, 0, 0));
        pausa.setFont(new java.awt.Font("Cooper Black", 0, 12)); // NOI18N
        pausa.setForeground(new java.awt.Color(255, 255, 255));
        pausa.setText("o");
        pausa.addActionListener(this::pausaActionPerformed);

        idiomas.setBackground(new java.awt.Color(0, 0, 0));
        idiomas.setFont(new java.awt.Font("Cooper Black", 0, 12)); // NOI18N
        idiomas.setForeground(new java.awt.Color(204, 204, 204));
        idiomas.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Espanol", "Ingles", "Instrumental" }));
        idiomas.addActionListener(this::idiomasActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(61, 61, 61)
                        .addComponent(jLabel1)
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(buscadorPlay, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(114, 114, 114)
                        .addComponent(reproductor, javax.swing.GroupLayout.PREFERRED_SIZE, 228, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(77, 77, 77)
                        .addComponent(panelimagen, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(55, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(95, 95, 95)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(anterior, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(pausa, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(play, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(siguiente, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(volumen, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(idiomas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(buscadorPlay, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(29, 29, 29)
                        .addComponent(jLabel1)))
                .addGap(21, 21, 21)
                .addComponent(panelimagen, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(reproductor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(idiomas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(play)
                    .addComponent(siguiente)
                    .addComponent(pausa)
                    .addComponent(anterior)
                    .addComponent(volumen, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(21, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void playActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_playActionPerformed
        // TODO add your handling code here:
if (gestor.tieneCanciones()) {
        actualizarInterfazConCancion(gestor.getCancionActual());
    } else {
        JOptionPane.showMessageDialog(this, "No hay canciones en esta carpeta.");
    }
    }//GEN-LAST:event_playActionPerformed

    private void idiomasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_idiomasActionPerformed
        // TODO add your handling code here:
gestor.cargarCancionesPorIdioma((String) idiomas.getSelectedItem());
        audio.detener();
        timerSlider.stop();
        reproductor.setValue(0);
    }//GEN-LAST:event_idiomasActionPerformed

    private void pausaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pausaActionPerformed
  audio.pausar();
    timerSlider.stop();
    }//GEN-LAST:event_pausaActionPerformed

    private void siguienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_siguienteActionPerformed
        // TODO add your handling code here:
audio.detener(); 
    gestor.siguiente();
    actualizarInterfazConCancion(gestor.getCancionActual());
    
    }//GEN-LAST:event_siguienteActionPerformed

    private void anteriorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_anteriorActionPerformed
        // TODO add your handling code here:
audio.detener(); 
    gestor.anterior();
    actualizarInterfazConCancion(gestor.getCancionActual());
// Llamas al código de Play
    }//GEN-LAST:event_anteriorActionPerformed

    private void buscadorPlayActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buscadorPlayActionPerformed

        // TODO add your handling code here:
 String texto = buscador.getText().trim();
        File encontrada = gestor.buscarCancion(texto);
        if (encontrada != null) {
            actualizarInterfazConCancion(encontrada);
        } else {
            JOptionPane.showMessageDialog(this, "Canción no encontrada en esta categoría.");
        }
    
    }//GEN-LAST:event_buscadorPlayActionPerformed

    private void reproductorMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_reproductorMouseReleased
        // TODO add your handling code here:

    }//GEN-LAST:event_reproductorMouseReleased

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ex) {
            java.util.logging.Logger.getLogger(Interfaz.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(() -> new Interfaz().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JToggleButton anterior;
    private javax.swing.JTextArea buscador;
    private javax.swing.JToggleButton buscadorPlay;
    private javax.swing.JComboBox<String> idiomas;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel panelimagen;
    private javax.swing.JToggleButton pausa;
    private javax.swing.JToggleButton play;
    private javax.swing.JSlider reproductor;
    private javax.swing.JToggleButton siguiente;
    private javax.swing.JSpinner volumen;
    // End of variables declaration//GEN-END:variables
}

