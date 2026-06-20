
package proyectopoo.controladores;

import proyectopoo.modelos.Conexion;
import proyectopoo.modelos.Usuario;
import java.sql.Connection;
import java.sql.CallableStatement;
import java.sql.SQLException;
import java.sql.ResultSet;

public class LoginController {
    
   public static Usuario autenticar(String usuario, String password) throws SQLException {
    String call = "CALL Credenciales(?, ?)";
    try (Connection con = Conexion.conectar();
         CallableStatement stmt = con.prepareCall(call)) {

        stmt.setString(1, usuario);
        stmt.setString(2, password);

        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {
            Usuario u = new Usuario();
            u.setNombreUsuario(usuario);
            u.setNivel(rs.getInt("nivel"));
            return u;
        }
    }
    return null; // no válido
}
}
