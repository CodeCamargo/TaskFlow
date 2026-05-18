/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package br.com.senac.uc15.Forms;

import br.com.senac.uc15.Class.Agendamento;
import br.com.senac.uc15.Class.Clientes;
import br.com.senac.uc15.Class.Profissionais;
import br.com.senac.uc15.Class.Servicos;
import br.com.senac.uc15.Class.Usuario;
import br.com.senac.uc15.Tools.AgendamentoDAO;
import br.com.senac.uc15.Tools.ClientesDAO;
import br.com.senac.uc15.Tools.ProfissionaisDAO;
import br.com.senac.uc15.Tools.ServicosDAO;
import java.awt.CardLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;


/**
 *
 * @author crist
 */
public class FrameAgenda extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrameAgenda.class.getName());
        Usuario user;
        int larguraAberto = 175;
        int larguraFechado = 0;
        boolean menuVisivel = true;
        CardLayout cl;
        int anoAtual;
        int mesInicio;
        LocalDate lc;
        List<Agendamento> listaDash = new ArrayList<Agendamento>();
        Servicos sr;
        Clientes cli;
        Profissionais pro;
        
        
        public void preencherTabelaDashBoard(List<Agendamento> lista){
            
            DefaultTableModel model = new DefaultTableModel( new Object[]{"Profissional", "Cliente", "Serviço", "Valor", "Data", "Horario","Status"},0);
            
            int agendados = 0; int concluidos = 0; 
            
            for(Agendamento a : lista){
                if(a.getData().equals(LocalDate.now())){
                    listaDash.add(a);
                    
                    model.addRow(new Object[]{
                        a.getProfissional().getNome(),
                        a.getCliente().getNome(),
                        a.getServico().getNome(),
                        String.valueOf(a.getServico().getPreco()),
                        a.getData().toString(),
                        String.valueOf(a.getHorario())+":00",
                        a.getStatus().getDescricao()
                    });
                    agendados ++;
                    if(a.getStatus().getDescricao().toLowerCase().equals("concluido")){
                        concluidos ++;
                    }   
                }
            }
            
            int pendentes = agendados - concluidos;
            
            lblAgendados.setText(String.valueOf(agendados)); 
            lblPendentes.setText(String.valueOf(pendentes));
            lblConcluidos.setText(String.valueOf(concluidos));
            
            
            tblDashBoard.setModel(model);
            
            
        }
        
        public void preencherTabelaAgendamento(List<Agendamento> lista){
            String columns[] = {"ID", "Profissional", "Cliente", "Serviço", "Valor", "Data", "Horario","Status"};
            String dados[][] = new String[lista.size()][columns.length];
            
            int i = 0;
            for(Agendamento a : lista){
                if(a.getData().isBefore(LocalDate.now())){
                    AgendamentoDAO.excluir(a.getId());
                }else{
                dados[i] = new String[]{
                    String.valueOf(a.getId()),
                    a.getProfissional().getNome(),
                    a.getCliente().getNome(),
                    a.getServico().getNome(),
                    String.valueOf(a.getServico().getPreco()),
                    a.getData().toString(),
                    String.valueOf(a.getHorario())+":00",
                    a.getStatus().getDescricao()
                };}
                i++;
            }
            
            tblAgendamento.setModel(new DefaultTableModel(dados,columns));
            tblAgendamento.getColumnModel().getColumn(0).setMinWidth(0);
            tblAgendamento.getColumnModel().getColumn(0).setMaxWidth(0);
            tblAgendamento.getColumnModel().getColumn(0).setWidth(0);
        }
        
        public void preencherTabelaProfissional(List<Profissionais> lista){
            String columns[] = {"nome","e-mail","telefone","cargo","Horario"};
            String dados[][] = new String[lista.size()][columns.length];
            
            cbProfissional.removeAllItems();
            
            int i = 0;
            for(Profissionais p : lista){
                dados[i] = new String[]{
                    p.getNome(),p.getEmail(),p.getTelefone(),p.getCargo(),String.valueOf(p.getInicio())+":00 - "+String.valueOf(p.getFim())+":00"
                };
                i++;
            }
            
            DefaultTableModel model = new DefaultTableModel(dados, columns);
            tblProfissionais.setModel(model);
        }
        
        public void preencherTabelaCliente(List<Clientes> lista){
            String columns[] = {"nome","e-mail","telefone","detalhes"};
            String dados[][] = new String[lista.size()][columns.length];
            
            cbCliente.removeAllItems();
            
            int i = 0;
            for(Clientes c : lista){
                dados[i] = new String[]{
                    c.getNome(),c.getEmail(),c.getTelefone(),c.getDetalhes()
                };
                i++;
            }
            
            DefaultTableModel model = new DefaultTableModel(dados, columns);
            tblClientes.setModel(model);
        }
        
        public void preencherTabelaServicos(List<Servicos> lista){
            String columns[] = {"nome","detalhes","preço"};
            String dados[][] = new String[lista.size()][columns.length];
            
            cbServico.removeAllItems();
            
            int i = 0;
            for(Servicos s : lista){
                dados[i] = new String[]{
                    s.getNome(),s.getDescricao(),String.valueOf(s.getPreco())
                };
                i++;
            }
            
            DefaultTableModel model = new DefaultTableModel(dados, columns);
            tblServicos.setModel(model);
        }
        
        public void preencherComboBox(){
            cbCliente.removeAllItems();
            cbProfissional.removeAllItems();
            cbServico.removeAllItems();
            for(Clientes c: ClientesDAO.getClientes()){
                cbCliente.addItem(c);
            }
            for(Profissionais p: ProfissionaisDAO.getProfissionais()){
                cbProfissional.addItem(p);
            }
            for(Servicos s: ServicosDAO.getServicos()){
                cbServico.addItem(s);
            }
        }
        
        public String formataMes(int i){
            String mes = null;
            switch(i){
            case 1 -> mes = "jan";
            case 2 -> mes = "fev";
            case 3 -> mes = "mar";
            case 4 -> mes = "abr";
            case 5 -> mes = "mai";
            case 6 -> mes = "jun";
            case 7 -> mes = "jul";
            case 8 -> mes = "ago";
            case 9 -> mes = "set";
            case 10 -> mes = "out";
            case 11 -> mes = "nov";
            case 12 -> mes = "dez";
            }
            return mes;
        }
        
        public int formataMesInt(String s){
            int i = 1;
            switch (s) {
                case "jan" -> i = 1;
                case "fev" -> i = 2;
                case "mar" -> i = 3;
                case "abr" -> i = 4;
                case "mai" -> i = 5;
                case "jun" -> i = 6;
                case "jul" -> i = 7;
                case "ago" -> i = 8;
                case "set" -> i = 9;
                case "out" -> i = 10;
                case "nov" -> i = 11;
                case "dez" -> i = 12;
            }
            return i;
        }
        
        public LocalDate validaData(){
            String ano = String.valueOf(cbAno.getSelectedItem());
            
            String mes;
            if(String.valueOf(formataMesInt(String.valueOf(cbMes.getSelectedItem()))).length() == 1){
                mes = String.valueOf(formataMesInt(String.valueOf(cbMes.getSelectedItem()))).replaceAll("(\\d)$","0$1");
            }else{
                mes = String.valueOf(formataMesInt(String.valueOf(cbMes.getSelectedItem())));
            }
            
            String dia;
            if(String.valueOf(cbDia.getSelectedItem()).length() == 1){
                dia = String.valueOf(cbDia.getSelectedItem()).replaceAll("(\\d)$","0$1");
            }else{
                dia = String.valueOf(cbDia.getSelectedItem());
            }
            
            lc = LocalDate.parse(ano+"-"+mes+"-"+dia);
            return lc;
    
        }
        
        public void marcarHorario(int horario){
            
            AgendamentoDAO.cadastrar(new Agendamento(
                (Clientes)cbCliente.getSelectedItem(), 
                (Profissionais)cbProfissional.getSelectedItem(),
                (Servicos)cbServico.getSelectedItem(),
                validaData(),
                horario));
            preencherTabelaAgendamento(AgendamentoDAO.getAgendamento());
            preencherTabelaDashBoard(AgendamentoDAO.getAgendamento());
        }
    /**
     * Creates new form FrameAgenda
     */
    public FrameAgenda(Usuario user) {
        initComponents();
        this.setSize(750, 500);
        cl = (CardLayout) PainelCentral.getLayout();
        this.user = user;
        lblEditavel.setText("Olá "+user.getNome()+" seja bem vindo a sua agenda dinamica!");
        preencherTabelaDashBoard(AgendamentoDAO.getAgendamento());
        tblAgendamento.getTableHeader().setResizingAllowed(false);
        tblAgendamento.getTableHeader().setReorderingAllowed(false);
        tblDashBoard.getTableHeader().setResizingAllowed(false);
        tblDashBoard.getTableHeader().setReorderingAllowed(false);
        tblProfissionais.getTableHeader().setResizingAllowed(false);
        tblProfissionais.getTableHeader().setReorderingAllowed(false);
        tblClientes.getTableHeader().setResizingAllowed(false);
        tblClientes.getTableHeader().setReorderingAllowed(false);
        tblServicos.getTableHeader().setResizingAllowed(false);
        tblServicos.getTableHeader().setReorderingAllowed(false);
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel6 = new javax.swing.JPanel();
        Menu = new javax.swing.JPanel();
        btnDashBoard = new javax.swing.JButton();
        btnProfissional = new javax.swing.JButton();
        btnCliente = new javax.swing.JButton();
        btnServicos = new javax.swing.JButton();
        btnAgenda = new javax.swing.JButton();
        PainelCentral = new javax.swing.JPanel();
        ProxHorario = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblDashBoard = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        jPanel9 = new javax.swing.JPanel();
        btnAgendamentos = new javax.swing.JButton();
        btnCancelaAgenda = new javax.swing.JButton();
        btnConcluirAgendamento = new javax.swing.JButton();
        jPanel7 = new javax.swing.JPanel();
        lblEditavel = new javax.swing.JLabel();
        jPanel8 = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        lblAgendados = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        lblPendentes = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        lblConcluidos = new javax.swing.JLabel();
        CadastroProfissional = new javax.swing.JPanel();
        jPanel10 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblProfissionais = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        jPanel29 = new javax.swing.JPanel();
        btnEditarProfissional = new javax.swing.JButton();
        btnCadastrar9 = new javax.swing.JButton();
        jPanel11 = new javax.swing.JPanel();
        lblEditavel1 = new javax.swing.JLabel();
        jPanel12 = new javax.swing.JPanel();
        jPanel13 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        txtNomeProf = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        txtEmailProf = new javax.swing.JTextField();
        txtTelefoneProf = new javax.swing.JFormattedTextField();
        btnCadastrar = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();
        jLabel10 = new javax.swing.JLabel();
        txtCargo = new javax.swing.JTextField();
        jLabel25 = new javax.swing.JLabel();
        cbInicio = new javax.swing.JComboBox<>();
        cbFim = new javax.swing.JComboBox<>();
        btnSalvarProfissional = new javax.swing.JButton();
        CadastroCliente = new javax.swing.JPanel();
        jPanel14 = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tblClientes = new javax.swing.JTable();
        jLabel11 = new javax.swing.JLabel();
        jPanel28 = new javax.swing.JPanel();
        btnEditarCliente = new javax.swing.JButton();
        btnCadastrar7 = new javax.swing.JButton();
        jPanel15 = new javax.swing.JPanel();
        lblEditavel2 = new javax.swing.JLabel();
        jPanel16 = new javax.swing.JPanel();
        jPanel17 = new javax.swing.JPanel();
        jLabel12 = new javax.swing.JLabel();
        txtNomeCliente = new javax.swing.JTextField();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        txtEmailCliente = new javax.swing.JTextField();
        txtTelefoneCliente = new javax.swing.JFormattedTextField();
        btnCadastrar1 = new javax.swing.JButton();
        btnCancelar1 = new javax.swing.JButton();
        jLabel15 = new javax.swing.JLabel();
        txtDetalhes = new javax.swing.JTextField();
        btnSalvarCliente = new javax.swing.JButton();
        CadastroServicos = new javax.swing.JPanel();
        jPanel18 = new javax.swing.JPanel();
        jScrollPane4 = new javax.swing.JScrollPane();
        tblServicos = new javax.swing.JTable();
        jLabel16 = new javax.swing.JLabel();
        jPanel27 = new javax.swing.JPanel();
        btnEditarServicos = new javax.swing.JButton();
        btnExcluirServico = new javax.swing.JButton();
        jPanel19 = new javax.swing.JPanel();
        lblEditavel3 = new javax.swing.JLabel();
        jPanel20 = new javax.swing.JPanel();
        jPanel21 = new javax.swing.JPanel();
        jLabel17 = new javax.swing.JLabel();
        txtNomeServico = new javax.swing.JTextField();
        jLabel18 = new javax.swing.JLabel();
        txtDetalhesServico = new javax.swing.JTextField();
        txtPreco = new javax.swing.JFormattedTextField();
        btnCadastrar2 = new javax.swing.JButton();
        btnCancelar2 = new javax.swing.JButton();
        jLabel19 = new javax.swing.JLabel();
        btnSalvarServico = new javax.swing.JButton();
        CadastroAgendamento = new javax.swing.JPanel();
        jPanel22 = new javax.swing.JPanel();
        jScrollPane5 = new javax.swing.JScrollPane();
        tblAgendamento = new javax.swing.JTable();
        jPanel26 = new javax.swing.JPanel();
        btnCancelarAgendamentoAgenda = new javax.swing.JButton();
        btnConcluirAgendamentoAgenda = new javax.swing.JButton();
        jPanel30 = new javax.swing.JPanel();
        jLabel20 = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        txtPesquisa = new javax.swing.JTextField();
        jPanel23 = new javax.swing.JPanel();
        lblEditavel4 = new javax.swing.JLabel();
        jPanel24 = new javax.swing.JPanel();
        jPanel25 = new javax.swing.JPanel();
        jLabel21 = new javax.swing.JLabel();
        ctnSelecionarHorario = new javax.swing.JButton();
        btnCancelarAgendamento = new javax.swing.JButton();
        jLabel22 = new javax.swing.JLabel();
        cbCliente = new javax.swing.JComboBox<>();
        cbProfissional = new javax.swing.JComboBox<>();
        jLabel23 = new javax.swing.JLabel();
        cbServico = new javax.swing.JComboBox<>();
        jLabel24 = new javax.swing.JLabel();
        cbDia = new javax.swing.JComboBox<>();
        cbMes = new javax.swing.JComboBox<>();
        cbAno = new javax.swing.JComboBox<>();
        jPanel2 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        btnMenu = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        jPanel6.setLayout(new java.awt.BorderLayout());

        Menu.setBackground(new java.awt.Color(45, 103, 229));

        btnDashBoard.setBackground(new java.awt.Color(45, 103, 229));
        btnDashBoard.setFont(new java.awt.Font("Segoe UI Emoji", 1, 18)); // NOI18N
        btnDashBoard.setForeground(new java.awt.Color(255, 255, 255));
        btnDashBoard.setText("● DashBoard");
        btnDashBoard.addActionListener(this::btnDashBoardActionPerformed);

        btnProfissional.setBackground(new java.awt.Color(45, 103, 229));
        btnProfissional.setFont(new java.awt.Font("Segoe UI Emoji", 1, 18)); // NOI18N
        btnProfissional.setForeground(new java.awt.Color(255, 255, 255));
        btnProfissional.setText("● Profissional");
        btnProfissional.addActionListener(this::btnProfissionalActionPerformed);

        btnCliente.setBackground(new java.awt.Color(45, 103, 229));
        btnCliente.setFont(new java.awt.Font("Segoe UI Emoji", 1, 18)); // NOI18N
        btnCliente.setForeground(new java.awt.Color(255, 255, 255));
        btnCliente.setText("● Cliente        ");
        btnCliente.addActionListener(this::btnClienteActionPerformed);

        btnServicos.setBackground(new java.awt.Color(45, 103, 229));
        btnServicos.setFont(new java.awt.Font("Segoe UI Emoji", 1, 18)); // NOI18N
        btnServicos.setForeground(new java.awt.Color(255, 255, 255));
        btnServicos.setText("● Serviços     ");
        btnServicos.addActionListener(this::btnServicosActionPerformed);

        btnAgenda.setBackground(new java.awt.Color(45, 103, 229));
        btnAgenda.setFont(new java.awt.Font("Segoe UI Emoji", 1, 18)); // NOI18N
        btnAgenda.setForeground(new java.awt.Color(255, 255, 255));
        btnAgenda.setText("● Agenda     ");
        btnAgenda.addActionListener(this::btnAgendaActionPerformed);

        javax.swing.GroupLayout MenuLayout = new javax.swing.GroupLayout(Menu);
        Menu.setLayout(MenuLayout);
        MenuLayout.setHorizontalGroup(
            MenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(MenuLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(MenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(MenuLayout.createSequentialGroup()
                        .addGroup(MenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btnCliente, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnProfissional, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnDashBoard, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnServicos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(btnAgenda, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        MenuLayout.setVerticalGroup(
            MenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(MenuLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnDashBoard, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnProfissional, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnServicos, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnAgenda, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(571, Short.MAX_VALUE))
        );

        jPanel6.add(Menu, java.awt.BorderLayout.WEST);

        PainelCentral.setLayout(new java.awt.CardLayout());

        ProxHorario.setBackground(new java.awt.Color(231, 231, 231));
        ProxHorario.setLayout(new java.awt.BorderLayout());

        jPanel3.setBackground(new java.awt.Color(209, 209, 209));
        jPanel3.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)
        );
        jPanel3.setPreferredSize(new java.awt.Dimension(624, 600));
        jPanel3.setLayout(new java.awt.BorderLayout());

        tblDashBoard.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Hora", "Cliente", "Profissional", "Valor"
            }
        ));
        jScrollPane1.setViewportView(tblDashBoard);

        jPanel3.add(jScrollPane1, java.awt.BorderLayout.CENTER);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(51, 51, 51));
        jLabel1.setText("Seus próximos agendamentos");
        jPanel3.add(jLabel1, java.awt.BorderLayout.PAGE_START);

        btnAgendamentos.setBackground(new java.awt.Color(45, 103, 229));
        btnAgendamentos.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnAgendamentos.setForeground(new java.awt.Color(255, 255, 255));
        btnAgendamentos.setText("Todos Agendamentos");
        btnAgendamentos.addActionListener(this::btnAgendamentosActionPerformed);

        btnCancelaAgenda.setBackground(new java.awt.Color(45, 103, 229));
        btnCancelaAgenda.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnCancelaAgenda.setForeground(new java.awt.Color(255, 255, 255));
        btnCancelaAgenda.setText("Cancelar");
        btnCancelaAgenda.addActionListener(this::btnCancelaAgendaActionPerformed);

        btnConcluirAgendamento.setBackground(new java.awt.Color(45, 103, 229));
        btnConcluirAgendamento.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnConcluirAgendamento.setForeground(new java.awt.Color(255, 255, 255));
        btnConcluirAgendamento.setText("Concluir");
        btnConcluirAgendamento.addActionListener(this::btnConcluirAgendamentoActionPerformed);

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel9Layout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addComponent(btnCancelaAgenda)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 78, Short.MAX_VALUE)
                .addComponent(btnAgendamentos)
                .addGap(77, 77, 77)
                .addComponent(btnConcluirAgendamento)
                .addGap(59, 59, 59))
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel9Layout.createSequentialGroup()
                .addContainerGap(16, Short.MAX_VALUE)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnConcluirAgendamento)
                    .addComponent(btnCancelaAgenda)
                    .addComponent(btnAgendamentos))
                .addContainerGap())
        );

        jPanel3.add(jPanel9, java.awt.BorderLayout.PAGE_END);

        ProxHorario.add(jPanel3, java.awt.BorderLayout.CENTER);

        jPanel7.setBackground(new java.awt.Color(209, 209, 209));
        jPanel7.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)
        );
        jPanel7.setLayout(new java.awt.BorderLayout());

        lblEditavel.setBackground(new java.awt.Color(209, 209, 209));
        lblEditavel.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblEditavel.setForeground(new java.awt.Color(51, 51, 51));
        lblEditavel.setText("Editavel");
        lblEditavel.setVerticalTextPosition(javax.swing.SwingConstants.TOP);
        jPanel7.add(lblEditavel, java.awt.BorderLayout.PAGE_START);

        jPanel8.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10)
        );
        jPanel8.setLayout(new java.awt.GridLayout(1, 0));

        jPanel1.setBackground(new java.awt.Color(70, 130, 180));
        jPanel1.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 5, 1, 5));

        lblAgendados.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        lblAgendados.setForeground(new java.awt.Color(238, 238, 238));
        lblAgendados.setText("0");
        lblAgendados.setAlignmentX(Component.CENTER_ALIGNMENT);

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(238, 238, 238));
        jLabel3.setText("Agendados");
        jLabel3.setAlignmentX(Component.CENTER_ALIGNMENT);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(29, 29, 29)
                        .addComponent(jLabel3))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(66, 66, 66)
                        .addComponent(lblAgendados)))
                .addGap(34, 34, 34))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblAgendados, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        jPanel8.add(jPanel1);

        jPanel4.setBackground(new java.awt.Color(255, 140, 0));
        jPanel4.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(238, 238, 238));
        jLabel6.setText("Pendentes");

        lblPendentes.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        lblPendentes.setForeground(new java.awt.Color(238, 238, 238));
        lblPendentes.setText("0");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(73, 73, 73)
                        .addComponent(lblPendentes))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(30, 30, 30)
                        .addComponent(jLabel6)))
                .addContainerGap(105, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblPendentes)
                .addContainerGap())
        );

        jPanel8.add(jPanel4);

        jPanel5.setBackground(new java.awt.Color(60, 179, 113));
        jPanel5.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(238, 238, 238));
        jLabel8.setText("Concluidos");

        lblConcluidos.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        lblConcluidos.setForeground(new java.awt.Color(238, 238, 238));
        lblConcluidos.setText("0");

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap(98, Short.MAX_VALUE)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                        .addComponent(jLabel8)
                        .addGap(33, 33, 33))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                        .addComponent(lblConcluidos)
                        .addGap(68, 68, 68))))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addComponent(jLabel8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblConcluidos)
                .addContainerGap(18, Short.MAX_VALUE))
        );

        jPanel8.add(jPanel5);

        jPanel7.add(jPanel8, java.awt.BorderLayout.CENTER);

        ProxHorario.add(jPanel7, java.awt.BorderLayout.PAGE_START);

        PainelCentral.add(ProxHorario, "ProxHorario");

        CadastroProfissional.setBackground(new java.awt.Color(231, 231, 231));
        CadastroProfissional.setLayout(new java.awt.BorderLayout());

        jPanel10.setBackground(new java.awt.Color(209, 209, 209));
        jPanel10.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)
        );
        jPanel10.setPreferredSize(new java.awt.Dimension(624, 600));
        jPanel10.setLayout(new java.awt.BorderLayout());

        tblProfissionais.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Nome", "Telefone", "E-mail"
            }
        ));
        jScrollPane2.setViewportView(tblProfissionais);

        jPanel10.add(jScrollPane2, java.awt.BorderLayout.CENTER);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(51, 51, 51));
        jLabel2.setText("Profissionais");
        jPanel10.add(jLabel2, java.awt.BorderLayout.PAGE_START);

        btnEditarProfissional.setBackground(new java.awt.Color(45, 103, 229));
        btnEditarProfissional.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        btnEditarProfissional.setForeground(new java.awt.Color(255, 255, 255));
        btnEditarProfissional.setText("Editar");
        btnEditarProfissional.addActionListener(this::btnEditarProfissionalActionPerformed);

        btnCadastrar9.setBackground(new java.awt.Color(45, 103, 229));
        btnCadastrar9.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        btnCadastrar9.setForeground(new java.awt.Color(255, 255, 255));
        btnCadastrar9.setText("Excluir");
        btnCadastrar9.addActionListener(this::btnCadastrar9ActionPerformed);

        javax.swing.GroupLayout jPanel29Layout = new javax.swing.GroupLayout(jPanel29);
        jPanel29.setLayout(jPanel29Layout);
        jPanel29Layout.setHorizontalGroup(
            jPanel29Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel29Layout.createSequentialGroup()
                .addGap(39, 39, 39)
                .addComponent(btnCadastrar9, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 330, Short.MAX_VALUE)
                .addComponent(btnEditarProfissional, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(28, 28, 28))
        );
        jPanel29Layout.setVerticalGroup(
            jPanel29Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel29Layout.createSequentialGroup()
                .addContainerGap(11, Short.MAX_VALUE)
                .addGroup(jPanel29Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnEditarProfissional, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCadastrar9, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12))
        );

        jPanel10.add(jPanel29, java.awt.BorderLayout.PAGE_END);

        CadastroProfissional.add(jPanel10, java.awt.BorderLayout.CENTER);

        jPanel11.setBackground(new java.awt.Color(209, 209, 209));
        jPanel11.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)
        );
        jPanel11.setLayout(new java.awt.BorderLayout());

        lblEditavel1.setBackground(new java.awt.Color(209, 209, 209));
        lblEditavel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblEditavel1.setForeground(new java.awt.Color(51, 51, 51));
        lblEditavel1.setText("Cadastro Profissionais");
        lblEditavel1.setVerticalTextPosition(javax.swing.SwingConstants.TOP);
        jPanel11.add(lblEditavel1, java.awt.BorderLayout.PAGE_START);

        jPanel12.setLayout(new java.awt.BorderLayout());

        jPanel13.setBackground(new java.awt.Color(209, 209, 209));
        jPanel13.setForeground(new java.awt.Color(51, 51, 51));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(51, 51, 51));
        jLabel5.setText("Nome: ");

        txtNomeProf.setBackground(new java.awt.Color(209, 209, 209));
        txtNomeProf.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        txtNomeProf.setForeground(new java.awt.Color(51, 51, 51));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(51, 51, 51));
        jLabel7.setText("Telefone: ");

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(51, 51, 51));
        jLabel9.setText("E-mail: ");

        txtEmailProf.setBackground(new java.awt.Color(209, 209, 209));
        txtEmailProf.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        txtEmailProf.setForeground(new java.awt.Color(51, 51, 51));

        txtTelefoneProf.setBackground(new java.awt.Color(209, 209, 209));
        txtTelefoneProf.setForeground(new java.awt.Color(51, 51, 51));
        txtTelefoneProf.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.NumberFormatter(new java.text.DecimalFormat("#0"))));
        txtTelefoneProf.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N

        btnCadastrar.setBackground(new java.awt.Color(45, 103, 229));
        btnCadastrar.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnCadastrar.setForeground(new java.awt.Color(255, 255, 255));
        btnCadastrar.setText("Cadastrar");
        btnCadastrar.addActionListener(this::btnCadastrarActionPerformed);

        btnCancelar.setBackground(new java.awt.Color(45, 103, 229));
        btnCancelar.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnCancelar.setForeground(new java.awt.Color(255, 255, 255));
        btnCancelar.setText("Cancelar");
        btnCancelar.addActionListener(this::btnCancelarActionPerformed);

        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(51, 51, 51));
        jLabel10.setText("Cargo: ");

        txtCargo.setBackground(new java.awt.Color(209, 209, 209));
        txtCargo.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        txtCargo.setForeground(new java.awt.Color(51, 51, 51));

        jLabel25.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel25.setForeground(new java.awt.Color(51, 51, 51));
        jLabel25.setText("Horario: ");

        cbInicio.setBackground(new java.awt.Color(204, 204, 204));
        cbInicio.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        cbInicio.setForeground(new java.awt.Color(51, 51, 51));

        cbFim.setBackground(new java.awt.Color(204, 204, 204));
        cbFim.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        cbFim.setForeground(new java.awt.Color(51, 51, 51));

        btnSalvarProfissional.setBackground(new java.awt.Color(45, 103, 229));
        btnSalvarProfissional.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnSalvarProfissional.setForeground(new java.awt.Color(255, 255, 255));
        btnSalvarProfissional.setText("Salvar");
        btnSalvarProfissional.setEnabled(false);
        btnSalvarProfissional.addActionListener(this::btnSalvarProfissionalActionPerformed);

        javax.swing.GroupLayout jPanel13Layout = new javax.swing.GroupLayout(jPanel13);
        jPanel13.setLayout(jPanel13Layout);
        jPanel13Layout.setHorizontalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel13Layout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel9)
                    .addComponent(jLabel5))
                .addGap(4, 4, 4)
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel13Layout.createSequentialGroup()
                        .addComponent(txtTelefoneProf, javax.swing.GroupLayout.PREFERRED_SIZE, 177, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel10)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtCargo, javax.swing.GroupLayout.DEFAULT_SIZE, 157, Short.MAX_VALUE))
                    .addComponent(txtNomeProf)
                    .addComponent(txtEmailProf))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel13Layout.createSequentialGroup()
                .addContainerGap(62, Short.MAX_VALUE)
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel25)
                    .addComponent(jLabel7))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cbInicio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cbFim, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(370, 370, 370))
            .addGroup(jPanel13Layout.createSequentialGroup()
                .addGap(124, 124, 124)
                .addComponent(btnCancelar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnSalvarProfissional)
                .addGap(52, 52, 52)
                .addComponent(btnCadastrar)
                .addGap(133, 133, 133))
        );
        jPanel13Layout.setVerticalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel13Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txtNomeProf, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(txtEmailProf, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(txtTelefoneProf, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel10)
                    .addComponent(txtCargo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel25)
                    .addComponent(cbInicio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cbFim, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(14, 14, 14)
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnCancelar)
                    .addComponent(btnCadastrar)
                    .addComponent(btnSalvarProfissional))
                .addGap(0, 7, Short.MAX_VALUE))
        );

        jPanel12.add(jPanel13, java.awt.BorderLayout.CENTER);

        jPanel11.add(jPanel12, java.awt.BorderLayout.CENTER);

        CadastroProfissional.add(jPanel11, java.awt.BorderLayout.PAGE_START);

        PainelCentral.add(CadastroProfissional, "CadastroProfissional");

        CadastroCliente.setBackground(new java.awt.Color(231, 231, 231));
        CadastroCliente.setLayout(new java.awt.BorderLayout());

        jPanel14.setBackground(new java.awt.Color(209, 209, 209));
        jPanel14.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)
        );
        jPanel14.setPreferredSize(new java.awt.Dimension(624, 600));
        jPanel14.setLayout(new java.awt.BorderLayout());

        tblClientes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Nome", "Telefone", "E-mail"
            }
        ));
        jScrollPane3.setViewportView(tblClientes);

        jPanel14.add(jScrollPane3, java.awt.BorderLayout.CENTER);

        jLabel11.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(51, 51, 51));
        jLabel11.setText("Clientes");
        jPanel14.add(jLabel11, java.awt.BorderLayout.PAGE_START);

        btnEditarCliente.setBackground(new java.awt.Color(45, 103, 229));
        btnEditarCliente.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        btnEditarCliente.setForeground(new java.awt.Color(255, 255, 255));
        btnEditarCliente.setText("Editar");
        btnEditarCliente.addActionListener(this::btnEditarClienteActionPerformed);

        btnCadastrar7.setBackground(new java.awt.Color(45, 103, 229));
        btnCadastrar7.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        btnCadastrar7.setForeground(new java.awt.Color(255, 255, 255));
        btnCadastrar7.setText("Excluir");
        btnCadastrar7.addActionListener(this::btnCadastrar7ActionPerformed);

        javax.swing.GroupLayout jPanel28Layout = new javax.swing.GroupLayout(jPanel28);
        jPanel28.setLayout(jPanel28Layout);
        jPanel28Layout.setHorizontalGroup(
            jPanel28Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel28Layout.createSequentialGroup()
                .addGap(39, 39, 39)
                .addComponent(btnCadastrar7, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 330, Short.MAX_VALUE)
                .addComponent(btnEditarCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(28, 28, 28))
        );
        jPanel28Layout.setVerticalGroup(
            jPanel28Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel28Layout.createSequentialGroup()
                .addContainerGap(11, Short.MAX_VALUE)
                .addGroup(jPanel28Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnEditarCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCadastrar7, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12))
        );

        jPanel14.add(jPanel28, java.awt.BorderLayout.PAGE_END);

        CadastroCliente.add(jPanel14, java.awt.BorderLayout.CENTER);

        jPanel15.setBackground(new java.awt.Color(209, 209, 209));
        jPanel15.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)
        );
        jPanel15.setLayout(new java.awt.BorderLayout());

        lblEditavel2.setBackground(new java.awt.Color(209, 209, 209));
        lblEditavel2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblEditavel2.setForeground(new java.awt.Color(51, 51, 51));
        lblEditavel2.setText("Cadastro Clientes");
        lblEditavel2.setVerticalTextPosition(javax.swing.SwingConstants.TOP);
        jPanel15.add(lblEditavel2, java.awt.BorderLayout.PAGE_START);

        jPanel16.setLayout(new java.awt.BorderLayout());

        jPanel17.setBackground(new java.awt.Color(209, 209, 209));
        jPanel17.setForeground(new java.awt.Color(51, 51, 51));

        jLabel12.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(51, 51, 51));
        jLabel12.setText("Nome: ");

        txtNomeCliente.setBackground(new java.awt.Color(209, 209, 209));
        txtNomeCliente.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        txtNomeCliente.setForeground(new java.awt.Color(51, 51, 51));

        jLabel13.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(51, 51, 51));
        jLabel13.setText("Telefone: ");

        jLabel14.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(51, 51, 51));
        jLabel14.setText("E-mail: ");

        txtEmailCliente.setBackground(new java.awt.Color(209, 209, 209));
        txtEmailCliente.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        txtEmailCliente.setForeground(new java.awt.Color(51, 51, 51));

        txtTelefoneCliente.setBackground(new java.awt.Color(209, 209, 209));
        txtTelefoneCliente.setForeground(new java.awt.Color(51, 51, 51));
        txtTelefoneCliente.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.NumberFormatter(new java.text.DecimalFormat("#0"))));
        txtTelefoneCliente.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N

        btnCadastrar1.setBackground(new java.awt.Color(45, 103, 229));
        btnCadastrar1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnCadastrar1.setForeground(new java.awt.Color(255, 255, 255));
        btnCadastrar1.setText("Cadastrar");
        btnCadastrar1.addActionListener(this::btnCadastrar1ActionPerformed);

        btnCancelar1.setBackground(new java.awt.Color(45, 103, 229));
        btnCancelar1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnCancelar1.setForeground(new java.awt.Color(255, 255, 255));
        btnCancelar1.setText("Cancelar");
        btnCancelar1.addActionListener(this::btnCancelar1ActionPerformed);

        jLabel15.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(51, 51, 51));
        jLabel15.setText("Detalhes: ");

        txtDetalhes.setBackground(new java.awt.Color(209, 209, 209));
        txtDetalhes.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        txtDetalhes.setForeground(new java.awt.Color(51, 51, 51));

        btnSalvarCliente.setBackground(new java.awt.Color(45, 103, 229));
        btnSalvarCliente.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnSalvarCliente.setForeground(new java.awt.Color(255, 255, 255));
        btnSalvarCliente.setText("Salvar");
        btnSalvarCliente.setEnabled(false);
        btnSalvarCliente.addActionListener(this::btnSalvarClienteActionPerformed);

        javax.swing.GroupLayout jPanel17Layout = new javax.swing.GroupLayout(jPanel17);
        jPanel17.setLayout(jPanel17Layout);
        jPanel17Layout.setHorizontalGroup(
            jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel17Layout.createSequentialGroup()
                .addGroup(jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel17Layout.createSequentialGroup()
                        .addGroup(jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel17Layout.createSequentialGroup()
                                .addGap(35, 35, 35)
                                .addGroup(jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jLabel14)
                                    .addComponent(jLabel12))
                                .addGap(4, 4, 4))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel17Layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jLabel13)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
                        .addGroup(jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtEmailCliente)
                            .addComponent(txtNomeCliente)))
                    .addGroup(jPanel17Layout.createSequentialGroup()
                        .addGroup(jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel17Layout.createSequentialGroup()
                                .addGap(102, 102, 102)
                                .addComponent(txtTelefoneCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 177, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel17Layout.createSequentialGroup()
                                .addGap(61, 61, 61)
                                .addComponent(btnCancelar1)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel17Layout.createSequentialGroup()
                                .addComponent(jLabel15)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtDetalhes, javax.swing.GroupLayout.DEFAULT_SIZE, 210, Short.MAX_VALUE))
                            .addGroup(jPanel17Layout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(btnSalvarCliente)
                                .addGap(72, 72, 72)
                                .addComponent(btnCadastrar1)))))
                .addGap(88, 88, 88))
        );
        jPanel17Layout.setVerticalGroup(
            jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel17Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel12)
                    .addComponent(txtNomeCliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel14)
                    .addComponent(txtEmailCliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel13)
                    .addComponent(txtTelefoneCliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel15)
                    .addComponent(txtDetalhes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 14, Short.MAX_VALUE)
                .addGroup(jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnCadastrar1)
                    .addComponent(btnCancelar1)
                    .addComponent(btnSalvarCliente)))
        );

        jPanel16.add(jPanel17, java.awt.BorderLayout.CENTER);

        jPanel15.add(jPanel16, java.awt.BorderLayout.CENTER);

        CadastroCliente.add(jPanel15, java.awt.BorderLayout.PAGE_START);

        PainelCentral.add(CadastroCliente, "CadastroCliente");

        CadastroServicos.setBackground(new java.awt.Color(231, 231, 231));
        CadastroServicos.setLayout(new java.awt.BorderLayout());

        jPanel18.setBackground(new java.awt.Color(209, 209, 209));
        jPanel18.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)
        );
        jPanel18.setPreferredSize(new java.awt.Dimension(624, 600));
        jPanel18.setLayout(new java.awt.BorderLayout());

        tblServicos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Nome", "Detalhes", "Preco"
            }
        ));
        jScrollPane4.setViewportView(tblServicos);

        jPanel18.add(jScrollPane4, java.awt.BorderLayout.CENTER);

        jLabel16.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(51, 51, 51));
        jLabel16.setText("Serviços");
        jPanel18.add(jLabel16, java.awt.BorderLayout.PAGE_START);

        btnEditarServicos.setBackground(new java.awt.Color(45, 103, 229));
        btnEditarServicos.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        btnEditarServicos.setForeground(new java.awt.Color(255, 255, 255));
        btnEditarServicos.setText("Editar");
        btnEditarServicos.addActionListener(this::btnEditarServicosActionPerformed);

        btnExcluirServico.setBackground(new java.awt.Color(45, 103, 229));
        btnExcluirServico.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        btnExcluirServico.setForeground(new java.awt.Color(255, 255, 255));
        btnExcluirServico.setText("Excluir");
        btnExcluirServico.addActionListener(this::btnExcluirServicoActionPerformed);

        javax.swing.GroupLayout jPanel27Layout = new javax.swing.GroupLayout(jPanel27);
        jPanel27.setLayout(jPanel27Layout);
        jPanel27Layout.setHorizontalGroup(
            jPanel27Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel27Layout.createSequentialGroup()
                .addGap(39, 39, 39)
                .addComponent(btnExcluirServico, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 330, Short.MAX_VALUE)
                .addComponent(btnEditarServicos, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(28, 28, 28))
        );
        jPanel27Layout.setVerticalGroup(
            jPanel27Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel27Layout.createSequentialGroup()
                .addContainerGap(11, Short.MAX_VALUE)
                .addGroup(jPanel27Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnEditarServicos, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnExcluirServico, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12))
        );

        jPanel18.add(jPanel27, java.awt.BorderLayout.PAGE_END);

        CadastroServicos.add(jPanel18, java.awt.BorderLayout.CENTER);

        jPanel19.setBackground(new java.awt.Color(209, 209, 209));
        jPanel19.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)
        );
        jPanel19.setLayout(new java.awt.BorderLayout());

        lblEditavel3.setBackground(new java.awt.Color(209, 209, 209));
        lblEditavel3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblEditavel3.setForeground(new java.awt.Color(51, 51, 51));
        lblEditavel3.setText("Cadastro Serviços");
        lblEditavel3.setVerticalTextPosition(javax.swing.SwingConstants.TOP);
        jPanel19.add(lblEditavel3, java.awt.BorderLayout.PAGE_START);

        jPanel20.setLayout(new java.awt.BorderLayout());

        jPanel21.setBackground(new java.awt.Color(209, 209, 209));
        jPanel21.setForeground(new java.awt.Color(51, 51, 51));

        jLabel17.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel17.setForeground(new java.awt.Color(51, 51, 51));
        jLabel17.setText("Nome: ");

        txtNomeServico.setBackground(new java.awt.Color(209, 209, 209));
        txtNomeServico.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        txtNomeServico.setForeground(new java.awt.Color(51, 51, 51));
        txtNomeServico.addActionListener(this::txtNomeServicoActionPerformed);

        jLabel18.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel18.setForeground(new java.awt.Color(51, 51, 51));
        jLabel18.setText("Preço: ");

        txtDetalhesServico.setBackground(new java.awt.Color(209, 209, 209));
        txtDetalhesServico.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        txtDetalhesServico.setForeground(new java.awt.Color(51, 51, 51));

        txtPreco.setBackground(new java.awt.Color(209, 209, 209));
        txtPreco.setForeground(new java.awt.Color(51, 51, 51));
        txtPreco.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.NumberFormatter(new java.text.DecimalFormat("#0.00"))));
        txtPreco.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N

        btnCadastrar2.setBackground(new java.awt.Color(45, 103, 229));
        btnCadastrar2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnCadastrar2.setForeground(new java.awt.Color(255, 255, 255));
        btnCadastrar2.setText("Cadastrar");
        btnCadastrar2.addActionListener(this::btnCadastrar2ActionPerformed);

        btnCancelar2.setBackground(new java.awt.Color(45, 103, 229));
        btnCancelar2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnCancelar2.setForeground(new java.awt.Color(255, 255, 255));
        btnCancelar2.setText("Cancelar");
        btnCancelar2.addActionListener(this::btnCancelar2ActionPerformed);

        jLabel19.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel19.setForeground(new java.awt.Color(51, 51, 51));
        jLabel19.setText("Detalhes: ");

        btnSalvarServico.setBackground(new java.awt.Color(45, 103, 229));
        btnSalvarServico.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnSalvarServico.setForeground(new java.awt.Color(255, 255, 255));
        btnSalvarServico.setText("Salvar");
        btnSalvarServico.setEnabled(false);
        btnSalvarServico.addActionListener(this::btnSalvarServicoActionPerformed);

        javax.swing.GroupLayout jPanel21Layout = new javax.swing.GroupLayout(jPanel21);
        jPanel21.setLayout(jPanel21Layout);
        jPanel21Layout.setHorizontalGroup(
            jPanel21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel21Layout.createSequentialGroup()
                .addGroup(jPanel21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel21Layout.createSequentialGroup()
                        .addGap(37, 37, 37)
                        .addComponent(jLabel17)
                        .addGap(4, 4, 4))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel21Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel18, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel19, javax.swing.GroupLayout.Alignment.TRAILING))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
                .addGroup(jPanel21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtPreco, javax.swing.GroupLayout.PREFERRED_SIZE, 177, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtNomeServico, javax.swing.GroupLayout.DEFAULT_SIZE, 430, Short.MAX_VALUE)
                    .addComponent(txtDetalhesServico))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel21Layout.createSequentialGroup()
                .addGap(72, 72, 72)
                .addComponent(btnCancelar2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 226, Short.MAX_VALUE)
                .addComponent(btnSalvarServico)
                .addGap(61, 61, 61)
                .addComponent(btnCadastrar2)
                .addGap(71, 71, 71))
        );
        jPanel21Layout.setVerticalGroup(
            jPanel21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel21Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel17)
                    .addComponent(txtNomeServico, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtDetalhesServico, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel19))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel18)
                    .addComponent(txtPreco, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 14, Short.MAX_VALUE)
                .addGroup(jPanel21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnCadastrar2)
                    .addComponent(btnCancelar2)
                    .addComponent(btnSalvarServico)))
        );

        jPanel20.add(jPanel21, java.awt.BorderLayout.CENTER);

        jPanel19.add(jPanel20, java.awt.BorderLayout.CENTER);

        CadastroServicos.add(jPanel19, java.awt.BorderLayout.PAGE_START);

        PainelCentral.add(CadastroServicos, "CadastroServicos");

        CadastroAgendamento.setBackground(new java.awt.Color(231, 231, 231));
        CadastroAgendamento.setLayout(new java.awt.BorderLayout());

        jPanel22.setBackground(new java.awt.Color(209, 209, 209));
        jPanel22.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)
        );
        jPanel22.setPreferredSize(new java.awt.Dimension(624, 600));
        jPanel22.setLayout(new java.awt.BorderLayout());

        tblAgendamento.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Cliente", "Profissional", "Serviço", "Valor", "Data"
            }
        ));
        jScrollPane5.setViewportView(tblAgendamento);

        jPanel22.add(jScrollPane5, java.awt.BorderLayout.CENTER);

        btnCancelarAgendamentoAgenda.setBackground(new java.awt.Color(45, 103, 229));
        btnCancelarAgendamentoAgenda.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnCancelarAgendamentoAgenda.setForeground(new java.awt.Color(255, 255, 255));
        btnCancelarAgendamentoAgenda.setText("Cancelar");
        btnCancelarAgendamentoAgenda.addActionListener(this::btnCancelarAgendamentoAgendaActionPerformed);

        btnConcluirAgendamentoAgenda.setBackground(new java.awt.Color(45, 103, 229));
        btnConcluirAgendamentoAgenda.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnConcluirAgendamentoAgenda.setForeground(new java.awt.Color(255, 255, 255));
        btnConcluirAgendamentoAgenda.setText("Concluir");
        btnConcluirAgendamentoAgenda.addActionListener(this::btnConcluirAgendamentoAgendaActionPerformed);

        javax.swing.GroupLayout jPanel26Layout = new javax.swing.GroupLayout(jPanel26);
        jPanel26.setLayout(jPanel26Layout);
        jPanel26Layout.setHorizontalGroup(
            jPanel26Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel26Layout.createSequentialGroup()
                .addGap(46, 46, 46)
                .addComponent(btnCancelarAgendamentoAgenda)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 372, Short.MAX_VALUE)
                .addComponent(btnConcluirAgendamentoAgenda)
                .addGap(52, 52, 52))
        );
        jPanel26Layout.setVerticalGroup(
            jPanel26Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel26Layout.createSequentialGroup()
                .addGap(7, 7, 7)
                .addGroup(jPanel26Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnCancelarAgendamentoAgenda)
                    .addComponent(btnConcluirAgendamentoAgenda))
                .addContainerGap(7, Short.MAX_VALUE))
        );

        jPanel22.add(jPanel26, java.awt.BorderLayout.PAGE_END);

        jPanel30.setBackground(new java.awt.Color(209, 209, 209));

        jLabel20.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel20.setForeground(new java.awt.Color(51, 51, 51));
        jLabel20.setText("Pesquisa:");

        jLabel26.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel26.setForeground(new java.awt.Color(51, 51, 51));
        jLabel26.setText("Agendamentos");

        txtPesquisa.setBackground(new java.awt.Color(209, 209, 209));
        txtPesquisa.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        txtPesquisa.setForeground(new java.awt.Color(51, 51, 51));
        txtPesquisa.addCaretListener(this::txtPesquisaCaretUpdate);

        javax.swing.GroupLayout jPanel30Layout = new javax.swing.GroupLayout(jPanel30);
        jPanel30.setLayout(jPanel30Layout);
        jPanel30Layout.setHorizontalGroup(
            jPanel30Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel30Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel26, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 98, Short.MAX_VALUE)
                .addComponent(jLabel20)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtPesquisa, javax.swing.GroupLayout.PREFERRED_SIZE, 293, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(43, 43, 43))
        );
        jPanel30Layout.setVerticalGroup(
            jPanel30Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel30Layout.createSequentialGroup()
                .addGroup(jPanel30Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtPesquisa)
                    .addComponent(jLabel20)
                    .addComponent(jLabel26))
                .addContainerGap())
        );

        jPanel22.add(jPanel30, java.awt.BorderLayout.PAGE_START);

        CadastroAgendamento.add(jPanel22, java.awt.BorderLayout.CENTER);

        jPanel23.setBackground(new java.awt.Color(209, 209, 209));
        jPanel23.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)
        );
        jPanel23.setLayout(new java.awt.BorderLayout());

        lblEditavel4.setBackground(new java.awt.Color(209, 209, 209));
        lblEditavel4.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblEditavel4.setForeground(new java.awt.Color(51, 51, 51));
        lblEditavel4.setText("Cadastro Agendamentos");
        lblEditavel4.setVerticalTextPosition(javax.swing.SwingConstants.TOP);
        jPanel23.add(lblEditavel4, java.awt.BorderLayout.PAGE_START);

        jPanel24.setLayout(new java.awt.BorderLayout());

        jPanel25.setBackground(new java.awt.Color(209, 209, 209));
        jPanel25.setForeground(new java.awt.Color(51, 51, 51));

        jLabel21.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel21.setForeground(new java.awt.Color(51, 51, 51));
        jLabel21.setText("Cliente: ");

        ctnSelecionarHorario.setBackground(new java.awt.Color(45, 103, 229));
        ctnSelecionarHorario.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        ctnSelecionarHorario.setForeground(new java.awt.Color(255, 255, 255));
        ctnSelecionarHorario.setText("Selecionar Horario");
        ctnSelecionarHorario.addActionListener(this::ctnSelecionarHorarioActionPerformed);

        btnCancelarAgendamento.setBackground(new java.awt.Color(45, 103, 229));
        btnCancelarAgendamento.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnCancelarAgendamento.setForeground(new java.awt.Color(255, 255, 255));
        btnCancelarAgendamento.setText("Cancelar");
        btnCancelarAgendamento.addActionListener(this::btnCancelarAgendamentoActionPerformed);

        jLabel22.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel22.setForeground(new java.awt.Color(51, 51, 51));
        jLabel22.setText("Profissional: ");

        cbCliente.setBackground(new java.awt.Color(204, 204, 204));
        cbCliente.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        cbCliente.setForeground(new java.awt.Color(51, 51, 51));

        cbProfissional.setBackground(new java.awt.Color(204, 204, 204));
        cbProfissional.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        cbProfissional.setForeground(new java.awt.Color(51, 51, 51));

        jLabel23.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel23.setForeground(new java.awt.Color(51, 51, 51));
        jLabel23.setText("Serviço: ");

        cbServico.setBackground(new java.awt.Color(204, 204, 204));
        cbServico.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        cbServico.setForeground(new java.awt.Color(51, 51, 51));

        jLabel24.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel24.setForeground(new java.awt.Color(51, 51, 51));
        jLabel24.setText("Data: ");

        cbDia.setBackground(new java.awt.Color(204, 204, 204));
        cbDia.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        cbDia.setForeground(new java.awt.Color(51, 51, 51));

        cbMes.setBackground(new java.awt.Color(204, 204, 204));
        cbMes.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        cbMes.setForeground(new java.awt.Color(51, 51, 51));
        cbMes.addItemListener(this::cbMesItemStateChanged);

        cbAno.setBackground(new java.awt.Color(204, 204, 204));
        cbAno.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        cbAno.setForeground(new java.awt.Color(51, 51, 51));
        cbAno.addItemListener(this::cbAnoItemStateChanged);

        javax.swing.GroupLayout jPanel25Layout = new javax.swing.GroupLayout(jPanel25);
        jPanel25.setLayout(jPanel25Layout);
        jPanel25Layout.setHorizontalGroup(
            jPanel25Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel25Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel25Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel21)
                    .addComponent(jLabel23))
                .addGap(1, 1, 1)
                .addGroup(jPanel25Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel25Layout.createSequentialGroup()
                        .addComponent(btnCancelarAgendamento)
                        .addGap(141, 141, 141)
                        .addComponent(ctnSelecionarHorario))
                    .addGroup(jPanel25Layout.createSequentialGroup()
                        .addComponent(cbServico, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel24)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cbAno, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cbMes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cbDia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel25Layout.createSequentialGroup()
                        .addComponent(cbCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel22)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cbProfissional, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(113, Short.MAX_VALUE))
        );
        jPanel25Layout.setVerticalGroup(
            jPanel25Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel25Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel25Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel21)
                    .addComponent(cbCliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel22)
                    .addComponent(cbProfissional, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel25Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel23)
                    .addGroup(jPanel25Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(cbServico, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel24)
                        .addComponent(cbDia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cbMes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cbAno, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addGroup(jPanel25Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(ctnSelecionarHorario)
                    .addComponent(btnCancelarAgendamento))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel24.add(jPanel25, java.awt.BorderLayout.CENTER);

        jPanel23.add(jPanel24, java.awt.BorderLayout.CENTER);

        CadastroAgendamento.add(jPanel23, java.awt.BorderLayout.PAGE_START);

        PainelCentral.add(CadastroAgendamento, "CadastroAgendamento");

        jPanel6.add(PainelCentral, java.awt.BorderLayout.CENTER);

        getContentPane().add(jPanel6, java.awt.BorderLayout.CENTER);

        jPanel2.setBackground(new java.awt.Color(45, 103, 229));
        jPanel2.setForeground(new java.awt.Color(255, 255, 255));
        jPanel2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N

        jLabel4.setFont(new java.awt.Font("Segoe UI", 3, 32)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("TaskFlow ");

        btnMenu.setBackground(new java.awt.Color(45, 103, 229));
        btnMenu.setText("☰");
        btnMenu.addActionListener(this::btnMenuActionPerformed);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(btnMenu, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel4)
                .addContainerGap(624, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel4))
                    .addComponent(btnMenu, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(7, 7, 7))
        );

        getContentPane().add(jPanel2, java.awt.BorderLayout.NORTH);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClienteActionPerformed
        cl.show(PainelCentral, "CadastroCliente");
        try{
        preencherTabelaCliente(ClientesDAO.getClientes());
        }catch(Exception e){
            System.out.println("Tabela Vazia");
        }
    }//GEN-LAST:event_btnClienteActionPerformed

    private void btnMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMenuActionPerformed
        if (menuVisivel) {
        Menu.setPreferredSize(new Dimension(larguraFechado, Menu.getHeight()));
    } else {
        Menu.setPreferredSize(new Dimension(larguraAberto, Menu.getHeight()));
    }
    
    menuVisivel = !menuVisivel;
    Menu.revalidate();
   
    }//GEN-LAST:event_btnMenuActionPerformed

    private void btnProfissionalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProfissionalActionPerformed
        cl.show(PainelCentral, "CadastroProfissional");
        cbInicio.removeAllItems();
        cbFim.removeAllItems();
        int i;
        for(i = 00; i <= 23 ; i++){
            cbInicio.addItem(String.valueOf(i));
            cbFim.addItem(String.valueOf(i));
        }
        try{
        preencherTabelaProfissional(ProfissionaisDAO.getProfissionais());
        }catch(Exception e){
            System.out.println("Tabela Vazia");
        }
        
    }//GEN-LAST:event_btnProfissionalActionPerformed

    private void btnCancelarAgendamentoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarAgendamentoActionPerformed
        txtNomeProf.setText("");txtEmailProf.setText("");txtTelefoneProf.setText("");txtCargo.setText("");
    }//GEN-LAST:event_btnCancelarAgendamentoActionPerformed

    private void btnServicosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnServicosActionPerformed
        cl.show(PainelCentral, "CadastroServicos");
        try{
            preencherTabelaServicos(ServicosDAO.getServicos());
        }catch(Exception e){
            System.out.println("Tabela Vazia");
        }
    }//GEN-LAST:event_btnServicosActionPerformed

    private void btnAgendaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgendaActionPerformed
        cbAno.removeAllItems();
        anoAtual = java.time.Year.now().getValue();
        for (int i = anoAtual; i <= anoAtual + 2; i++) {
            cbAno.addItem(String.valueOf(i));
        }
        preencherComboBox();
        preencherTabelaAgendamento(AgendamentoDAO.getAgendamento());
        cl.show(PainelCentral, "CadastroAgendamento");
    }//GEN-LAST:event_btnAgendaActionPerformed

    private void btnDashBoardActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDashBoardActionPerformed
        cl.show(PainelCentral, "ProxHorario");
        preencherTabelaDashBoard(AgendamentoDAO.getAgendamento());
    }//GEN-LAST:event_btnDashBoardActionPerformed

    private void btnCadastrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCadastrarActionPerformed
        if(btnSalvarProfissional.isEnabled()){
            JOptionPane.showMessageDialog(null, "Você está tentando cadastrar um Profissional que iria ser editado! \nClique em Cancelar ou Salvar");
            return;
        }
        
        String nome = txtNomeProf.getText().trim(); String email = txtEmailProf.getText().trim();
        String telefone = txtTelefoneProf.getText().trim(); String cargo = txtCargo.getText().trim();
        int inicio =  Integer.parseInt(cbInicio.getSelectedItem().toString()); 
        int fim = Integer.parseInt(cbFim.getSelectedItem().toString());
        if(nome.isEmpty()||email.isEmpty()||telefone.isEmpty()||cargo.isEmpty()){
            JOptionPane.showMessageDialog(null, "Por favor digite todos os dados");
            return;
        }
        
        new ProfissionaisDAO().cadastrar(new Profissionais(nome, email, telefone, cargo, inicio, fim));
        
        JOptionPane.showMessageDialog(null, "Profissional cadastrado com sucesso!");
        txtNomeProf.setText("");txtEmailProf.setText("");txtTelefoneProf.setText("");txtCargo.setText("");
        preencherTabelaProfissional(ProfissionaisDAO.getProfissionais());
    }//GEN-LAST:event_btnCadastrarActionPerformed

    private void btnCadastrar1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCadastrar1ActionPerformed
        if(btnSalvarCliente.isEnabled()){
            JOptionPane.showMessageDialog(null, "Você está tentando cadastrar um Cliente que iria ser editado! \nClique em Cancelar ou Salvar");
            return;
        }
        
        String nome = txtNomeCliente.getText().trim(); String email = txtEmailCliente.getText().trim();
        String telefone = txtTelefoneCliente.getText().trim(); String detalhes = txtDetalhes.getText().trim();
        if(nome.isEmpty()||email.isEmpty()||telefone.isEmpty()){
            JOptionPane.showMessageDialog(null, "Apenas o campo de Detalhes é opcional");
            return;
        }
        
        new ClientesDAO().cadastrar(new Clientes(nome, email, telefone, detalhes));
        
        JOptionPane.showMessageDialog(null, "Cliente cadastrado com sucesso!");
        txtNomeCliente.setText("");txtEmailCliente.setText("");txtTelefoneCliente.setText("");txtDetalhes.setText("");
        preencherTabelaCliente(ClientesDAO.getClientes());
    }//GEN-LAST:event_btnCadastrar1ActionPerformed

    private void btnCancelar1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelar1ActionPerformed
       txtNomeCliente.setText("");txtEmailCliente.setText("");txtTelefoneCliente.setText("");txtDetalhes.setText("");
       
       if(btnSalvarCliente.isEnabled())
           btnSalvarCliente.setEnabled(false);
    }//GEN-LAST:event_btnCancelar1ActionPerformed

    private void txtNomeServicoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNomeServicoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNomeServicoActionPerformed

    private void btnCadastrar2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCadastrar2ActionPerformed
        if(btnSalvarServico.isEnabled()){
            JOptionPane.showMessageDialog(null, "Você está tentando cadastrar um Serviço que iria ser editado! \nClique em Cancelar ou Salvar");
            return;
        }
        
        String nome = txtNomeServico.getText().trim(); String detalhes = txtDetalhesServico.getText().trim();
        String preco = txtPreco.getText().trim().replace(",", "."); 
        if(nome.isEmpty()||detalhes.isEmpty()||preco.isEmpty()){
            JOptionPane.showMessageDialog(null, "Por favor digite todos os dados");
            return;
        }
        
        new ServicosDAO().cadastrar(new Servicos(nome, detalhes, Double.valueOf(preco)));
        
        JOptionPane.showMessageDialog(null, "Serviço cadastrado com sucesso!");
        txtNomeServico.setText(""); txtDetalhesServico.setText(""); txtPreco.setText("");
        preencherTabelaServicos(ServicosDAO.getServicos());
    }//GEN-LAST:event_btnCadastrar2ActionPerformed

    private void btnCancelar2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelar2ActionPerformed
        txtNomeServico.setText(""); txtDetalhesServico.setText(""); txtPreco.setText("");
        
        if(btnSalvarServico.isEnabled())
            btnSalvarServico.setEnabled(false);
    }//GEN-LAST:event_btnCancelar2ActionPerformed

    private void cbAnoItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cbAnoItemStateChanged
        cbMes.removeAllItems();
        mesInicio = 1;
        
        if(cbAno.getSelectedItem() != null){
            
            if(Integer.parseInt(String.valueOf(cbAno.getSelectedItem())) == anoAtual){
                mesInicio = LocalDate.now().getMonthValue(); 
            }
        }
        for(int i = mesInicio; i <= 12; i++){
            cbMes.addItem(formataMes(i));
        }
    }//GEN-LAST:event_cbAnoItemStateChanged

    private void cbMesItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cbMesItemStateChanged
        cbDia.removeAllItems();
        LocalDate hoje = LocalDate.now();
        
        if(cbAno.getSelectedItem() == null ||
            cbMes.getSelectedItem() == null){
            return;
        }
        
        int diaInicio = 1;
        int diasNoMes = YearMonth.of(Integer.valueOf(String.valueOf(cbAno.getSelectedItem())), formataMesInt(String.valueOf(cbMes.getSelectedItem()))).lengthOfMonth();
        
        if(hoje.getYear() == anoAtual && hoje.getMonthValue() == formataMesInt(String.valueOf(cbMes.getSelectedItem()))){
            diaInicio = hoje.getDayOfMonth();
        }
        
        for(int i = diaInicio; i <= diasNoMes; i++){
            cbDia.addItem(String.valueOf(i));
        }
    }//GEN-LAST:event_cbMesItemStateChanged

    private void ctnSelecionarHorarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ctnSelecionarHorarioActionPerformed
        Profissionais pf = (Profissionais) cbProfissional.getSelectedItem();
        Clientes cli = (Clientes) cbCliente.getSelectedItem();
        new FrameHorario(pf, cli, this).setVisible(true);
    }//GEN-LAST:event_ctnSelecionarHorarioActionPerformed

    private void btnAgendamentosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgendamentosActionPerformed
        cl.show(PainelCentral, "CadastroAgendamento");
        
        cbAno.removeAllItems();
        anoAtual = java.time.Year.now().getValue();
        for (int i = anoAtual; i <= anoAtual + 3; i++) {
            cbAno.addItem(String.valueOf(i));
        }
    }//GEN-LAST:event_btnAgendamentosActionPerformed

    private void btnCancelaAgendaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelaAgendaActionPerformed
        int linha = tblDashBoard.getSelectedRow();
        
        if(linha == -1){
            JOptionPane.showMessageDialog(null, "Para cancelar selecione um agendamento da tabela.");
            return;
        }
        
        int id = listaDash.get(linha).getId();
        
        int opcao = JOptionPane.showConfirmDialog(null, "Deseja realmente cancelar?", "Confirmação", JOptionPane.YES_NO_OPTION);
        if(opcao == JOptionPane.YES_OPTION){
            AgendamentoDAO.excluir(id);
        }
        
        preencherTabelaDashBoard(AgendamentoDAO.getAgendamento());
    }//GEN-LAST:event_btnCancelaAgendaActionPerformed

    private void btnConcluirAgendamentoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConcluirAgendamentoActionPerformed
        int linha = tblDashBoard.getSelectedRow();
        if(linha == -1){
            JOptionPane.showMessageDialog(null, "Para cancelar selecione um agendamento da tabela.");
            return;
        }
        
        int id = listaDash.get(linha).getId();
        
        AgendamentoDAO.atualizarStatus(id);
        
        preencherTabelaDashBoard(AgendamentoDAO.getAgendamento());
    }//GEN-LAST:event_btnConcluirAgendamentoActionPerformed

    private void btnCancelarAgendamentoAgendaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarAgendamentoAgendaActionPerformed
        int linha = tblAgendamento.getSelectedRow();
        
        if(linha == -1){
            JOptionPane.showMessageDialog(null, "Para cancelar selecione um agendamento da tabela.");
            return;
        }
        
        int id = Integer.parseInt(String.valueOf(tblAgendamento.getValueAt(linha, 0)));
        
        int opcao = JOptionPane.showConfirmDialog(null, "Deseja realmente cancelar?", "Confirmação", JOptionPane.YES_NO_OPTION);
        if(opcao == JOptionPane.YES_OPTION){
            AgendamentoDAO.excluir(id);
        }
        
        preencherTabelaAgendamento(AgendamentoDAO.getAgendamento());
    }//GEN-LAST:event_btnCancelarAgendamentoAgendaActionPerformed

    private void btnConcluirAgendamentoAgendaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConcluirAgendamentoAgendaActionPerformed
        int linha = tblAgendamento.getSelectedRow();
        
        if(linha == -1){
            JOptionPane.showMessageDialog(null, "Para cancelar selecione um agendamento da tabela.");
            return;
        }
        
        int id = Integer.parseInt(String.valueOf(tblAgendamento.getValueAt(linha, 0)));
        
        AgendamentoDAO.atualizarStatus(id);
        
        preencherTabelaAgendamento(AgendamentoDAO.getAgendamento());
    }//GEN-LAST:event_btnConcluirAgendamentoAgendaActionPerformed

    private void btnEditarServicosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarServicosActionPerformed
        int linha = tblServicos.getSelectedRow();
        
        if(linha == -1){
            JOptionPane.showMessageDialog(null, "Para editar selecione um serviço da tabela.");
            return;
        }
        
        List<Servicos> lista = ServicosDAO.getServicos();
        int id = lista.get(linha).getId();
        
        sr = ServicosDAO.getServicos(id);
        
        txtNomeServico.setText(sr.getNome());txtDetalhesServico.setText(sr.getDescricao());
        txtPreco.setText(String.valueOf(sr.getPreco()).replace(".", ","));
        
        btnSalvarServico.setEnabled(true);
    }//GEN-LAST:event_btnEditarServicosActionPerformed

    private void btnExcluirServicoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluirServicoActionPerformed
        if(btnSalvarServico.isEnabled()){
            JOptionPane.showMessageDialog(null, "Você está tentando excluir um Serviço que iria ser editado! \nClique em Cancelar ou Salvar");
            return;
        }
        
        int linha = tblServicos.getSelectedRow();
        
        if(linha == -1){
            JOptionPane.showMessageDialog(null, "Para excluir selecione um serviço da tabela.");
            return;
        }
        
        List<Servicos> lista = ServicosDAO.getServicos();
        int id = lista.get(linha).getId();
        
        ServicosDAO.excluir(id);
        preencherTabelaServicos(ServicosDAO.getServicos());
    }//GEN-LAST:event_btnExcluirServicoActionPerformed

    private void btnEditarClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarClienteActionPerformed
        int linha = tblClientes.getSelectedRow();
        
        if(linha == -1){
            JOptionPane.showMessageDialog(null, "Para editar selecione um cliente da tabela.");
            return;
        }
        
        List<Clientes> lista = ClientesDAO.getClientes();
        int id = lista.get(linha).getId();
        
        cli = ClientesDAO.getClientes(id);
        
        txtNomeCliente.setText(cli.getNome());txtEmailCliente.setText(cli.getEmail());
        txtTelefoneCliente.setText(cli.getTelefone());txtDetalhes.setText(cli.getDetalhes());
        
        btnSalvarCliente.setEnabled(true);
    }//GEN-LAST:event_btnEditarClienteActionPerformed

    private void btnCadastrar7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCadastrar7ActionPerformed
        if(btnSalvarCliente.isEnabled()){
            JOptionPane.showMessageDialog(null, "Você está tentando excluir um Cliente que iria ser editado! \nClique em Cancelar ou Salvar");
            return;
        }
        
        int linha = tblClientes.getSelectedRow();
        
        if(linha == -1){
            JOptionPane.showMessageDialog(null, "Para excluir selecione um cliente da tabela.");
            return;
        }
        
        List<Clientes> lista = ClientesDAO.getClientes();
        int id = lista.get(linha).getId();
        
        ClientesDAO.excluir(id);
        preencherTabelaCliente(ClientesDAO.getClientes());
    }//GEN-LAST:event_btnCadastrar7ActionPerformed

    private void btnEditarProfissionalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarProfissionalActionPerformed
        int linha = tblProfissionais.getSelectedRow();
        
        if(linha == -1){
            JOptionPane.showMessageDialog(null, "Para editar selecione um cliente da tabela.");
            return;
        }
        
        List<Profissionais> lista = ProfissionaisDAO.getProfissionais();
        int id = lista.get(linha).getId();
        
        pro = ProfissionaisDAO.getProfissionais(id);
        
        txtNomeProf.setText(pro.getNome());txtEmailProf.setText(pro.getEmail());
        txtTelefoneProf.setText(pro.getTelefone());txtCargo.setText(pro.getCargo());
        
        cbInicio.setSelectedItem(String.valueOf(pro.getInicio())); 
        cbFim.setSelectedItem(String.valueOf(pro.getFim()));
        
        btnSalvarProfissional.setEnabled(true);
    }//GEN-LAST:event_btnEditarProfissionalActionPerformed

    private void btnCadastrar9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCadastrar9ActionPerformed
        if(btnSalvarProfissional.isEnabled()){
            btnSalvarProfissional.setEnabled(false);
        }
        int linha = tblProfissionais.getSelectedRow();
        
        if(linha == -1){
            JOptionPane.showMessageDialog(null, "Para excluir selecione um cliente da tabela.");
            return;
        }
        
        List<Profissionais> lista = ProfissionaisDAO.getProfissionais();
        int id = lista.get(linha).getId();
        
        ProfissionaisDAO.excluir(id);
        
        preencherTabelaProfissional(ProfissionaisDAO.getProfissionais());
    }//GEN-LAST:event_btnCadastrar9ActionPerformed

    private void btnSalvarServicoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalvarServicoActionPerformed
        String nome = txtNomeServico.getText().trim(); String detalhes = txtDetalhesServico.getText().trim();
        String preco = txtPreco.getText().trim().replace(",", "."); 
        if(nome.isEmpty()||detalhes.isEmpty()||preco.isEmpty()){
            JOptionPane.showMessageDialog(null, "Por favor digite todos os dados");
            return;
        }
        
        sr.setNome(nome);sr.setDescricao(detalhes); sr.setPreco(Double.valueOf(preco));
        
        ServicosDAO.atualizaServicos(sr);
        
        txtNomeServico.setText(""); txtDetalhesServico.setText(""); txtPreco.setText("");
        preencherTabelaServicos(ServicosDAO.getServicos());
        
        btnSalvarServico.setEnabled(false);
    }//GEN-LAST:event_btnSalvarServicoActionPerformed

    private void btnSalvarClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalvarClienteActionPerformed
        String nome = txtNomeCliente.getText().trim(); String email = txtEmailCliente.getText().trim();
        String telefone = txtTelefoneCliente.getText().trim(); String detalhes = txtDetalhes.getText().trim();
        if(nome.isEmpty()||email.isEmpty()||telefone.isEmpty()){
            JOptionPane.showMessageDialog(null, "Apenas o campo de Detalhes é opcional");
            return;
        }
        
        cli.setNome(nome);cli.setEmail(email);cli.setTelefone(telefone);cli.setDetalhes(detalhes);
        
        ClientesDAO.atualizaClientes(cli);
        
        txtNomeCliente.setText("");txtEmailCliente.setText("");txtTelefoneCliente.setText("");txtDetalhes.setText("");
        preencherTabelaCliente(ClientesDAO.getClientes());
        
        btnSalvarCliente.setEnabled(false);
    }//GEN-LAST:event_btnSalvarClienteActionPerformed

    private void btnSalvarProfissionalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalvarProfissionalActionPerformed
        String nome = txtNomeProf.getText().trim(); String email = txtEmailProf.getText().trim();
        String telefone = txtTelefoneProf.getText().trim(); String cargo = txtCargo.getText().trim();
        int inicio =  Integer.parseInt(cbInicio.getSelectedItem().toString()); 
        int fim = Integer.parseInt(cbFim.getSelectedItem().toString());
        if(nome.isEmpty()||email.isEmpty()||telefone.isEmpty()||cargo.isEmpty()){
            JOptionPane.showMessageDialog(null, "Por favor digite todos os dados");
            return;
        }
        
        pro.setNome(nome);pro.setEmail(email);pro.setTelefone(telefone);
        pro.setCargo(cargo);pro.setInicio(inicio);pro.setFim(fim);
        
        ProfissionaisDAO.atualizaProfissionais(pro);
        
        txtNomeProf.setText("");txtEmailProf.setText("");txtTelefoneProf.setText("");
        txtCargo.setText("");cbInicio.setSelectedItem("0");cbFim.setSelectedItem("0");
        preencherTabelaProfissional(ProfissionaisDAO.getProfissionais());
        
        btnSalvarProfissional.setEnabled(false);
    }//GEN-LAST:event_btnSalvarProfissionalActionPerformed

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
        txtNomeProf.setText("");txtEmailProf.setText("");txtTelefoneProf.setText("");
        txtCargo.setText("");cbInicio.setSelectedItem("0");cbFim.setSelectedItem("0");
        
        if(btnSalvarProfissional.isEnabled())
            btnSalvarProfissional.setEnabled(false);
    }//GEN-LAST:event_btnCancelarActionPerformed

    private void txtPesquisaCaretUpdate(javax.swing.event.CaretEvent evt) {//GEN-FIRST:event_txtPesquisaCaretUpdate
        preencherTabelaAgendamento(AgendamentoDAO.pesquisaDinamica(txtPesquisa.getText()));
    }//GEN-LAST:event_txtPesquisaCaretUpdate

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

        /* Create and display the form */
        
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel CadastroAgendamento;
    private javax.swing.JPanel CadastroCliente;
    private javax.swing.JPanel CadastroProfissional;
    private javax.swing.JPanel CadastroServicos;
    private javax.swing.JPanel Menu;
    private javax.swing.JPanel PainelCentral;
    private javax.swing.JPanel ProxHorario;
    private javax.swing.JButton btnAgenda;
    private javax.swing.JButton btnAgendamentos;
    private javax.swing.JButton btnCadastrar;
    private javax.swing.JButton btnCadastrar1;
    private javax.swing.JButton btnCadastrar2;
    private javax.swing.JButton btnCadastrar7;
    private javax.swing.JButton btnCadastrar9;
    private javax.swing.JButton btnCancelaAgenda;
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnCancelar1;
    private javax.swing.JButton btnCancelar2;
    private javax.swing.JButton btnCancelarAgendamento;
    private javax.swing.JButton btnCancelarAgendamentoAgenda;
    private javax.swing.JButton btnCliente;
    private javax.swing.JButton btnConcluirAgendamento;
    private javax.swing.JButton btnConcluirAgendamentoAgenda;
    private javax.swing.JButton btnDashBoard;
    private javax.swing.JButton btnEditarCliente;
    private javax.swing.JButton btnEditarProfissional;
    private javax.swing.JButton btnEditarServicos;
    private javax.swing.JButton btnExcluirServico;
    private javax.swing.JButton btnMenu;
    private javax.swing.JButton btnProfissional;
    private javax.swing.JButton btnSalvarCliente;
    private javax.swing.JButton btnSalvarProfissional;
    private javax.swing.JButton btnSalvarServico;
    private javax.swing.JButton btnServicos;
    private javax.swing.JComboBox<String> cbAno;
    private javax.swing.JComboBox<Clientes> cbCliente;
    private javax.swing.JComboBox<String> cbDia;
    private javax.swing.JComboBox<String> cbFim;
    private javax.swing.JComboBox<String> cbInicio;
    private javax.swing.JComboBox<String> cbMes;
    private javax.swing.JComboBox<Profissionais> cbProfissional;
    private javax.swing.JComboBox<Servicos> cbServico;
    private javax.swing.JButton ctnSelecionarHorario;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JPanel jPanel14;
    private javax.swing.JPanel jPanel15;
    private javax.swing.JPanel jPanel16;
    private javax.swing.JPanel jPanel17;
    private javax.swing.JPanel jPanel18;
    private javax.swing.JPanel jPanel19;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel20;
    private javax.swing.JPanel jPanel21;
    private javax.swing.JPanel jPanel22;
    private javax.swing.JPanel jPanel23;
    private javax.swing.JPanel jPanel24;
    private javax.swing.JPanel jPanel25;
    private javax.swing.JPanel jPanel26;
    private javax.swing.JPanel jPanel27;
    private javax.swing.JPanel jPanel28;
    private javax.swing.JPanel jPanel29;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel30;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JLabel lblAgendados;
    private javax.swing.JLabel lblConcluidos;
    private javax.swing.JLabel lblEditavel;
    private javax.swing.JLabel lblEditavel1;
    private javax.swing.JLabel lblEditavel2;
    private javax.swing.JLabel lblEditavel3;
    private javax.swing.JLabel lblEditavel4;
    private javax.swing.JLabel lblPendentes;
    private javax.swing.JTable tblAgendamento;
    private javax.swing.JTable tblClientes;
    private javax.swing.JTable tblDashBoard;
    private javax.swing.JTable tblProfissionais;
    private javax.swing.JTable tblServicos;
    private javax.swing.JTextField txtCargo;
    private javax.swing.JTextField txtDetalhes;
    private javax.swing.JTextField txtDetalhesServico;
    private javax.swing.JTextField txtEmailCliente;
    private javax.swing.JTextField txtEmailProf;
    private javax.swing.JTextField txtNomeCliente;
    private javax.swing.JTextField txtNomeProf;
    private javax.swing.JTextField txtNomeServico;
    private javax.swing.JTextField txtPesquisa;
    private javax.swing.JFormattedTextField txtPreco;
    private javax.swing.JFormattedTextField txtTelefoneCliente;
    private javax.swing.JFormattedTextField txtTelefoneProf;
    // End of variables declaration//GEN-END:variables
}
