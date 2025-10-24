import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.TextArea;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class BD extends JFrame implements ActionListener {
	// painel principal
	GridLayout painel_principal = new GridLayout(2, 1);

	// tela_1
	JPanel tela_1 = new JPanel();

	// leste
	JLabel id = new JLabel("ID");
	JLabel valor = new JLabel("Valor");
	JLabel validade = new JLabel("validade");
	JLabel pago = new JLabel("Pago");
	JLabel dt_pg = new JLabel("Data Paga");

	// central

	JTextField tfid = new JTextField();
	JTextField tfvalor = new JTextField();
	JTextField tfvalidade = new JTextField();
	JTextField tfpago = new JTextField();
	JTextField tfdt_pg = new JTextField();

	// sul

	JButton sel = new JButton("Select");
	JButton ins = new JButton("Insert");
	JButton upd = new JButton("Update");
	JButton del = new JButton("Delete");
	JButton tab = new JButton("Tabela");

	// tela_2
	JPanel tela_2 = new JPanel();

	// norte
	JPanel norte_tela_2 = new JPanel();
	JLabel log_eventos = new JLabel("Log De Eventos");

	// center
	JPanel centro_tela_2 = new JPanel();
	TextArea log = new TextArea();

	// sul
	JPanel sul_tela_2 = new JPanel();
	GridLayout cancel = new GridLayout(1, 2);
	JPanel vazio = new JPanel();
	GridLayout cancel_end = new GridLayout(1, 2);
	JButton cancelar = new JButton("Cancel");

	public BD(){
		this.setDefaultCloseOperation(EXIT_ON_CLOSE);
		this.setLayout(painel_principal);
		this.setBounds(100, 100, 470, 470);
		this.add(tela_1);
		this.add(tela_2);

		tela_1.setLayout(null);

		tela_1.add(id);
		tela_1.add(valor);
		tela_1.add(validade);
		tela_1.add(pago);
		tela_1.add(dt_pg);

		id.setBounds(10,10,25,25);
		valor.setBounds(10,40,60,25);
		validade.setBounds(10,70,70,25);
		pago.setBounds(10,100,70,25);
		dt_pg.setBounds(10,130,80,25);


		tela_1.add(tfid);
		tela_1.add(tfvalor);
		tela_1.add(tfvalidade);
		tela_1.add(tfpago);
		tela_1.add(tfdt_pg);
		
		tfid.setBounds(90,10,350,25);
		tfvalor.setBounds(90,40,350,25);
		tfvalidade.setBounds(90,70,350,25);
		tfpago.setBounds(90,100,350,25);
		tfdt_pg.setBounds(90,130,350,25);
		
		tela_1.add(sel);
		tela_1.add(ins);
		tela_1.add(upd);
		tela_1.add(del);
		
		sel.setBounds(10,160,100,25);
		ins.setBounds(120,160,100,25);
		upd.setBounds(230,160,100,25);
		del.setBounds(340,160,100,25);

		tela_1.add(log_eventos);
		
		log_eventos.setBounds(10,190,100,25);
		
		tela_2.setLayout(new BorderLayout());

		tela_2.add(norte_tela_2, BorderLayout.NORTH);
		norte_tela_2.setLayout(new GridLayout(1, 1));
		

		tela_2.add(centro_tela_2);
		centro_tela_2.setLayout(new GridLayout(1, 1));

		centro_tela_2.add(log);

		tela_2.add(sul_tela_2, BorderLayout.SOUTH);
		sul_tela_2.setLayout(cancel);
		sul_tela_2.add(new JLabel());

		sul_tela_2.add(cancelar);
		sul_tela_2.add(vazio);
		vazio.setLayout(cancel_end);
		vazio.add(new JLabel());
		vazio.add(tab);
		vazio.add(cancelar);
		

		//ACIONANDO OS BOTOES
		cancelar.addActionListener(this);
		sel.addActionListener(this);
		del.addActionListener(this);
		ins.addActionListener(this);
		upd.addActionListener(this);
		tab.addActionListener(this);
		
		this.setVisible(true);
	}

	public static void main(String[] args) {
		new BD();
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		
		ControleTela ct = new ControleTela();
		Tabela tb = new Tabela();
		
		Object obj = e.getSource();
		if (obj.equals(cancelar)) {
			System.exit(0);
		} else if (obj.equals(sel)) {
			//rodar m�todo select da Classe ControleTela
			ct.select(this);
		} else if (obj.equals(del)) {
			//rodar metodo delete da Classe ControleTela
			ct.delete(this);
		} else if (obj.equals(ins)) {
			ct.insert(this);
		} else if (obj.equals(upd)) {
			ct.update(this);
		} else if (obj.equals(tab)) {
			tb.setVisible(true);
			tb.displayInfo(this, tb);
		}

	}

}