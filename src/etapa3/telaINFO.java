package etapa3;


import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import model.Aeronave;
import model.Cliente;
import model.Piloto;
import model.Voo;
import util.AeronaveDAO;
import util.ClienteDAO;
import util.PilotoDAO;
import util.ViagemDAO;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

/**
 *
 * @author Dell
 */
public class telaINFO extends javax.swing.JFrame {

    private ClienteDAO clienteDAO = new ClienteDAO();
    private PilotoDAO pilotoDAO = new PilotoDAO();
    private AeronaveDAO aeronaveDAO = new AeronaveDAO();
    private ViagemDAO viagemDAO = new ViagemDAO();
    public telaINFO() {
        initComponents();
        carregarViagens();

        cmbFiltro.removeAllItems();
        cmbFiltro.addItem("Clientes");
        cmbFiltro.addItem("Pilotos");
        cmbFiltro.addItem("Aeronaves");
        cmbFiltro.addItem("Viagens");

        // Oculta botão excluir quando for viagens
        cmbFiltro.addActionListener(e -> {
            String filtroSelecionado = (String) cmbFiltro.getSelectedItem();
            btnExcluir.setVisible(!"Viagens".equals(filtroSelecionado));
            atualizarTabela();
        });
        

    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        tabela = new javax.swing.JTable();
        btnVoltar = new javax.swing.JButton();
        btnExcluir = new javax.swing.JButton();
        cmbFiltro = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        tabela.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(tabela);

        btnVoltar.setText("Voltar");
        btnVoltar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVoltarActionPerformed(evt);
            }
        });

        btnExcluir.setText("Excluir");
        btnExcluir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExcluirActionPerformed(evt);
            }
        });

        cmbFiltro.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cmbFiltro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbFiltroActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(47, 47, 47)
                .addComponent(cmbFiltro, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 183, Short.MAX_VALUE)
                .addComponent(btnExcluir)
                .addGap(43, 43, 43)
                .addComponent(btnVoltar)
                .addGap(61, 61, 61))
            .addGroup(layout.createSequentialGroup()
                .addComponent(jScrollPane1)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 320, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnVoltar)
                            .addComponent(btnExcluir))
                        .addGap(49, 49, 49))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(47, 47, 47)
                        .addComponent(cmbFiltro, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(67, Short.MAX_VALUE))))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cmbFiltroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbFiltroActionPerformed
          String selecionado = (String) cmbFiltro.getSelectedItem();

    if (selecionado != null) {
        switch (selecionado) {
            case "Pilotos" -> carregarPilotos();
            case "Clientes" -> carregarClientes();
            case "Aeronaves" -> carregarAeronaves();
            case "Viagens" -> carregarViagens();
            default -> System.out.println("Tipo desconhecido: " + selecionado);
        }
    } else {
        System.out.println("Nenhum item selecionado no ComboBox.");
    }
    }                                         
    {
    }//GEN-LAST:event_cmbFiltroActionPerformed

    private void btnVoltarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVoltarActionPerformed
