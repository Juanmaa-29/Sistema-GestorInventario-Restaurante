    package proyectopoo.modelos;

    import java.sql.SQLException;
    import java.sql.CallableStatement;
    import java.sql.ResultSetMetaData;
    import java.sql.Connection;
    import java.sql.ResultSet;
    import java.util.ArrayList;
    import java.util.List;

    public class ModificarDAO {


        public ModificarDAO(){

        }

       public List<String> LlenarCBox(String tipoTabla) {
        List<String> campos = new ArrayList<>();
        String query = "{CALL ColumnasModificar(?)}";

        try (Connection conn = Conexion.conectar();
             CallableStatement cs = conn.prepareCall(query)) {

            cs.setString(1, tipoTabla);
            ResultSet rs = cs.executeQuery();

            ResultSetMetaData metaData = rs.getMetaData();
            int columnCount = metaData.getColumnCount();

            for (int i = 1; i <= columnCount; i++) {
                campos.add(metaData.getColumnLabel(i));
            }

            rs.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return campos;  
        }

        public String obtenerValorActual(String tipo, int id, String campo) {
            String valor = "";
            String query = "{CALL ValorCampo(?, ?, ?)}";

            try (Connection conn = Conexion.conectar();
                 CallableStatement cs = conn.prepareCall(query)) {

                cs.setString(1, tipo);
                cs.setInt(2, id);
                cs.setString(3, campo);

                ResultSet rs = cs.executeQuery();
                if (rs.next()) {
                    valor = rs.getString(1);
                }

            } catch (SQLException e) {
                e.printStackTrace();
            }

            return valor;
        }

        public boolean modificarCampoConSP(int id, String tabla, String campo, String nuevoValor) {
            String call = "{CALL ModificarCampo(?, ?, ?, ?)}";
            try (Connection conn = Conexion.conectar();
                CallableStatement stmt = conn.prepareCall(call)) {

                stmt.setInt(1, id);
                stmt.setString(2, campo);
                stmt.setString(3, nuevoValor);
                stmt.setString(4, tabla);

                stmt.execute();     
                return true;
            } catch (SQLException e) {
                System.out.println(e);
                return false;
            } 
        }

    }
