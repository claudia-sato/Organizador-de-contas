import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.JFrame;
import javax.swing.JTextField;
import javax.swing.JPanel;

public class Tabela extends JFrame{
	
Contas c1 = new Contas();
	
JPanel tela1 = new JPanel();

GridLayout grid = new GridLayout(5,2);
JTextField cnt = new JTextField(" Conta ");
JTextField id = new JTextField(" Id ");
JTextField vlr = new JTextField(" Valor ");
JTextField vld = new JTextField(" Validade ");
JTextField pg = new JTextField(" Pago ");
JTextField dt = new JTextField(" Data Paga ");
JTextField luz = new JTextField(" Luz ");

JTextField nVlr = new JTextField();
JTextField nVld = new JTextField();
JTextField nPg = new JTextField();
JTextField nDt = new JTextField();


	
	public Tabela(){
		
		this.setBounds(650, 100, 600, 400);
		this.add(tela1);

		this.setTitle("Tabela");
		tela1.setLayout(grid);
		
		tela1.add(cnt);
		tela1.add(luz);
		tela1.add(vlr);
		tela1.add(nVlr);
		tela1.add(vld);
		tela1.add(nVld);		
		tela1.add(pg);
		tela1.add(nPg);		
		tela1.add(dt);
		tela1.add(nDt);		


	}
	
	public void displayInfo(BD tela, Tabela tb) {
		
		try {
		ControleBD cbd = new ControleBD();
		
		int id = Integer.parseInt(tela.tfid.getText());
		Contas c1 = new Contas();
		c1.setId(id);
		c1 = cbd.select(c1);
		
		} catch (NumberFormatException e) {
			System.out.println("ID invalido");
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		class Infos {
			
			String pg = tela.tfpago.getText();
			
			public String S_N() {
				
				if ("True".equalsIgnoreCase(pg)) {
					return "Sim";
				} return "Não";
			}
		
		}
		
		
		Infos i = new Infos();
		
		String valor = tela.tfvalor.getText();
		String validade = tela.tfvalidade.getText();
		String pago = tela.tfpago.getText();
		String data = tela.tfdt_pg.getText();
		
		tb.nVlr.setText(" R$ "+valor+" ");
		tb.nVld.setText(" "+validade+" ");
		tb.nPg.setText(" "+pago+" ");
		tb.nDt.setText(" "+data+" ");
		
		
	}
	
	
	

	

}
