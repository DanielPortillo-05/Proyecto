package vistas;

import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelo.ConsolaVideojuegos;
import modelo.EquipoReparacion;
import modelo.Estado;
import modelo.Laptop;
import modelo.Smartphone;
import modelo.Urgencia;
import modelo.GestorTaller;

public class FrmTechRepair extends javax.swing.JFrame {

    private GestorTaller gestor = new GestorTaller();
    private ArrayList<EquipoReparacion> listaTabla = new ArrayList<>();

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrmTechRepair.class.getName());

    public FrmTechRepair() {
        initComponents();
        tblOrdenes.setDefaultEditor(Object.class, null);
        habilitarControles();
        setLocationRelativeTo(null);
        setExtendedState(javax.swing.JFrame.MAXIMIZED_BOTH);
    }

    private void habilitarControles() {
        int tipo = cmbTipoEquipo.getSelectedIndex();
        cmbSistema.setEnabled(tipo == 0);
        chkPantalla.setEnabled(tipo == 0);
        chkGamer.setEnabled(tipo == 1);
        chkImportado.setEnabled(tipo == 1);
        spnControles.setEnabled(tipo == 2);
    }

    private void mostrarOrdenes() {
        DefaultTableModel modelo = (DefaultTableModel) tblOrdenes.getModel();
        modelo.setRowCount(0);
        listaTabla = gestor.filtrarPorEstado(cmbFiltro.getSelectedItem().toString());
        for (EquipoReparacion e : listaTabla) {
            modelo.addRow(new Object[]{e.getCodigoOrden(), e.getNombreCliente(), e.getTipo(),
                        e.getEspecificacionTecnica(), e.getUrgencia(), e.getEstado(),
                        String.format("L %.2f", e.calcularPresupuesto())});
        }
        lblRecaudacion.setText(String.format("Recaudación Proyectada Total: L %.2f", gestor.calcularRecaudacion()));
    }

    private void limpiar() {
        txtCliente.setText("");
        txtFalla.setText("");
        rbNormal.setSelected(true);
        chkRespaldo.setSelected(false);
        chkLimpieza.setSelected(false);
        chkPantalla.setSelected(false);
        chkGamer.setSelected(false);
        chkImportado.setSelected(false);
        spnHoras.setValue(1);
        spnControles.setValue(0);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        grpUrgencia = new javax.swing.ButtonGroup();
        lblTitulo = new javax.swing.JLabel();
        pnlRegistro = new javax.swing.JPanel();
        lblCliente = new javax.swing.JLabel();
        txtCliente = new javax.swing.JTextField();
        lblFalla = new javax.swing.JLabel();
        txtFalla = new javax.swing.JTextField();
        lblTipo = new javax.swing.JLabel();
        cmbTipoEquipo = new javax.swing.JComboBox<>();
        lblUrgencia = new javax.swing.JLabel();
        pnlUrgencia = new javax.swing.JPanel();
        rbNormal = new javax.swing.JRadioButton();
        rbPrioritario = new javax.swing.JRadioButton();
        rbGarantia = new javax.swing.JRadioButton();
        chkRespaldo = new javax.swing.JCheckBox();
        chkLimpieza = new javax.swing.JCheckBox();
        lblHoras = new javax.swing.JLabel();
        spnHoras = new javax.swing.JSpinner();
        lblSistema = new javax.swing.JLabel();
        cmbSistema = new javax.swing.JComboBox<>();
        chkPantalla = new javax.swing.JCheckBox();
        chkGamer = new javax.swing.JCheckBox();
        chkImportado = new javax.swing.JCheckBox();
        lblControles = new javax.swing.JLabel();
        spnControles = new javax.swing.JSpinner();
        btnRegistrar = new javax.swing.JButton();
        pnlOrdenes = new javax.swing.JPanel();
        pnlFiltro = new javax.swing.JPanel();
        lblFiltro = new javax.swing.JLabel();
        cmbFiltro = new javax.swing.JComboBox<>();
        btnAvanzar = new javax.swing.JButton();
        scrOrdenes = new javax.swing.JScrollPane();
        tblOrdenes = new javax.swing.JTable();
        lblRecaudacion = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Servicio Técnico");

        lblTitulo.setText("SERVICIO TÉCNICO");
        lblTitulo.setFont(new java.awt.Font("Helvetica Neue", 1, 24)); // NOI18N
        lblTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        getContentPane().add(lblTitulo, java.awt.BorderLayout.NORTH);

        pnlRegistro.setLayout(new java.awt.GridBagLayout());
        lblCliente.setText("Nombre del cliente:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.gridwidth = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.weighty = 0.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 6, 0, 6);
        pnlRegistro.add(lblCliente, gridBagConstraints);

        txtCliente.setColumns(18);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.gridwidth = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.weighty = 0.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 6, 0, 6);
        pnlRegistro.add(txtCliente, gridBagConstraints);

        lblFalla.setText("Falla reportada:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.gridwidth = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.weighty = 0.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 6, 0, 6);
        pnlRegistro.add(lblFalla, gridBagConstraints);

        txtFalla.setColumns(18);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.gridwidth = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.weighty = 0.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 6, 0, 6);
        pnlRegistro.add(txtFalla, gridBagConstraints);

        lblTipo.setText("Tipo de equipo:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.gridwidth = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.weighty = 0.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 6, 0, 6);
        pnlRegistro.add(lblTipo, gridBagConstraints);

        cmbTipoEquipo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Smartphone", "Laptop", "Consola de Videojuegos" }));
        cmbTipoEquipo.addActionListener(this::cmbTipoEquipoActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.gridwidth = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.weighty = 0.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 6, 0, 6);
        pnlRegistro.add(cmbTipoEquipo, gridBagConstraints);

        lblUrgencia.setText("Urgencia:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.weighty = 0.0;
        gridBagConstraints.insets = new java.awt.Insets(12, 6, 0, 6);
        pnlRegistro.add(lblUrgencia, gridBagConstraints);

        rbNormal.setText("Normal");
        grpUrgencia.add(rbNormal);
        rbNormal.setSelected(true);
        pnlUrgencia.add(rbNormal);

        rbPrioritario.setText("Prioritario");
        grpUrgencia.add(rbPrioritario);
        pnlUrgencia.add(rbPrioritario);

        rbGarantia.setText("Garantía");
        grpUrgencia.add(rbGarantia);
        pnlUrgencia.add(rbGarantia);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.weighty = 0.0;
        gridBagConstraints.insets = new java.awt.Insets(0, 6, 0, 6);
        pnlRegistro.add(pnlUrgencia, gridBagConstraints);

        chkRespaldo.setText("Respaldo de datos");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 8;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.weighty = 0.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 6, 0, 6);
        pnlRegistro.add(chkRespaldo, gridBagConstraints);

        chkLimpieza.setText("Limpieza interna");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 9;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.weighty = 0.0;
        gridBagConstraints.insets = new java.awt.Insets(0, 6, 0, 6);
        pnlRegistro.add(chkLimpieza, gridBagConstraints);

        lblHoras.setText("Horas de mano de obra:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 10;
        gridBagConstraints.gridwidth = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.weighty = 0.0;
        gridBagConstraints.insets = new java.awt.Insets(12, 6, 0, 6);
        pnlRegistro.add(lblHoras, gridBagConstraints);

        spnHoras.setModel(new javax.swing.SpinnerNumberModel(1, 1, 40, 1));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 10;
        gridBagConstraints.gridwidth = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.weighty = 0.0;
        gridBagConstraints.insets = new java.awt.Insets(12, 6, 0, 6);
        pnlRegistro.add(spnHoras, gridBagConstraints);

        lblSistema.setText("Sistema operativo:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 12;
        gridBagConstraints.gridwidth = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.weighty = 0.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 6, 0, 6);
        pnlRegistro.add(lblSistema, gridBagConstraints);

        cmbSistema.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Android", "iOS" }));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 12;
        gridBagConstraints.gridwidth = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.weighty = 0.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 6, 0, 6);
        pnlRegistro.add(cmbSistema, gridBagConstraints);

        chkPantalla.setText("Cambio de pantalla");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 13;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.weighty = 0.0;
        gridBagConstraints.insets = new java.awt.Insets(0, 6, 0, 6);
        pnlRegistro.add(chkPantalla, gridBagConstraints);

        chkGamer.setText("Es Laptop Gamer");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 14;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.weighty = 0.0;
        gridBagConstraints.insets = new java.awt.Insets(0, 6, 0, 6);
        pnlRegistro.add(chkGamer, gridBagConstraints);

        chkImportado.setText("Repuesto importado");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 15;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.weighty = 0.0;
        gridBagConstraints.insets = new java.awt.Insets(0, 6, 0, 6);
        pnlRegistro.add(chkImportado, gridBagConstraints);

        lblControles.setText("Cantidad de controles:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 16;
        gridBagConstraints.gridwidth = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.weighty = 0.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 6, 0, 6);
        pnlRegistro.add(lblControles, gridBagConstraints);

        spnControles.setModel(new javax.swing.SpinnerNumberModel(0, 0, 4, 1));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 16;
        gridBagConstraints.gridwidth = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.weighty = 0.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 6, 0, 6);
        pnlRegistro.add(spnControles, gridBagConstraints);

        btnRegistrar.setText("Registrar Orden");
        btnRegistrar.addActionListener(this::btnRegistrarActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 17;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.weighty = 0.0;
        gridBagConstraints.insets = new java.awt.Insets(14, 6, 0, 6);
        pnlRegistro.add(btnRegistrar, gridBagConstraints);

        getContentPane().add(pnlRegistro, java.awt.BorderLayout.WEST);

        pnlOrdenes.setLayout(new java.awt.BorderLayout());
        lblFiltro.setText("Filtrar por estado:");
        pnlFiltro.add(lblFiltro);

        cmbFiltro.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "TODOS", "RECIBIDO", "EN_DIAGNOSTICO", "LISTO_ENTREGA" }));
        cmbFiltro.addActionListener(this::cmbFiltroActionPerformed);
        pnlFiltro.add(cmbFiltro);

        btnAvanzar.setText("Avanzar Estado");
        btnAvanzar.addActionListener(this::btnAvanzarActionPerformed);
        pnlFiltro.add(btnAvanzar);

        pnlOrdenes.add(pnlFiltro, java.awt.BorderLayout.NORTH);

        scrOrdenes.setPreferredSize(new java.awt.Dimension(1000, 300));
        tblOrdenes.setModel(new javax.swing.table.DefaultTableModel(
                new Object [][] {},
                new String [] { "Orden", "Cliente", "Tipo", "Especificación", "Urgencia", "Estado", "Presupuesto" }
        ));
        scrOrdenes.setViewportView(tblOrdenes);

        pnlOrdenes.add(scrOrdenes, java.awt.BorderLayout.CENTER);

        lblRecaudacion.setFont(new java.awt.Font("Helvetica Neue", 1, 24)); // NOI18N
        lblRecaudacion.setText("Recaudación Proyectada Total: L 0.00");
        pnlOrdenes.add(lblRecaudacion, java.awt.BorderLayout.SOUTH);

        getContentPane().add(pnlOrdenes, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cmbTipoEquipoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbTipoEquipoActionPerformed
        habilitarControles();
    }//GEN-LAST:event_cmbTipoEquipoActionPerformed

    private void btnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarActionPerformed
        try {
            String cliente = txtCliente.getText();
            String falla = txtFalla.getText();
            int horas = (int) spnHoras.getValue();
            boolean respaldo = chkRespaldo.isSelected();
            boolean limpieza = chkLimpieza.isSelected();

            Urgencia urgencia = Urgencia.NORMAL;
            if (rbPrioritario.isSelected()) {
                urgencia = Urgencia.PRIORITARIO;
            } else if (rbGarantia.isSelected()) {
                urgencia = Urgencia.GARANTIA;
            }

            EquipoReparacion equipo;
            if (cmbTipoEquipo.getSelectedIndex() == 0) {
                equipo = new Smartphone(cliente, falla, urgencia, horas, respaldo, limpieza,
                        cmbSistema.getSelectedItem().toString(), chkPantalla.isSelected());
            } else if (cmbTipoEquipo.getSelectedIndex() == 1) {
                equipo = new Laptop(cliente, falla, urgencia, horas, respaldo, limpieza,
                        chkGamer.isSelected(), chkImportado.isSelected());
            } else {
                equipo = new ConsolaVideojuegos(cliente, falla, urgencia, horas, respaldo, limpieza,
                        (int) spnControles.getValue());
            }

            gestor.agregarOrden(equipo);
            cmbFiltro.setSelectedIndex(0);
            mostrarOrdenes();
            limpiar();
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnRegistrarActionPerformed

    private void cmbFiltroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbFiltroActionPerformed
        mostrarOrdenes();
    }//GEN-LAST:event_cmbFiltroActionPerformed

    private void btnAvanzarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAvanzarActionPerformed
        int fila = tblOrdenes.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione una orden de la tabla");
            return;
        }
        EquipoReparacion equipo = listaTabla.get(fila);
        if (equipo.getEstado() == Estado.LISTO_ENTREGA) {
            JOptionPane.showMessageDialog(this, "La orden ya está lista para entrega");
            return;
        }
        equipo.avanzarEstado();
        mostrarOrdenes();
    }//GEN-LAST:event_btnAvanzarActionPerformed

    public static void main(String args[]) {
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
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

        java.awt.EventQueue.invokeLater(() -> new FrmTechRepair().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup grpUrgencia;
    private javax.swing.JButton btnAvanzar;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JCheckBox chkGamer;
    private javax.swing.JCheckBox chkImportado;
    private javax.swing.JCheckBox chkLimpieza;
    private javax.swing.JCheckBox chkPantalla;
    private javax.swing.JCheckBox chkRespaldo;
    private javax.swing.JComboBox<String> cmbFiltro;
    private javax.swing.JComboBox<String> cmbSistema;
    private javax.swing.JComboBox<String> cmbTipoEquipo;
    private javax.swing.JLabel lblCliente;
    private javax.swing.JLabel lblControles;
    private javax.swing.JLabel lblFalla;
    private javax.swing.JLabel lblFiltro;
    private javax.swing.JLabel lblHoras;
    private javax.swing.JLabel lblRecaudacion;
    private javax.swing.JLabel lblSistema;
    private javax.swing.JLabel lblTipo;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblUrgencia;
    private javax.swing.JPanel pnlFiltro;
    private javax.swing.JPanel pnlOrdenes;
    private javax.swing.JPanel pnlRegistro;
    private javax.swing.JPanel pnlUrgencia;
    private javax.swing.JRadioButton rbGarantia;
    private javax.swing.JRadioButton rbNormal;
    private javax.swing.JRadioButton rbPrioritario;
    private javax.swing.JScrollPane scrOrdenes;
    private javax.swing.JSpinner spnControles;
    private javax.swing.JSpinner spnHoras;
    private javax.swing.JTable tblOrdenes;
    private javax.swing.JTextField txtCliente;
    private javax.swing.JTextField txtFalla;
    // End of variables declaration//GEN-END:variables
}
