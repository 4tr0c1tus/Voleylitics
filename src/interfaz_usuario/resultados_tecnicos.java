/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package interfaz_usuario;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.util.List;
import org.jfree.chart.ChartPanel;
import java.io.*;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import org.jfree.chart.JFreeChart;
/**
 *
 * @author pc
 */
public class resultados_tecnicos extends javax.swing.JFrame {
List< JFreeChart>graficas_procesadas= new ArrayList<>();
Color vinotinto= new Color(135,8,5);
    /**
     * Creates new form resultados_tecnicos
     */
    public resultados_tecnicos(List<byte[]> lista_grafica) throws ClassNotFoundException {
        initComponents();
        this.setLocationRelativeTo(null);  
         for (int i =0;i<lista_grafica.size();i++){
            try{
            ObjectInputStream g= new ObjectInputStream(new ByteArrayInputStream(lista_grafica.get(i)));
            JFreeChart grafica= (JFreeChart) g.readObject();
            graficas_procesadas.add(grafica);
            }catch(IOException e){
                e.printStackTrace();
            }
        }   
        try{ 
        
        
        
            ChartPanel grafica1= new ChartPanel(graficas_procesadas.get(0));
            grafica1.setPreferredSize(new Dimension(280,280));
            jugador1.setLayout(new BorderLayout());
            jugador1.add(grafica1,BorderLayout.CENTER);
            
            ChartPanel grafica2= new ChartPanel(graficas_procesadas.get(1));
            grafica2.setPreferredSize(new Dimension(280,280));
            jugador2.setLayout(new BorderLayout());
            jugador2.add(grafica2,BorderLayout.CENTER);
            
            ChartPanel grafica3= new ChartPanel(graficas_procesadas.get(2));
            grafica3.setPreferredSize(new Dimension(280,280));
            jugador3.setLayout(new BorderLayout());
            jugador3.add(grafica3,BorderLayout.CENTER);
            
            ChartPanel grafica4= new ChartPanel(graficas_procesadas.get(3));
            grafica4.setPreferredSize(new Dimension(280,280));
            jugador4.setLayout(new BorderLayout());
            jugador4.add(grafica4,BorderLayout.CENTER);
            
            ChartPanel grafica5= new ChartPanel(graficas_procesadas.get(4));
            grafica5.setPreferredSize(new Dimension(280,280));
            jugador5.setLayout(new BorderLayout());
            jugador5.add(grafica5,BorderLayout.CENTER);
            
            ChartPanel grafica6= new ChartPanel(graficas_procesadas.get(5));
            grafica6.setPreferredSize(new Dimension(280,280));
            jugador6.setLayout(new BorderLayout());
            jugador6.add(grafica6,BorderLayout.CENTER);
        }catch(IndexOutOfBoundsException e){
            if(graficas_procesadas.size()<2){
                JOptionPane.showMessageDialog(null,"insuficientes jugadores para comparar","alerta",JOptionPane.WARNING_MESSAGE);
                this.dispose();
                
            }else if(graficas_procesadas.size()==2){
                ChartPanel grafica1= new ChartPanel(graficas_procesadas.get(0));
                grafica1.setPreferredSize(new Dimension(280,280));
                jugador1.setLayout(new BorderLayout());
                jugador1.add(grafica1,BorderLayout.CENTER);

                ChartPanel grafica2= new ChartPanel(graficas_procesadas.get(1));
                grafica2.setPreferredSize(new Dimension(280,280));
                jugador2.setLayout(new BorderLayout());
                jugador2.add(grafica2,BorderLayout.CENTER);
            }else if (graficas_procesadas.size()==3){
                    ChartPanel grafica1= new ChartPanel(graficas_procesadas.get(0));
                grafica1.setPreferredSize(new Dimension(280,280));
                jugador1.setLayout(new BorderLayout());
                jugador1.add(grafica1,BorderLayout.CENTER);

                ChartPanel grafica2= new ChartPanel(graficas_procesadas.get(1));
                grafica2.setPreferredSize(new Dimension(280,280));
                jugador2.setLayout(new BorderLayout());
                jugador2.add(grafica2,BorderLayout.CENTER);

                ChartPanel grafica3= new ChartPanel(graficas_procesadas.get(2));
                grafica3.setPreferredSize(new Dimension(280,280));
                jugador3.setLayout(new BorderLayout());
                jugador3.add(grafica3,BorderLayout.CENTER);
            }
            else if(graficas_procesadas.size()==4){
                ChartPanel grafica1= new ChartPanel(graficas_procesadas.get(0));
                grafica1.setPreferredSize(new Dimension(280,280));
                jugador1.setLayout(new BorderLayout());
                jugador1.add(grafica1,BorderLayout.CENTER);

                ChartPanel grafica2= new ChartPanel(graficas_procesadas.get(1));
                grafica2.setPreferredSize(new Dimension(280,280));
                jugador2.setLayout(new BorderLayout());
                jugador2.add(grafica2,BorderLayout.CENTER);

                ChartPanel grafica3= new ChartPanel(graficas_procesadas.get(2));
                grafica3.setPreferredSize(new Dimension(280,280));
                jugador3.setLayout(new BorderLayout());
                jugador3.add(grafica3,BorderLayout.CENTER);

                ChartPanel grafica4= new ChartPanel(graficas_procesadas.get(3));
                grafica4.setPreferredSize(new Dimension(280,280));
                jugador4.setLayout(new BorderLayout());
                jugador4.add(grafica4,BorderLayout.CENTER);
            }else if(graficas_procesadas.size()==5){
                ChartPanel grafica1= new ChartPanel(graficas_procesadas.get(0));
                grafica1.setPreferredSize(new Dimension(280,280));
                jugador1.setLayout(new BorderLayout());
                jugador1.add(grafica1,BorderLayout.CENTER);

                ChartPanel grafica2= new ChartPanel(graficas_procesadas.get(1));
                grafica2.setPreferredSize(new Dimension(280,280));
                jugador2.setLayout(new BorderLayout());
                jugador2.add(grafica2,BorderLayout.CENTER);

                ChartPanel grafica3= new ChartPanel(graficas_procesadas.get(2));
                grafica3.setPreferredSize(new Dimension(280,280));
                jugador3.setLayout(new BorderLayout());
                jugador3.add(grafica3,BorderLayout.CENTER);

                ChartPanel grafica4= new ChartPanel(graficas_procesadas.get(3));
                grafica4.setPreferredSize(new Dimension(280,280));
                jugador4.setLayout(new BorderLayout());
                jugador4.add(grafica4,BorderLayout.CENTER);

                ChartPanel grafica5= new ChartPanel(graficas_procesadas.get(4));
                grafica5.setPreferredSize(new Dimension(280,280));
                jugador5.setLayout(new BorderLayout());
                jugador5.add(grafica5,BorderLayout.CENTER);
                }else if(graficas_procesadas.size()>6){
                    ChartPanel grafica1= new ChartPanel(graficas_procesadas.get(0));
                    grafica1.setPreferredSize(new Dimension(280,280));
                    jugador1.setLayout(new BorderLayout());
                    jugador1.add(grafica1,BorderLayout.CENTER);

                    ChartPanel grafica2= new ChartPanel(graficas_procesadas.get(1));
                    grafica2.setPreferredSize(new Dimension(280,280));
                    jugador2.setLayout(new BorderLayout());
                    jugador2.add(grafica2,BorderLayout.CENTER);

                    ChartPanel grafica3= new ChartPanel(graficas_procesadas.get(2));
                    grafica3.setPreferredSize(new Dimension(280,280));
                    jugador3.setLayout(new BorderLayout());
                    jugador3.add(grafica3,BorderLayout.CENTER);

                    ChartPanel grafica4= new ChartPanel(graficas_procesadas.get(3));
                    grafica4.setPreferredSize(new Dimension(280,280));
                    jugador4.setLayout(new BorderLayout());
                    jugador4.add(grafica4,BorderLayout.CENTER);

                    ChartPanel grafica5= new ChartPanel(graficas_procesadas.get(4));
                    grafica5.setPreferredSize(new Dimension(280,280));
                    jugador5.setLayout(new BorderLayout());
                    jugador5.add(grafica5,BorderLayout.CENTER);

                    ChartPanel grafica6= new ChartPanel(graficas_procesadas.get(5));
                    grafica6.setPreferredSize(new Dimension(280,280));
                    jugador6.setLayout(new BorderLayout());
                    jugador6.add(grafica6,BorderLayout.CENTER);
                    JOptionPane.showMessageDialog(null,"exceso de jugadores, no se ha podido comparar a todos con exito","alerta",JOptionPane.WARNING_MESSAGE);
                }
        
        
    };
        
           
        
        
        
        
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jugador1 = new javax.swing.JPanel();
        jugador3 = new javax.swing.JPanel();
        jugador2 = new javax.swing.JPanel();
        boton = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jugador4 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jugador5 = new javax.swing.JPanel();
        jugador6 = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(85, 8, 5));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setFont(new java.awt.Font("Roboto Condensed", 0, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("comparativa de jugadores a nivel tecnico");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 100, -1, -1));

