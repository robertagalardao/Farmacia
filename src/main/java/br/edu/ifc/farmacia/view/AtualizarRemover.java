
package br.edu.ifc.farmacia.view;

import br.edu.ifc.farmacia.model.Medicamento;
import br.edu.ifc.farmacia.model.MedicamentoBuilder;
import br.edu.ifc.farmacia.strategy.BuscaStrategy;
import br.iedu.ifc.farmacia.dao.MedicamentoDAO;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;


public class AtualizarRemover extends javax.swing.JInternalFrame {

    public AtualizarRemover() {
        initComponents();
        //this.carregarDados();
        jTable2.addMouseListener(new java.awt.event.MouseAdapter() {
        public void mouseClicked(java.awt.event.MouseEvent evt) {
            jTable2MouseClicked(evt);
        }
    });
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        btnListar = new javax.swing.JButton();
        btnRemover = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        idtxt = new javax.swing.JTextField();
        nometxt = new javax.swing.JTextField();
        principiotxt = new javax.swing.JTextField();
        valortxt = new javax.swing.JTextField();
        quanttxt = new javax.swing.JTextField();
        validadetxt = new javax.swing.JTextField();
        btnAtualizar = new javax.swing.JButton();

        setClosable(true);
        setTitle("Atualizar/Remover");

        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "Id", "Nome", "P.Ativo", "Valor", "Quantidade", "Validade"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.Double.class, java.lang.Integer.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jScrollPane2.setViewportView(jTable2);

        btnListar.setText("Listar");
        btnListar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnListarActionPerformed(evt);
            }
        });

        btnRemover.setText("Remover");
        btnRemover.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRemoverActionPerformed(evt);
            }
        });

        jLabel1.setText("Id");

        jLabel2.setText("Nome");

        jLabel3.setText("P.Ativo");

        jLabel4.setText("Valor");

        jLabel5.setText("Quantidade");

        jLabel6.setText("Validade");

        idtxt.setEditable(false);

        btnAtualizar.setText("Atualizar");
        btnAtualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAtualizarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(jLabel1)
                            .addComponent(jLabel3))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(nometxt, javax.swing.GroupLayout.DEFAULT_SIZE, 144, Short.MAX_VALUE)
                                    .addComponent(idtxt)))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addGap(17, 17, 17)
                                .addComponent(principiotxt, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(72, 72, 72)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel5)
                                .addGap(18, 18, 18)
                                .addComponent(quanttxt, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel4)
                                .addGap(53, 53, 53)
                                .addComponent(valortxt, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel6)
                                .addGap(35, 35, 35)
                                .addComponent(validadetxt, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(btnAtualizar)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 536, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnListar)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnRemover)))))
                .addContainerGap(71, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(59, 59, 59)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnListar)
                    .addComponent(btnRemover))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 208, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jLabel4)
                    .addComponent(idtxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(valortxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(nometxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5)
                    .addComponent(quanttxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(principiotxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3)
                    .addComponent(jLabel6)
                    .addComponent(validadetxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(btnAtualizar)
                .addContainerGap(35, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
    
    public void carregarDados(){
        MedicamentoDAO mm = new MedicamentoDAO();
        List<Medicamento> medicamento = mm.buscarTodosMedicamentos();
        this.montarTabela(medicamento);    
    }
    
    private void btnListarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnListarActionPerformed
        MedicamentoDAO dao = new MedicamentoDAO();
        List<Medicamento> lista = dao.buscarTodosMedicamentos(); 
        atualizarTabela(lista);

    }//GEN-LAST:event_btnListarActionPerformed
    
    public void montarTabela(List<Medicamento> medicamentos){
        DefaultTableModel dtm = (DefaultTableModel)jTable2.getModel();
        dtm.setNumRows(0);
        
        for(Medicamento medicamento : medicamentos){
            Object[] linha = {
            medicamento.getIdmedicamento(),
            medicamento.getNome(),
            medicamento.getPrincipio_ativo(),
            medicamento.getValor(),
            medicamento.getQuantidade(),
            medicamento.getValidade()};
            dtm.addRow(linha);   
        }
    }
    
    private void btnAtualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAtualizarActionPerformed
        MedicamentoDAO medicamentoDAO = new MedicamentoDAO();
        
        Medicamento m = new MedicamentoBuilder()
        .comId(Integer.parseInt(this.idtxt.getText()))
        .comNome(this.nometxt.getText())
        .comPrincipioAtivo(this.principiotxt.getText())
        .comValor(Double.parseDouble(this.valortxt.getText()))
        .comQuantidade(Integer.parseInt(this.quanttxt.getText()))
        .comValidade(this.validadetxt.getText())
        .build();

        medicamentoDAO.atualizarMedicamento(m);
        JOptionPane.showMessageDialog(null, "Dados atualizados com sucesso");
        this.carregarDados();
        this.limparCampos();
    }//GEN-LAST:event_btnAtualizarActionPerformed
    
    private void btnRemoverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRemoverActionPerformed
        DefaultTableModel dtm = (DefaultTableModel)jTable2.getModel();
        
        int linhaSelecionada = jTable2.getSelectedRow();
        if (linhaSelecionada == -1) {
            JOptionPane.showMessageDialog(null, "Selecione uma linha para remover.");
            return;
        }
    
        int idmedicamento = (int)dtm.getValueAt(linhaSelecionada, 0);
        
        MedicamentoDAO mm = new MedicamentoDAO();
        mm.removerMedicamento(idmedicamento);
        
        JOptionPane.showMessageDialog(null,"removeu" );
        
        this.carregarDados();
    }//GEN-LAST:event_btnRemoverActionPerformed
    
    public void limparCampos(){
        this.nometxt.setText("");
        this.principiotxt.setText("");
        this.valortxt.setText("");
        this.quanttxt.setText("");
        this.validadetxt.setText("");
    }
    private void atualizarTabela(List<br.edu.ifc.farmacia.model.Medicamento> lista) {
    javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) jTable2.getModel();
    model.setRowCount(0);

    for (br.edu.ifc.farmacia.model.Medicamento m : lista) {
        model.addRow(new Object[]{
        m.getIdmedicamento(),
        m.getNome(),
        m.getPrincipio_ativo(),
        m.getValor(),
        m.getQuantidade(),
        m.getValidade()
        });

    }
}

    private void jTable2MouseClicked(java.awt.event.MouseEvent evt) {                                     
        int linhaSelecionada = this.jTable2.getSelectedRow();
        DefaultTableModel dtm = (DefaultTableModel)this.jTable2.getModel();
        int idmedicamento = (int)dtm.getValueAt(linhaSelecionada, 0);
        
        MedicamentoDAO mm = new MedicamentoDAO();
        Medicamento medicamento = mm.buscarMedicamentoPorId(idmedicamento);
        
        this.idtxt.setText(Integer.toString(medicamento.getIdmedicamento()));
        this.nometxt.setText(medicamento.getNome());
        this.principiotxt.setText(medicamento.getPrincipio_ativo());
        this.valortxt.setText(String.valueOf(medicamento.getValor()));
        this.quanttxt.setText(Integer.toString(medicamento.getQuantidade()));
        this.validadetxt.setText(medicamento.getValidade());
        
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAtualizar;
    private javax.swing.JButton btnListar;
    private javax.swing.JButton btnRemover;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JTextField idtxt;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable2;
    private javax.swing.JTextField nometxt;
    private javax.swing.JTextField principiotxt;
    private javax.swing.JTextField quanttxt;
    private javax.swing.JTextField validadetxt;
    private javax.swing.JTextField valortxt;
    // End of variables declaration//GEN-END:variables
}