this.dispose();
    }//GEN-LAST:event_btnVoltarActionPerformed

    private void btnExcluirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluirActionPerformed

         int linha = tabela.getSelectedRow();
        if (linha >= 0) {
            String tipo = (String) cmbFiltro.getSelectedItem();

            switch (tipo) {
case "Clientes" -> {
    String cpf = (String) tabela.getValueAt(linha, 1); // coluna CPF

    int opc = JOptionPane.showConfirmDialog(
        this,
        "Deseja realmente excluir o cliente com CPF " + cpf + "?",
        "Confirmação de Exclusão",
        JOptionPane.YES_NO_OPTION
    );
    if (opc == JOptionPane.YES_OPTION) {
        try {
            clienteDAO.excluir(cpf);
            JOptionPane.showMessageDialog(
                this,
                "Cliente com CPF " + cpf + " excluído com sucesso.",
                "Sucesso",
                JOptionPane.INFORMATION_MESSAGE
            );
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(
                this,
                ex.getMessage(),
                "Erro ao excluir cliente",
                JOptionPane.ERROR_MESSAGE
            );
        }
        atualizarTabela();
    }
}
                case "Pilotos" -> {
    String cpf = tabela.getValueAt(linha, 1).toString();

    int confirm = JOptionPane.showConfirmDialog(
        this,
        "Excluir o piloto com o cpf \"" + cpf + "\"?",
        "Confirmação",
        JOptionPane.YES_NO_OPTION
    );
    if (confirm == JOptionPane.YES_OPTION) {
        try {
            pilotoDAO.excluir(cpf);
            JOptionPane.showMessageDialog(
                this,
                "Piloto \"" + cpf + "\" excluído com sucesso.",
                "Sucesso",
                JOptionPane.INFORMATION_MESSAGE
            );
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(
                this,
                ex.getMessage(),
                "Erro ao excluir piloto",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }
    atualizarTabela();
                }
               case "Aeronaves" -> {
    String identificacao = tabela.getValueAt(linha, 1).toString();
    int opc = JOptionPane.showConfirmDialog(
        this,
        "Deseja realmente excluir a aeronave “" + identificacao + "”?",
        "Confirmação",
        JOptionPane.YES_NO_OPTION
    );
    if (opc == JOptionPane.YES_OPTION) {
        try {
            aeronaveDAO.excluir(identificacao);
            JOptionPane.showMessageDialog(
                this,
                "Aeronave “" + identificacao + "” excluída com sucesso.",
                "Sucesso",
                JOptionPane.INFORMATION_MESSAGE
            );
        } 
        catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(
                this,
                ex.getMessage(),
                "Erro ao excluir aeronave",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }
            atualizarTabela();
        }
            }
        }
    }//GEN-LAST:event_btnExcluirActionPerformed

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
            java.util.logging.Logger.getLogger(telaINFO.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(telaINFO.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(telaINFO.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(telaINFO.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new telaINFO().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnExcluir;
    private javax.swing.JButton btnVoltar;
    private javax.swing.JComboBox<String> cmbFiltro;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tabela;
    // End of variables declaration//GEN-END:variables


private void desativarTodos() {
    cmbFiltro .setEnabled(false);
    btnExcluir.setEnabled(false);
    btnVoltar .setEnabled(false);
}

    private void carregarClientes() {
        DefaultTableModel modelo = new DefaultTableModel(new String[]{"Nome", "CPF", "Telefone", "Endereço"}, 0);
        for (Cliente c : clienteDAO.listar()) {
            modelo.addRow(new Object[]{c.getNome(), c.getCpf(), c.getTelefone(), c.getEndereco()});
        }
        tabela.setModel(modelo);
    }

    private void carregarPilotos() {
        DefaultTableModel modelo = new DefaultTableModel(new String[]{"Nome", "CPF", "Licença"}, 0);
        for (Piloto p : pilotoDAO.listar()) {
            modelo.addRow(new Object[]{p.getNome(), p.getCpf(), p.getLicenca()});
        }
        tabela.setModel(modelo);
    }

    private void carregarAeronaves() {
        DefaultTableModel modelo = new DefaultTableModel(new String[]{"Modelo", "Identificação", "Capacidade"}, 0);
        for (Aeronave a : aeronaveDAO.listar()) {
            modelo.addRow(new Object[]{a.getModelo(), a.getIdentificacao(), a.getCapacidade()});
        }
        tabela.setModel(modelo);
    }

    private void carregarViagens() {
        DefaultTableModel modelo = new DefaultTableModel(
                new String[]{ "Aeronave", "Piloto", "Cliente", "Origem", "Destino", "Data/Hora", "Valor"}, 0);

        List<Voo> viagens = viagemDAO.buscarViagens();
        for (Voo viagem : viagens) {
            Object[] linha = {
                viagem.getAeronave().getModelo(),
                viagem.getPiloto().getNome(),
                viagem.getClienteNome(),
                viagem.getOrigem(),
                viagem.getDestino(),
                viagem.getDataHora().toString(),
                viagem.getValor()
            };
            modelo.addRow(linha);
        }
        tabela.setModel(modelo);
    }

    private void atualizarTabela() {
        String selecionado = (String) cmbFiltro.getSelectedItem();
        if (selecionado != null) {
            switch (selecionado) {
                case "Clientes" -> carregarClientes();
                case "Pilotos" -> carregarPilotos();
                case "Aeronaves" -> carregarAeronaves();
                case "Viagens" -> carregarViagens();
            }
        }
    }
}
