import java.awt.*;
import java.awt.event.*;

public class FormConsulta extends Frame implements ActionListener {

    TextField tfBuscaNome = new TextField(25);


    TextField tfNome = new TextField(25);
    TextField tfSalario = new TextField(25);
    TextField tfCargo = new TextField(25);


    Button btnPesquisar = new Button("Pesquisar");
    Button btnAnterior = new Button("Anterior");
    Button btnProximo = new Button("Proximo");

    public FormConsulta() {

        setTitle("TRABALHO PRATICO 04");
        setSize(500, 260);
        setLocation(300, 200);
        setBackground(new Color(230, 230, 230)); 
        addWindowListener(new FechaJanela());
        setLayout(new BorderLayout(10, 10));

        Font fontNegrito = new Font("Dialog", Font.BOLD, 12);


        Panel painelSuperior = new Panel(new BorderLayout());
        painelSuperior.setBackground(getBackground());

        Panel painelBusca = new Panel(new FlowLayout(FlowLayout.LEFT, 10, 10));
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
        Label lblSalario = new Label("Salario:");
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
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == btnPesquisar) {
            System.out.println("Pesquisar clicado");
        }
        if (e.getSource() == btnAnterior) {
            System.out.println("Anterior clicado");
        }
        if (e.getSource() == btnProximo) {
            System.out.println("Proximo clicado");
        }
    }
}
