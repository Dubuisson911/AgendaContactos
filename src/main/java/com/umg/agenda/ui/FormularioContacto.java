/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.umg.agenda.ui;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import com.umg.agenda.dao.ContactoDAO;
import java.sql.SQLException;


/**
 *
 * @author luipa
 */
     

public class FormularioContacto extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger =
            java.util.logging.Logger.getLogger(FormularioContacto.class.getName());

    // Colores & medidas
    private static final Color FB_BLUE    = new Color(0x18, 0x77, 0xF2);
    private static final Color CARD_SHADOW= new Color(0,0,0,30);
    private static final int   OUTER_GAP  = 24;
    private static final int   ROW_GAP    = 12;
    private static final int   LABEL_GAP  = 12;
    private static final int   FIELD_W    = 280;
    private static final int   FIELD_H    = 30;
    private static final int   NOTES_H    = 80;
    private static final int   BTN_W      = 120;
    private static final int   BTN_H      = 36;

    public FormularioContacto() {
        initComponents();     // <-- único initComponents() (NetBeans)
        buildFacebookLikeUI();
    }
   private void buildFacebookLikeUI() {
        setTitle("Agenda de Contactos");
        setMinimumSize(new Dimension(600, 420));

        // ---------- tamaños y bordes redondeados básicos ----------
        Dimension fieldSize = new Dimension(FIELD_W, FIELD_H);
        jTextField1.setPreferredSize(fieldSize);
        jTextField2.setPreferredSize(fieldSize);
        jScrollPane1.setPreferredSize(new Dimension(FIELD_W, NOTES_H));

        Border roundGray = new LineBorder(new Color(200,200,200), 1, true);
        Border innerPad  = new EmptyBorder(6,8,6,8);
        jTextField1.setBorder(new CompoundBorder(roundGray, innerPad));
        jTextField2.setBorder(new CompoundBorder(roundGray, innerPad));
        jTextArea1.setBorder(new CompoundBorder(roundGray, new EmptyBorder(8,8,8,8)));
        jTextArea1.setLineWrap(true);
        jTextArea1.setWrapStyleWord(true);

        // Botones del mismo tamaño + bordes redondeados
        Dimension btnSize = new Dimension(BTN_W, BTN_H);
        Border btnBorder  = new LineBorder(new Color(180,180,180), 1, true);
        jButton1.setPreferredSize(btnSize);
        jButton2.setPreferredSize(btnSize);
        jButton1.setBorder(new CompoundBorder(btnBorder, new EmptyBorder(6,14,6,14)));
        jButton2.setBorder(new CompoundBorder(btnBorder, new EmptyBorder(6,14,6,14)));
        // “Primario” (Guardar) en azul
        jButton1.setBackground(FB_BLUE);
        jButton1.setForeground(Color.WHITE);
        jButton1.setFocusPainted(false);
        jButton1.setContentAreaFilled(true);
        // Secundario (Listar) claro
        jButton2.setBackground(new Color(245,245,245));
        jButton2.setFocusPainted(false);
        jButton2.setContentAreaFilled(true);

        // Etiquetas un poco más notorias
        jLabel1.setFont(jLabel1.getFont().deriveFont(Font.BOLD));
        jLabel2.setFont(jLabel2.getFont().deriveFont(Font.BOLD));
        jLabel3.setFont(jLabel3.getFont().deriveFont(Font.ITALIC, jLabel3.getFont().getSize2D()));

        // ---------- raíz con fondo azul ----------
        JPanel root = new JPanel(new GridBagLayout()) {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.setColor(FB_BLUE);
                g.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        root.setOpaque(true);
        root.setBorder(new EmptyBorder(OUTER_GAP, OUTER_GAP, OUTER_GAP, OUTER_GAP));

        // ---------- “card” blanco centrado ----------
        JPanel card = new JPanel(new GridBagLayout());
        card.setOpaque(true);
        card.setBackground(Color.WHITE);
        // borde redondeado + padding
        card.setBorder(new CompoundBorder(
                new LineBorder(new Color(220,220,220), 1, true),
                new EmptyBorder(18, 18, 18, 18)
        ));

        // sombra simple (panel atrás)
        JPanel shadow = new JPanel();
        shadow.setOpaque(true);
        shadow.setBackground(CARD_SHADOW);
        shadow.setBorder(new EmptyBorder(6, 6, 6, 6)); // “desfase” de sombra

        // --- layout interno del card ---
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(ROW_GAP, 0, ROW_GAP, 0);
        gbc.fill   = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;

        // Título
        JLabel title = new JLabel("Nuevo Contacto");
        title.setFont(title.getFont().deriveFont(Font.BOLD, title.getFont().getSize2D()+3));
        gbc.gridx = 0; gbc.gridy = 0;
        card.add(title, gbc);

        // Fila 1: Nombre
        gbc.gridy = 1;
        card.add(rowLabelField(jLabel1, jTextField1), gbc);

        // Fila 2: Telefono
        gbc.gridy = 2;
        card.add(rowLabelField(jLabel2, jTextField2), gbc);

        // Fila 3: Notas (alineada con los campos)
        gbc.gridy = 3;
        card.add(rowNotes(jLabel1.getPreferredSize(), jScrollPane1), gbc);

        // Fila 4: Botones
        gbc.gridy = 4;
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 24, 0));
        buttons.setOpaque(false);
        buttons.add(jButton1);
        buttons.add(jButton2);
        card.add(buttons, gbc);

        // Fila 5: leyenda
        gbc.gridy = 5;
        card.add(jLabel3, gbc);

        // Agregar sombra y card al root
        GridBagConstraints rc = new GridBagConstraints();
        rc.gridx = 0; rc.gridy = 0; rc.anchor = GridBagConstraints.CENTER;
        root.add(shadow, rc);
        root.add(card, rc);

        // Montar en la ventana
        setContentPane(root);
        pack();
        setLocationRelativeTo(null);
    }

    /** Fila etiqueta + campo con separación constante (simple y estable) */
    private JPanel rowLabelField(JLabel label, JComponent field) {
        JPanel row = new JPanel(new GridBagLayout());
        row.setOpaque(false);
        GridBagConstraints c = new GridBagConstraints();
        c.gridy = 0; c.anchor = GridBagConstraints.WEST;

        c.gridx = 0; c.insets = new Insets(0, 0, 0, LABEL_GAP);
        row.add(label, c);

        c.gridx = 1; c.insets = new Insets(0, 0, 0, 0);
        row.add(field, c);
        return row;
        }

    /** Fila de notas alineada a los campos (espaciador = ancho de etiqueta) */
    private JPanel rowNotes(Dimension labelSize, JComponent comp) {
        JPanel row = new JPanel(new GridBagLayout());
        row.setOpaque(false);
        GridBagConstraints c = new GridBagConstraints();
        c.gridy = 0; c.anchor = GridBagConstraints.WEST;

        JLabel spacer = new JLabel(" ");
        spacer.setPreferredSize(labelSize);

        c.gridx = 0; c.insets = new Insets(0, 0, 0, LABEL_GAP);
        row.add(spacer, c);

        c.gridx = 1; c.insets = new Insets(0, 0, 0, 0);
        row.add(comp, c);
        return row;
    }



    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jTextField2 = new javax.swing.JTextField();
        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("Nombre Contacto");

        jLabel2.setText("Telefono Contacto");

        jTextField1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField1ActionPerformed(evt);
            }
        });

        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jScrollPane1.setViewportView(jTextArea1);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(9, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 403, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jButton1.setText("Guardar");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton2.setText("Listar");

        jLabel3.setText("Mostrar Informacion");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(46, 46, 46)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel2)
                    .addComponent(jLabel1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jTextField1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 197, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jTextField2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 197, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addContainerGap())
                    .addGroup(layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(jButton1)
                        .addGap(74, 74, 74)
                        .addComponent(jButton2)
                        .addGap(115, 115, 115))))
            .addGroup(layout.createSequentialGroup()
                .addGap(150, 150, 150)
                .addComponent(jLabel3)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton1)
                    .addComponent(jButton2))
                .addGap(47, 47, 47)
                .addComponent(jLabel3)
                .addContainerGap(53, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        String nombre   = jTextField1.getText().trim();
    String telefono = jTextField2.getText().trim();
    String notas    = jTextArea1.getText().trim();

    // Validaciones básicas
    if (nombre.isEmpty()) {
        JOptionPane.showMessageDialog(this, "El nombre es obligatorio.", "Validación", JOptionPane.WARNING_MESSAGE);
        jTextField1.requestFocus();
        return;
    }
    if (telefono.isEmpty()) {
        JOptionPane.showMessageDialog(this, "El teléfono es obligatorio.", "Validación", JOptionPane.WARNING_MESSAGE);
        jTextField2.requestFocus();
        return;
    }

    try {
        int filas = ContactoDAO.insertar(nombre, telefono, notas);
        if (filas == 1) {
            JOptionPane.showMessageDialog(this, "Contacto guardado correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            // Limpia campos
            jTextField1.setText("");
            jTextField2.setText("");
            jTextArea1.setText("");
            jTextField1.requestFocus();
        } else {
            JOptionPane.showMessageDialog(this, "No se insertó el registro.", "Aviso", JOptionPane.INFORMATION_MESSAGE);
        }
    } catch (SQLException ex) {
        // Muestra el error real de SQL (servidor, credenciales, tabla, etc.)
        ex.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error al guardar: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
        
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jTextField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField1ActionPerformed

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
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
       try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        /* Create and display the form */
         EventQueue.invokeLater(() -> new FormularioContacto().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextArea jTextArea1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    // End of variables declaration//GEN-END:variables
}