        jugador1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        jPanel1.add(jugador1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 150, 310, 310));

        jugador3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        jPanel1.add(jugador3, new org.netbeans.lib.awtextra.AbsoluteConstraints(990, 150, 330, 310));

        jugador2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        jPanel1.add(jugador2, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 150, 320, 310));

        boton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        boton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                botonMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                botonMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                botonMouseExited(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("Roboto SemiCondensed Medium", 0, 18)); // NOI18N
        jLabel4.setText("cerrar");

        javax.swing.GroupLayout botonLayout = new javax.swing.GroupLayout(boton);
        boton.setLayout(botonLayout);
        botonLayout.setHorizontalGroup(
            botonLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, botonLayout.createSequentialGroup()
                .addContainerGap(111, Short.MAX_VALUE)
                .addComponent(jLabel4)
                .addGap(94, 94, 94))
        );
        botonLayout.setVerticalGroup(
            botonLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(botonLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel4)
                .addContainerGap(12, Short.MAX_VALUE))
        );

        jPanel1.add(boton, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 800, 250, 40));

        jugador4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        jPanel1.add(jugador4, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 150, 320, 310));

        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/logo xikito_1.png"))); // NOI18N
        jPanel3.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 0, -1, 70));

        jLabel1.setFont(new java.awt.Font("Roboto Condensed ExtraBold", 0, 24)); // NOI18N
        jLabel1.setText("Voleylitics");
        jPanel3.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 20, -1, -1));

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1330, 70));

        jugador5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        jPanel1.add(jugador5, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 470, 320, 320));

        jugador6.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        jPanel1.add(jugador6, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 470, 320, 320));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1330, 850));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void botonMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_botonMouseEntered
    boton.setBackground(vinotinto);
    jLabel4.setForeground(Color.white);
    }//GEN-LAST:event_botonMouseEntered

    private void botonMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_botonMouseExited
    boton.setBackground(Color.white);
    jLabel4.setForeground(Color.black);
    }//GEN-LAST:event_botonMouseExited

    private void botonMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_botonMouseClicked
        this.dispose();
    }//GEN-LAST:event_botonMouseClicked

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
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(resultados_tecnicos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(resultados_tecnicos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(resultados_tecnicos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(resultados_tecnicos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                
                
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel boton;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jugador1;
    private javax.swing.JPanel jugador2;
    private javax.swing.JPanel jugador3;
    private javax.swing.JPanel jugador4;
    private javax.swing.JPanel jugador5;
    private javax.swing.JPanel jugador6;
    // End of variables declaration//GEN-END:variables
}
