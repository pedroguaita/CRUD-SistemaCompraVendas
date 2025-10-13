/*
 * Classe de Lançamento de Notas (Entrada/Saída)
 * - Mantém o padrão das outras telas (Swing + DAO).
 * - Nesta versão, a maioria das linhas está comentada para fins didáticos.
 */
package telas;

import beans.Nota;
import beans.NotaItem;
import dao.NotaDAO;
import dao.NotaItemDAO;
import conexao.Conexao;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;



/**
 * TelaNota: janela para lançar Notas de ENTRADA/SAÍDA.
 * - Cabeçalho: tipo, código, data, cliente/fornecedor.
 * - Itens: produto, quantidade, preço, subtotal.
 */

public class TelaNota extends javax.swing.JFrame {
    // Construtor: configura a tela e carrega os combos
      public TelaNota() {
        initComponents();

        // Combos editáveis: digite só o CÓDIGO
        cmb_Cliente.setEditable(true);
        cmb_Produto.setEditable(true);

        
        lbl_Cliente.setText("CLIENTE:");
    
}
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        lbl_Cliente = new javax.swing.JLabel();
        cmb_Tipo = new javax.swing.JComboBox();
        txt_Codigo = new javax.swing.JTextField();
        txt_Data = new javax.swing.JTextField();
        cmb_Cliente = new javax.swing.JComboBox();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbl_Nota = new javax.swing.JTable();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        cmb_Produto = new javax.swing.JComboBox();
        txt_Quantidade = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        btn_Salvar = new javax.swing.JButton();
        btn_Limpar = new javax.swing.JButton();
        btn_Listar = new javax.swing.JButton();
        txt_Preco = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel1.setText("NOTA");

        jLabel2.setFont(new java.awt.Font("Arial", 1, 13)); // NOI18N
        jLabel2.setText("TIPO:");

        jLabel3.setFont(new java.awt.Font("Arial", 1, 13)); // NOI18N
        jLabel3.setText("CÓDIGO NOTA:");

        jLabel4.setFont(new java.awt.Font("Arial", 1, 13)); // NOI18N
        jLabel4.setText("DATA:");

        lbl_Cliente.setFont(new java.awt.Font("Arial", 1, 13)); // NOI18N
        lbl_Cliente.setText("CLIENTE:");

