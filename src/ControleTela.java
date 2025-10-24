
public class ControleTela {

	public void select (BD tela) {
		
		Contas c = new Contas();
		
		int id = Integer.parseInt(tela.tfid.getText());
		c.setId(id);
		
		ControleBD cbd = new ControleBD();
		c = cbd.select(c);
		
		String valor = Double.toString(c.getVlr());
		String validade = c.getVld() !=null ? c.getVld() : "Nulo";
		String pago = c.isPg() ? "Sim" : "Não";
		String dt_pago = c.getDt() !=null ? c.getDt() : "Nulo";
		
		tela.tfvalor.setText(valor);
		tela.tfvalidade.setText(validade);
		tela.tfpago.setText(pago);
		tela.tfdt_pg.setText(dt_pago);
		
		String query = "SELECT * FROM luz WHERE id = "+id+";";
		tela.log.setText(tela.log.getText()+query+"\n");
	}
	
	public void insert (BD tela) {
		
	}
	
	public void update (BD tela) {
		
	}
	
	public void delete (BD tela) {
		
	}
}
