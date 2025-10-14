
package telas;

import beans.Nota;
import beans.NotaItem;
import beans.Produto;
import conexao.Conexao;
import dao.ClienteDAO;
import dao.FornecedorDAO;
import dao.NotaDAO;
import dao.NotaItemDAO;
import dao.ProdutoDAO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class TelaNota extends javax.swing.JFrame {
    public TelaNota() {
    initComponents();                 
    setLocationRelativeTo(null);      

    
    carregarTipos();                 
    carregarProdutos();               
    carregarPessoasPorTipo();        

   
    lbl_Total.setText("0");

    
    cmb_Tipo.addActionListener(e -> carregarPessoasPorTipo());
}
    
    private int extrairCodigo(String item) {
    return Integer.parseInt(item.split("-", 2)[0].trim());
}

private float buscarPrecoProduto(int proCodigo) throws Exception {
    for (Produto p : new ProdutoDAO().listar()) {
        if (p.getProCodigo() == proCodigo) {
            return p.getProPrecoVenda();
        }
    }
    return 0f;
}
private void carregarTipos() {
    cmb_Tipo.removeAllItems();
    cmb_Tipo.addItem("ENTRADA");
    cmb_Tipo.addItem("SAÍDA");
}


private void carregarProdutos() {
    cmb_Produto.removeAllItems();
    try {
        java.util.List<Produto> lista = new ProdutoDAO().listar();
        for (Produto p : lista) {
            cmb_Produto.addItem(p.getProCodigo() + " - " + p.getProNome());
        }
    } catch (Exception ex) {
        JOptionPane.showMessageDialog(this, "Erro ao carregar produtos.");
    }
}

// Clientes (para SAÍDA) ou Fornecedores (para ENTRADA)
private void carregarPessoasPorTipo() {
    cmb_Cliente.removeAllItems();
    String tipo = String.valueOf(cmb_Tipo.getSelectedItem());
    try {
        if ("ENTRADA".equals(tipo)) {
            lbl_Cliente.setText("FORNECEDOR:");
            for (beans.Fornecedor f : new FornecedorDAO().listar()) {
                cmb_Cliente.addItem(f.getForCodigo() + " - " + f.getForNome());
            }
        } else {
            lbl_Cliente.setText("CLIENTE:");
            for (beans.Cliente c : new ClienteDAO().listar()) {
                cmb_Cliente.addItem(c.getCliCodigo() + " - " + c.getCliNome());
            }
        }
    } catch (Exception ex) {
        JOptionPane.showMessageDialog(this, "Erro ao carregar pessoas.");
    }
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
        btn_Salvar = new javax.swing.JButton();
        btn_Limpar = new javax.swing.JButton();
        btn_Listar = new javax.swing.JButton();
        lbl_T = new javax.swing.JLabel();
        lbl_Total = new javax.swing.JLabel();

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
        cmb_Tipo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmb_TipoActionPerformed(evt);
            }
        });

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

        lbl_T.setFont(new java.awt.Font("Arial", 1, 13)); // NOI18N
        lbl_T.setText("TOTAL:");

        lbl_Total.setText("0");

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
                            .addComponent(lbl_T))
                        .addGap(30, 30, 30)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(cmb_Produto, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txt_Quantidade, javax.swing.GroupLayout.DEFAULT_SIZE, 148, Short.MAX_VALUE)
                            .addComponent(lbl_Total, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE))))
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
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbl_T)
                            .addComponent(lbl_Total))))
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
                // Lê campos
                int notaCodigo = Integer.parseInt(txt_Codigo.getText().trim());
                String tipo    = String.valueOf(cmb_Tipo.getSelectedItem());

                String pessoaItem = String.valueOf(cmb_Cliente.getSelectedItem()); 
                String prodItem   = String.valueOf(cmb_Produto.getSelectedItem());

                int pessoaCod  = extrairCodigo(pessoaItem);
                int proCodigo  = extrairCodigo(prodItem);
                int quantidade = Integer.parseInt(txt_Quantidade.getText().trim());

                // Cliente p/ SAÍDA, Fornecedor p/ ENTRADA
                Integer cliCodigo = "SAÍDA".equals(tipo)   ? pessoaCod : null;
                Integer forCodigo = "ENTRADA".equals(tipo) ? pessoaCod : null;

                // Preço do produto (não há campo de preço na tela)
                float preco = buscarPrecoProduto(proCodigo);
                // Total e label
                float total = preco * quantidade;
                lbl_Total.setText(String.valueOf(total));

                // Grava a nota (cabeçalho)
                Nota n = new Nota();
                n.setNotaCodigo(notaCodigo);
                n.setNotaTipo(tipo);
                n.setCliCodigo(cliCodigo);
                n.setForCodigo(forCodigo);
                n.setDataEmissao(new java.sql.Date(System.currentTimeMillis()));
                new NotaDAO().inserirNota(n);

                // Grava o item (item 1)
                NotaItem it = new NotaItem();
                it.setNotaCodigo(notaCodigo);
                it.setItemNumero(1);
                it.setProCodigo(proCodigo);
                it.setQuantidade(quantidade);
                it.setPrecoItem(preco);
                new NotaItemDAO().inserir(it);

                // Mostra na tabela
                DefaultTableModel m = (DefaultTableModel) tbl_Nota.getModel();
                m.setRowCount(0);
                m.addRow(new Object[]{ prodItem, quantidade, preco, total });

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Preencha números válidos.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Erro ao salvar: " + ex.getMessage());
            }

    }//GEN-LAST:event_btn_SalvarActionPerformed

    private void cmb_TipoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmb_TipoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmb_TipoActionPerformed

    private void btn_ListarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_ListarActionPerformed
        // TODO add your handling code here:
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
                new Object[]{"CÓDIGO","TIPO","DATA","PESSOA","TOTAL"}, 0);

            while (rs.next()) {
                String pessoa = rs.getString("pessoa_cliente");
                if (pessoa == null || pessoa.isEmpty()) {
                    pessoa = rs.getString("pessoa_fornecedor");
                }
                double total = rs.getDouble("total");
                if (rs.wasNull()) total = 0.0;

                model.addRow(new Object[]{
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

            rs.close(); ps.close(); conn.close();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro ao listar: " + ex.getMessage());
        }
    }//GEN-LAST:event_btn_ListarActionPerformed

    private void btn_LimparActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_LimparActionPerformed
        // TODO add your handling code here:
        
        txt_Codigo.setText("");
        txt_Data.setText("");
        txt_Quantidade.setText("");

        if (cmb_Tipo.getItemCount() > 0)    cmb_Tipo.setSelectedIndex(0);
        if (cmb_Cliente.getItemCount() > 0) cmb_Cliente.setSelectedIndex(0);
        if (cmb_Produto.getItemCount() > 0) cmb_Produto.setSelectedIndex(0);

        ((DefaultTableModel) tbl_Nota.getModel()).setRowCount(0);
        lbl_Total.setText("0");
    }//GEN-LAST:event_btn_LimparActionPerformed

   
     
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
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lbl_Cliente;
    private javax.swing.JLabel lbl_T;
    private javax.swing.JLabel lbl_Total;
    private javax.swing.JTable tbl_Nota;
    private javax.swing.JTextField txt_Codigo;
    private javax.swing.JTextField txt_Data;
    private javax.swing.JTextField txt_Quantidade;
    // End of variables declaration//GEN-END:variables
}