        cmb_Tipo.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "ENTRADA", "SAÍDA" }));

        txt_Data.setText(" / /");

        tbl_Nota.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "PRODUTO", "QUANTIDADE", "PREÇO", "SUBTOTAL"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tbl_Nota);

        jLabel6.setFont(new java.awt.Font("Arial", 1, 13)); // NOI18N
        jLabel6.setText("PRODUTO:");

        jLabel7.setFont(new java.awt.Font("Arial", 1, 13)); // NOI18N
        jLabel7.setText("QUANTIDADE:");

        cmb_Produto.setModel(new javax.swing.DefaultComboBoxModel(new String[] { " " }));

        jLabel8.setFont(new java.awt.Font("Arial", 1, 13)); // NOI18N
        jLabel8.setText("PREÇO:");

        btn_Salvar.setFont(new java.awt.Font("Arial", 1, 13)); // NOI18N
        btn_Salvar.setText("SALVAR");
        btn_Salvar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_SalvarActionPerformed(evt);
            }
        });

        btn_Limpar.setFont(new java.awt.Font("Arial", 1, 13)); // NOI18N
        btn_Limpar.setText("LIMPAR");
        btn_Limpar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_LimparActionPerformed(evt);
            }
        });

        btn_Listar.setFont(new java.awt.Font("Arial", 1, 13)); // NOI18N
        btn_Listar.setText("LISTAR");
        btn_Listar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_ListarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(313, 313, 313)
                        .addComponent(jLabel1)
                        .addGap(0, 307, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane1)))
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btn_Limpar, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btn_Listar, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btn_Salvar, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4)
                            .addComponent(lbl_Cliente))
                        .addGap(24, 24, 24)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(cmb_Tipo, 0, 147, Short.MAX_VALUE)
                            .addComponent(txt_Codigo)
                            .addComponent(txt_Data)
                            .addComponent(cmb_Cliente, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel6)
                            .addComponent(jLabel7)
                            .addComponent(jLabel8))
                        .addGap(30, 30, 30)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(cmb_Produto, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txt_Quantidade, javax.swing.GroupLayout.DEFAULT_SIZE, 148, Short.MAX_VALUE)
                            .addComponent(txt_Preco))))
                .addGap(32, 32, 32))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel2)
                            .addComponent(cmb_Tipo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(txt_Codigo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(txt_Data, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel6)
                            .addComponent(cmb_Produto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel7)
                            .addComponent(txt_Quantidade, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel8)
                            .addComponent(txt_Preco, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbl_Cliente)
                    .addComponent(cmb_Cliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(65, 65, 65)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_Salvar)
                    .addComponent(btn_Limpar)
                    .addComponent(btn_Listar))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_SalvarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_SalvarActionPerformed
        // TODO add your handling code here:
      try {
            int notaCodigo = Integer.parseInt(txt_Codigo.getText());
            String tipo    = (String) cmb_Tipo.getSelectedItem();
            int pessoaCod  = Integer.parseInt((String) cmb_Cliente.getSelectedItem());
            int proCodigo  = Integer.parseInt((String) cmb_Produto.getSelectedItem());
            int quantidade = Integer.parseInt(txt_Quantidade.getText());
            float preco    = Float.parseFloat(txt_Preco.getText()); // preço digitado

            Integer cliCodigo = "SAÍDA".equals(tipo)   ? pessoaCod : null;
            Integer forCodigo = "ENTRADA".equals(tipo) ? pessoaCod : null;

            float total = preco * quantidade;

            Nota n = new Nota();
            n.setNotaCodigo(notaCodigo);
            n.setNotaTipo(tipo);
            n.setCliCodigo(cliCodigo);
            n.setForCodigo(forCodigo);
            n.setDataEmissao(new java.sql.Date(System.currentTimeMillis()));
            new NotaDAO().inserirNota(n);

            NotaItem it = new NotaItem();
            it.setNotaCodigo(notaCodigo);
            it.setItemNumero(1);
            it.setProCodigo(proCodigo);
            it.setQuantidade(quantidade);
            it.setPrecoItem(preco);
            new NotaItemDAO().inserir(it);

            DefaultTableModel m = (DefaultTableModel) tbl_Nota.getModel();
            m.setRowCount(0);
            m.addRow(new Object[]{ proCodigo, quantidade, preco, total });

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Preencha números válidos.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao salvar: " + e.getMessage());
        }
    }//GEN-LAST:event_btn_SalvarActionPerformed

    private void btn_LimparActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_LimparActionPerformed
        // TODO add your handling code here:
        txt_Codigo.setText("");
        txt_Data.setText("");
        txt_Quantidade.setText("");
        txt_Preco.setText("");
        if (cmb_Tipo.getItemCount() > 0)    cmb_Tipo.setSelectedIndex(0);
        if (cmb_Cliente.getItemCount() > 0) cmb_Cliente.setSelectedIndex(0);
        if (cmb_Produto.getItemCount() > 0) cmb_Produto.setSelectedIndex(0);
        ((DefaultTableModel) tbl_Nota.getModel()).setRowCount(0);
    }//GEN-LAST:event_btn_LimparActionPerformed

    private void btn_ListarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_ListarActionPerformed
               String sql =
            "SELECT n.nota_codigo, n.nota_tipo, n.data_emissao, " +
            "       c.cli_nome AS pessoa_cliente, " +
            "       f.for_nome AS pessoa_fornecedor, " +
            "       SUM(i.quantidade * i.preco_item) AS total " +
            "FROM nota n " +
            "LEFT JOIN cliente    c ON c.cli_codigo = n.cli_codigo " +
            "LEFT JOIN fornecedor f ON f.for_codigo = n.for_codigo " +
            "LEFT JOIN nota_item  i ON i.nota_codigo = n.nota_codigo " +
            "GROUP BY n.nota_codigo, n.nota_tipo, n.data_emissao, c.cli_nome, f.for_nome " +
            "ORDER BY n.nota_codigo";

        try {
            Connection conn = new Conexao().getConexao();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            DefaultTableModel model = new DefaultTableModel(
                new Object[] { "CÓDIGO", "TIPO", "DATA", "PESSOA", "TOTAL" }, 0
            );

            while (rs.next()) {
                String pessoa = rs.getString("pessoa_cliente");
                if (pessoa == null || pessoa.equals("")) {
                    pessoa = rs.getString("pessoa_fornecedor");
                }
                double total = rs.getDouble("total");
                if (rs.wasNull()) total = 0.0;

                model.addRow(new Object[] {
                    rs.getInt("nota_codigo"),
                    rs.getString("nota_tipo"),
                    rs.getDate("data_emissao"),
                    pessoa,
                    total
                });
            }

            JTable tabela = new JTable(model);
            JScrollPane sp = new JScrollPane(tabela);
            sp.setPreferredSize(new java.awt.Dimension(700, 320));
            JOptionPane.showMessageDialog(this, sp, "Notas", JOptionPane.PLAIN_MESSAGE);

            rs.close();
            ps.close();
            conn.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao listar: " + e.getMessage());
        }
                
    }//GEN-LAST:event_btn_ListarActionPerformed
    
     public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new TelaNota().setVisible(true));
    }
     
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_Limpar;
    private javax.swing.JButton btn_Listar;
    private javax.swing.JButton btn_Salvar;
    private javax.swing.JComboBox cmb_Cliente;
    private javax.swing.JComboBox cmb_Produto;
    private javax.swing.JComboBox cmb_Tipo;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lbl_Cliente;
    private javax.swing.JTable tbl_Nota;
    private javax.swing.JTextField txt_Codigo;
    private javax.swing.JTextField txt_Data;
    private javax.swing.JTextField txt_Preco;
    private javax.swing.JTextField txt_Quantidade;
    // End of variables declaration//GEN-END:variables
}
