import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.ArrayList;

public class FormConsulta extends Frame implements ActionListener {

    TextField tfBuscaNome = new TextField(25);

    TextField tfNome = new TextField(25);
    TextField tfSalario = new TextField(25);
    TextField tfCargo = new TextField(25);

    Button btnPesquisar = new Button("Pesquisar");
    Button btnAnterior = new Button("Anterior");
    Button btnProximo = new Button("Proximo");

    Connection conn;
    PreparedStatement pst;
    ResultSet rs;

    ArrayList<String[]> lista = new ArrayList<>();
    int pos = 0;

    public FormConsulta() {

        try {
            Class.forName("org.sqlite.JDBC");
            conn = DriverManager.getConnection("jdbc:sqlite:aulajava.db");
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        setTitle("TRABALHO PRATICO 04");
        setSize(500, 260);
        setLocation(300, 200);
        setBackground(new Color(230, 230, 230)); 
        addWindowListener(new FechaJanela());
        setLayout(new BorderLayout(10, 10));

        Font fontNegrito = new Font("Dialog", Font.BOLD, 12);

        Panel painelSuperior = new Panel(new BorderLayout());
        painelSuperior.setBackground(getBackground());

        Panel painelBusca = new Panel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        Label lblBuscaNome = new Label("Nome:");
        lblBuscaNome.setFont(fontNegrito);

        painelBusca.add(lblBuscaNome);
        painelBusca.add(tfBuscaNome);

        Panel painelBotaoPesquisa = new Panel(new FlowLayout(FlowLayout.CENTER));
        painelBotaoPesquisa.add(btnPesquisar);

        painelSuperior.add(painelBusca, BorderLayout.NORTH);
        painelSuperior.add(painelBotaoPesquisa, BorderLayout.CENTER);

        Panel painelCentral = new Panel();
        painelCentral.setBackground(getBackground());
        painelCentral.setLayout(new GridLayout(3, 2, 10, 10));

        Label lblNome = new Label("Nome:");
        Label lblSalario = new Label("Salário:");
        Label lblCargo = new Label("Cargo:");

        lblNome.setFont(fontNegrito);
        lblSalario.setFont(fontNegrito);
        lblCargo.setFont(fontNegrito);

        tfNome.setEditable(false);
        tfSalario.setEditable(false);
        tfCargo.setEditable(false);

        painelCentral.add(lblNome);     painelCentral.add(tfNome);
        painelCentral.add(lblSalario);  painelCentral.add(tfSalario);
        painelCentral.add(lblCargo);    painelCentral.add(tfCargo);

        Panel painelInferior = new Panel(new GridLayout(1, 2));
        painelInferior.setBackground(Color.lightGray);

        painelInferior.add(btnAnterior);
        painelInferior.add(btnProximo);

        add(painelSuperior, BorderLayout.NORTH);
        add(painelCentral, BorderLayout.CENTER);
        add(painelInferior, BorderLayout.SOUTH);

        btnPesquisar.addActionListener(this);
        btnAnterior.addActionListener(this);
        btnProximo.addActionListener(this);


        btnAnterior.setEnabled(false);
        btnProximo.setEnabled(false);
    }

    private void mostrar(int i) {
        tfNome.setText(lista.get(i)[0]);
        tfSalario.setText(lista.get(i)[1]);
        tfCargo.setText(lista.get(i)[2]);
    }

    private void atualizarBotoes() {
        btnAnterior.setEnabled(pos > 0);
        btnProximo.setEnabled(pos < lista.size() - 1);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == btnPesquisar) {
    try {
        lista.clear();

        String nome = tfBuscaNome.getText().trim();

        pst = conn.prepareStatement(
            "SELECT nome_func, sal_func, ds_cargo " +
            "FROM tbfuncs f JOIN tbcargos c ON f.cod_cargo = c.cod_cargo"
        );
        rs = pst.executeQuery();

        while (rs.next()) {
            lista.add(new String[]{
                rs.getString("nome_func"),
                String.valueOf(rs.getDouble("sal_func")),
                rs.getString("ds_cargo")
            });
        }

        if (!nome.isEmpty()) {
            int indiceEncontrado = -1;

            for (int i = 0; i < lista.size(); i++) {
                if (lista.get(i)[0].toLowerCase().contains(nome.toLowerCase())) {
                    indiceEncontrado = i;
                    break;
                }
            }

            if (indiceEncontrado >= 0) {
                pos = indiceEncontrado; 
            } else {
                pos = 0; 
            }

        } else {

            pos = 0;
        }

        if (lista.size() > 0) {
            mostrar(pos);
        }

        atualizarBotoes();

    } catch (Exception ex) {
        ex.printStackTrace();
    }
}

        if (e.getSource() == btnAnterior) {
            if (pos > 0) {
                pos--;
                mostrar(pos);
            }
            atualizarBotoes();
        }

        if (e.getSource() == btnProximo) {
            if (pos < lista.size() - 1) {
                pos++;
                mostrar(pos);
            }
            atualizarBotoes();
        }
    }
}
