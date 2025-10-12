/*
 * Classe de Lançamento de Notas (Entrada/Saída)
 * - Segue o mesmo padrão das suas outras telas (Swing + DAO).
 * - Comentários explicam cada bloco.
 */
package telas;

/**
 *
 * @author pedro
 */
public class TelaNota extends javax.swing.JFrame {


    // =========================
    // Construtor
    // =========================
    public TelaNota() {
        initComponents();                 // gerado pelo Form Editor

        configurarTabela();               // NOVO: zera a tabela
        carregarTipos();                  // NOVO: coloca SAÍDA/ENTRADA no combo
        carregarProdutos();               // NOVO: preenche "codigo - nome" dos produtos
        carregarPessoas();                // NOVO: carrega clientes (saída) ou fornecedores (entrada)

        // NOVO: zera o label do Total no formato BRL
        java.text.NumberFormat nf = java.text.NumberFormat.getCurrencyInstance(new java.util.Locale("pt","BR"));
        lbl_Total.setText(nf.format(0));

        // NOVO: quando mudar o tipo, recarrega a lista de clientes/fornecedores
        cmb_Tipo.addActionListener(e -> carregarPessoas());
    }

    // =========================
    // Métodos utilitários (NOVOS)
    // =========================

    // NOVO: Deixa a JTable vazia ao abrir a tela.
    private void configurarTabela() {
        javax.swing.table.DefaultTableModel m =
            (javax.swing.table.DefaultTableModel) tbl_Nota.getModel();
        m.setRowCount(0);
    }

    // NOVO: Coloca as opções de tipo de nota (SAÍDA/ENTRADA)
    private void carregarTipos() {
        cmb_Tipo.setModel(new javax.swing.DefaultComboBoxModel(
            new String[] { 
                "SAÍDA", "ENTRADA" }
        ));
    }

    // NOVO: Preenche o combo de produtos no formato "codigo - nome"
    private void carregarProdutos() {
        try {
            dao.ProdutoDAO pdao = new dao.ProdutoDAO();
            java.util.List<beans.Produto> lista = pdao.listar();
            cmb_Produto.removeAllItems();
            for (beans.Produto p : lista) {
                String cod = String.valueOf(p.getProCodigo()).trim(); // funciona p/ int ou String
                cmb_Produto.addItem(cod + " - " + p.getProNome());
            }
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Erro ao carregar produtos: " + e.getMessage());
        }
    }

