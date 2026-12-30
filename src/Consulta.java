import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 * Prepares SQL queries with their values sent separately, as "?" parameters.
 *
 * Never build a query by joining values into the text: a name with an
 * apostrophe ("truita d'espinacs") would end the string early and break it.
 */
public class Consulta {

	public static PreparedStatement preparar(Connection conn, String query, Object... valores) throws SQLException {
		PreparedStatement st = conn.prepareStatement(query);
		for (int i = 0; i < valores.length; i++) {
			st.setObject(i + 1, valores[i]);
		}
		return st;
	}
}
