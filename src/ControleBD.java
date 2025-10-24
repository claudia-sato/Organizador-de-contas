import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ControleBD {
	
	Connection cg = null;
	
	public Contas select(Contas c) {
		
		long id = c.getId();
		
		String query = "SELECT * FROM luz WHERE id = "+id+";";
		this.pegaConexao();
		ResultSet rs = this.pegaResultSet(query);
		
		try {
			rs.next();
			c.setVlr(rs.getDouble("valor"));
			c.setVld(rs.getString("validade"));
			c.setPg(rs.getBoolean("pago"));
			c.setDt(rs.getString("dt_paga"));
		}catch (SQLException e) {
			e.printStackTrace();
		}
		return c;
		
	}

	
	public void pegaConexao() {

		String driver = "com.mysql.cj.jdbc.Driver";
		String url = "jdbc:mysql://localhost:3306/contas";
		url += "?useTimezone=true&serverTimezone=UTC";

		String login = "root";
		String senha = "root";
		// ......................................................
		try {
			Class.forName(driver);
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		cg = null;
		try {
			cg = DriverManager.getConnection(url, login, senha);
			//System.out.println("Conexão Ralizada");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			System.out.println("Erro de Conexão");
			e.printStackTrace();
		}

	}

	public ResultSet pegaResultSet(String query) {

		ResultSet rs = null;
		PreparedStatement stmt = null;
		try {
			stmt = cg.prepareStatement(query);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try {
			rs = stmt.executeQuery();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return rs;

	}

	public void alteraBD(String query) {

		PreparedStatement stmt = null;
		try {
			stmt = cg.prepareStatement(query);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try {
			stmt.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
}