    // NOVO: Se for ENTRADA, carrega fornecedores; se for SAÍDA, carrega clientes.
    //       Também troca o texto do label para CLIENTE/FORNECEDOR.
    private void carregarPessoas() {
        try {
            String tipoSel = String.valueOf(cmb_Tipo.getSelectedItem()).toUpperCase();
            cmb_Cliente.removeAllItems();

            if ("ENTRADA".equals(tipoSel)) {
                jLabel5.setText("FORNECEDOR:"); // AJUSTE
                dao.FornecedorDAO fdao = new dao.FornecedorDAO();
                java.util.List<beans.Fornecedor> lista = fdao.listar();
                for (beans.Fornecedor f : lista) {
                    cmb_Cliente.addItem(f.getForCodigo() + " - " + f.getForNome());
                }
            } else {
                jLabel5.setText("CLIENTE:"); // AJUSTE
                dao.ClienteDAO cdao = new dao.ClienteDAO();
                java.util.List<beans.Cliente> lista = cdao.listar();
                for (beans.Cliente c : lista) {
                    cmb_Cliente.addItem(c.getCliCodigo() + " - " + c.getCliNome());
                }
            }
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Erro ao carregar lista: " + e.getMessage());
        }
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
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
        lbl_Total = new javax.swing.JLabel();
        btn_Salvar = new javax.swing.JButton();
        btn_Limpar = new javax.swing.JButton();
        btn_Listar = new javax.swing.JButton();
        btn_Adicionar = new javax.swing.JButton();
        btn_Remover = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel1.setText("NOTA");

        jLabel2.setFont(new java.awt.Font("Arial", 1, 13)); // NOI18N
        jLabel2.setText("TIPO:");

        jLabel3.setFont(new java.awt.Font("Arial", 1, 13)); // NOI18N
        jLabel3.setText("CÓDIGO NOTA:");

        jLabel4.setFont(new java.awt.Font("Arial", 1, 13)); // NOI18N
        jLabel4.setText("DATA:");

        jLabel5.setFont(new java.awt.Font("Arial", 1, 13)); // NOI18N
        jLabel5.setText("CLIENTE:");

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
        jLabel8.setText("TOTAL:");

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

        btn_Adicionar.setFont(new java.awt.Font("Arial", 1, 13)); // NOI18N
        btn_Adicionar.setText("ADICIONAR");
        btn_Adicionar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_AdicionarActionPerformed(evt);
            }
        });

        btn_Remover.setFont(new java.awt.Font("Arial", 1, 13)); // NOI18N
        btn_Remover.setText("REMOVER");
        btn_Remover.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_RemoverActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(313, 313, 313)
                                .addComponent(jLabel1))
                            .addGroup(layout.createSequentialGroup()
                                .addContainerGap()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel2)
                                    .addComponent(jLabel3)
                                    .addComponent(jLabel4)
                                    .addComponent(jLabel5))
                                .addGap(24, 24, 24)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(cmb_Tipo, 0, 147, Short.MAX_VALUE)
                                    .addComponent(txt_Codigo)
                                    .addComponent(txt_Data)
                                    .addComponent(cmb_Cliente, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                        .addGap(0, 307, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(135, 135, 135)
                                        .addComponent(btn_Salvar, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel6)
                                            .addComponent(jLabel7)
                                            .addComponent(jLabel8))
                                        .addGap(30, 30, 30)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                                .addComponent(cmb_Produto, 0, 148, Short.MAX_VALUE)
                                                .addComponent(txt_Quantidade))
                                            .addComponent(lbl_Total, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE))))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(btn_Limpar, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(btn_Listar, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(0, 0, Short.MAX_VALUE))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                        .addGap(0, 0, Short.MAX_VALUE)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(btn_Adicionar, javax.swing.GroupLayout.DEFAULT_SIZE, 109, Short.MAX_VALUE)
                                            .addComponent(btn_Remover, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))))))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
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
                    .addComponent(txt_Data, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(cmb_Cliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(cmb_Produto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_Adicionar))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(txt_Quantidade, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_Remover))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(lbl_Total, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(25, 25, 25)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_Salvar)
                    .addComponent(btn_Limpar)
                    .addComponent(btn_Listar))
                .addContainerGap(45, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_AdicionarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_AdicionarActionPerformed
        // TODO add your handling code here:
        // Adiciona produto na tabela e recalcula TOTAL
        try {
            Object selProd = cmb_Produto.getSelectedItem();
            if (selProd == null) {
                javax.swing.JOptionPane.showMessageDialog(this, "Selecione um produto.");
                return;
            }
            String prodDisplay = selProd.toString();   // ex.: "101 - Arroz"
            String[] partes = prodDisplay.split("-", 2);
            int proCodigo = -1;
            String nomeProdutoFiltro = prodDisplay.trim();
            if (partes.length > 0) {                  // tenta pegar o código antes do " - "
                try { proCodigo = Integer.parseInt(partes[0].trim()); } catch (Exception ignore) {}
            }

            // quantidade
            int qtd = Integer.parseInt(txt_Quantidade.getText().trim());
            if (qtd <= 0) {
                javax.swing.JOptionPane.showMessageDialog(this, "Quantidade deve ser maior que zero.");
                return;
            }

            // busca o produto no DAO (por código OU por nome, compatível com bean int ou String)
            beans.Produto produto = null;
            java.util.List<beans.Produto> prods = new dao.ProdutoDAO().listar();
            for (beans.Produto p : prods) {
                try {
                    int cod = Integer.parseInt(String.valueOf(p.getProCodigo()).trim());
                    if (cod == proCodigo) { produto = p; break; }
                } catch (Exception ignore) {}

                if (produto == null && p.getProNome() != null &&
                    p.getProNome().equalsIgnoreCase(nomeProdutoFiltro)) {
                    produto = p;
                }
            }
            if (produto == null) {
                javax.swing.JOptionPane.showMessageDialog(this, "Produto não encontrado na base.");
                return;
            }

            double preco = produto.getProPrecoVenda();     // preço unitário (float no bean, usamos como double aqui)
            double subtotal = preco * qtd;

            javax.swing.table.DefaultTableModel m =
                    (javax.swing.table.DefaultTableModel) tbl_Nota.getModel();

            // 1ª coluna guarda "codigo - nome" pra depois extrair o código na gravação
            String display = (produto.getProCodigo() + " - " + produto.getProNome());
            m.addRow(new Object[]{ display, qtd, preco, subtotal });

            // recalcula total
            double total = 0.0;
            for (int i = 0; i < m.getRowCount(); i++) {
                Object v = m.getValueAt(i, 3); // SUBTOTAL
                total += (v instanceof Number) ? ((Number) v).doubleValue()
                        : Double.parseDouble(v.toString().replace(",", "."));
            }
            java.text.NumberFormat nf =
                    java.text.NumberFormat.getCurrencyInstance(new java.util.Locale("pt","BR"));
            lbl_Total.setText(nf.format(total));
            txt_Quantidade.setText("");

        } catch (NumberFormatException e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Informe uma quantidade válida (inteiro).");
        }

    }//GEN-LAST:event_btn_AdicionarActionPerformed

    private void btn_RemoverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_RemoverActionPerformed
        // TODO add your handling code here:
        // Remove a linha selecionada e recalcula TOTAL
         int row = tbl_Nota.getSelectedRow();
        if (row == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, "Selecione um item para remover.");
            return;
        }
        javax.swing.table.DefaultTableModel m =
                (javax.swing.table.DefaultTableModel) tbl_Nota.getModel();
        m.removeRow(row);

        // recalcula total
        double total = 0.0;
        for (int i = 0; i < m.getRowCount(); i++) {
            Object v = m.getValueAt(i, 3); // SUBTOTAL
            total += (v instanceof Number) ? ((Number) v).doubleValue()
                    : Double.parseDouble(v.toString().replace(",", "."));
        }
        java.text.NumberFormat nf =
                java.text.NumberFormat.getCurrencyInstance(new java.util.Locale("pt","BR"));
        lbl_Total.setText(nf.format(total));
    }//GEN-LAST:event_btn_RemoverActionPerformed

    private void btn_SalvarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_SalvarActionPerformed
        // TODO add your handling code here:
        
        // Persiste a nota (cabeçalho) e seus itens
        try {
            int notaCodigo = Integer.parseInt(txt_Codigo.getText().trim());

            javax.swing.table.DefaultTableModel m =
                    (javax.swing.table.DefaultTableModel) tbl_Nota.getModel();
            if (m.getRowCount() == 0) {
                javax.swing.JOptionPane.showMessageDialog(this, "Inclua ao menos um item antes de salvar.");
                return;
            }

            // tipo (força para ENTRADA/SAIDA)
            String tipo = String.valueOf(cmb_Tipo.getSelectedItem());
            tipo = tipo.toUpperCase().contains("ENTRADA") ? "ENTRADA" : "SAIDA";

            // pessoa (cliente/fornecedor) -> espera "codigo - nome"
            Integer cliCodigo = null, forCodigo = null;
            Object selPessoa = cmb_Cliente.getSelectedItem();
            if (selPessoa != null) {
                String s = selPessoa.toString();
                String[] p = s.split("-", 2);
                try {
                    int cod = Integer.parseInt(p[0].trim());
                    if ("ENTRADA".equals(tipo)) forCodigo = cod; else cliCodigo = cod;
                } catch (Exception e) {
                    javax.swing.JOptionPane.showMessageDialog(this,
                            "Não foi possível identificar o código do cliente/fornecedor: " + s);
                    return;
                }
            } else {
                javax.swing.JOptionPane.showMessageDialog(this, "Selecione cliente/fornecedor.");
                return;
            }

            // data (dd/MM/yyyy) -> se falhar, usa hoje
            java.sql.Date dataSql;
            try {
                java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("dd/MM/yyyy");
                sdf.setLenient(false);
                java.util.Date d = sdf.parse(txt_Data.getText().trim());
                dataSql = new java.sql.Date(d.getTime());
            } catch (Exception e) {
                dataSql = new java.sql.Date(System.currentTimeMillis());
            }

            // monta a nota e insere
            beans.Nota n = new beans.Nota();
            n.setNotaCodigo(notaCodigo);
            n.setNotaTipo(tipo);
            n.setCliCodigo(cliCodigo);
            n.setForCodigo(forCodigo);
            n.setDataEmissao(dataSql);

            dao.NotaDAO notaDAO = new dao.NotaDAO();
            notaDAO.inserirNota(n);

            // itens: percorre a tabela e grava cada item
            java.util.List<beans.NotaItem> itens = new java.util.ArrayList<>();
            for (int i = 0; i < m.getRowCount(); i++) {
                String prodDisplay = String.valueOf(m.getValueAt(i, 0)); // "123 - Nome"
                String[] partes = prodDisplay.split("-", 2);
                int proCodigo = Integer.parseInt(partes[0].trim());

                int quantidade;
                Object qObj = m.getValueAt(i, 1);
                quantidade = (qObj instanceof Number) ? ((Number) qObj).intValue()
                        : Integer.parseInt(qObj.toString());

                float preco;
                Object pObj = m.getValueAt(i, 2);
                preco = (pObj instanceof Number) ? ((Number) pObj).floatValue()
                        : Float.parseFloat(pObj.toString().replace(",", "."));

                beans.NotaItem it = new beans.NotaItem();
                it.setNotaCodigo(notaCodigo);
                it.setItemNumero(i + 1);
                it.setProCodigo(proCodigo);
                it.setQuantidade(quantidade);
                it.setPrecoItem(preco);

                itens.add(it);
            }
            notaDAO.inserirItens(itens);

            javax.swing.JOptionPane.showMessageDialog(this, "Nota salva com sucesso!");
            btn_LimparActionPerformed(null);

        } catch (NumberFormatException e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Código da Nota inválido.");
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Erro ao salvar: " + e.getMessage());
        }

    }//GEN-LAST:event_btn_SalvarActionPerformed

    private void btn_LimparActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_LimparActionPerformed
        // TODO add your handling code here:
        // Limpa campos e tabela e zera total
        txt_Codigo.setText("");
        txt_Data.setText("");
        txt_Quantidade.setText("");
        if (cmb_Tipo.getItemCount() > 0) cmb_Tipo.setSelectedIndex(0);
        if (cmb_Cliente.getItemCount() > 0) cmb_Cliente.setSelectedIndex(0);
        if (cmb_Produto.getItemCount() > 0) cmb_Produto.setSelectedIndex(0);

        javax.swing.table.DefaultTableModel m =
                (javax.swing.table.DefaultTableModel) tbl_Nota.getModel();
        m.setRowCount(0);

        java.text.NumberFormat nf =
                java.text.NumberFormat.getCurrencyInstance(new java.util.Locale("pt","BR"));
        lbl_Total.setText(nf.format(0));

    }//GEN-LAST:event_btn_LimparActionPerformed

    private void btn_ListarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_ListarActionPerformed
        // TODO add your handling code here:
        // Placeholder: ajuste conforme sua estratégia de listagem (outra tela, JTable, etc.)
        // Lista cabeçalhos de notas + total (somatório dos itens) em uma tabela modal
    final String SQL =
        "SELECT n.nota_codigo, n.nota_tipo, n.data_emissao, " +
        "       COALESCE(c.cli_nome, f.for_nome) AS pessoa, " +
        "       COALESCE(SUM(i.quantidade * i.preco_item), 0) AS total " +
        "FROM nota n " +
        "LEFT JOIN cliente    c ON c.cli_codigo = n.cli_codigo " +
        "LEFT JOIN fornecedor f ON f.for_codigo = n.for_codigo " +
        "LEFT JOIN nota_item  i ON i.nota_codigo = n.nota_codigo " +
        "GROUP BY n.nota_codigo, n.nota_tipo, n.data_emissao, pessoa " +
        "ORDER BY n.nota_codigo";

    try (java.sql.Connection conn = new conexao.Conexao().getConexao();
         java.sql.PreparedStatement ps = conn.prepareStatement(SQL);
         java.sql.ResultSet rs = ps.executeQuery()) {

        // Modelo somente leitura
        javax.swing.table.DefaultTableModel model = new javax.swing.table.DefaultTableModel(
            new Object[] { "CÓDIGO", "TIPO", "DATA", "PESSOA", "TOTAL" }, 0
        ) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };

        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("dd/MM/yyyy");
        java.text.NumberFormat nf = java.text.NumberFormat.getCurrencyInstance(new java.util.Locale("pt","BR"));

        while (rs.next()) {
            int cod = rs.getInt("nota_codigo");
            String tipo = rs.getString("nota_tipo");
            java.sql.Date data = rs.getDate("data_emissao");
            String pessoa = rs.getString("pessoa");
            double total = rs.getDouble("total");

            model.addRow(new Object[] {
                cod,
                tipo,
                (data != null ? sdf.format(data) : ""),
                pessoa,
                nf.format(total)
            });
        }

        // Monta a JTable e mostra num dialog
        javax.swing.JTable grid = new javax.swing.JTable(model);
        grid.setAutoCreateRowSorter(true); // permite ordenar ao clicar no cabeçalho
        javax.swing.JScrollPane sp = new javax.swing.JScrollPane(grid);
        sp.setPreferredSize(new java.awt.Dimension(700, 320));

        javax.swing.JOptionPane.showMessageDialog(
            this, sp, "Notas lançadas", javax.swing.JOptionPane.PLAIN_MESSAGE
        );

    } catch (Exception e) {
        javax.swing.JOptionPane.showMessageDialog(this, "Erro ao listar notas: " + e.getMessage());
    }
    
    }//GEN-LAST:event_btn_ListarActionPerformed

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
            java.util.logging.Logger.getLogger(TelaNota.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(TelaNota.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(TelaNota.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(TelaNota.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> {
            new TelaNota().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_Adicionar;
    private javax.swing.JButton btn_Limpar;
    private javax.swing.JButton btn_Listar;
    private javax.swing.JButton btn_Remover;
    private javax.swing.JButton btn_Salvar;
    private javax.swing.JComboBox cmb_Cliente;
    private javax.swing.JComboBox cmb_Produto;
    private javax.swing.JComboBox cmb_Tipo;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lbl_Total;
    private javax.swing.JTable tbl_Nota;
    private javax.swing.JTextField txt_Codigo;
    private javax.swing.JTextField txt_Data;
    private javax.swing.JTextField txt_Quantidade;
    // End of variables declaration//GEN-END:variables
}
