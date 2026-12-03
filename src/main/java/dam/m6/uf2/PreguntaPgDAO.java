package dam.m6.uf2;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class PreguntaPgDAO implements DAO<Pregunta> {
    private Connection conn;

    public PreguntaPgDAO(Connection conn) {
        this.conn = conn;
    }

    @Override
    public void add(Pregunta item) {
        if (conn == null)
            return;

        String sql = "INSERT INTO preguntes (pregunta, op1, op2, op3, op4, resposta) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";

        try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, item.getPregunta());
            ps.setString(2, item.getOp1());
            ps.setString(3, item.getOp2());
            ps.setString(4, item.getOp3());
            ps.setString(5, item.getOp4());
            ps.setInt(6, item.getResposta());

            ps.executeUpdate();

            // Recuperem l'id autogenerat per la BD
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    item.setId(keys.getInt("id"));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al afegir la pregunta: " + e.getMessage());
        }
    }

    @Override
    public List<Pregunta> getAll() {
        List<Pregunta> preguntes = new ArrayList<>();

        if (conn == null)
            return preguntes;

        String sql = "SELECT id, pregunta, op1, op2, op3, op4, resposta FROM preguntes";

        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                System.out.println("Pregunta trobada: " + rs.getString("pregunta"));
                Pregunta p = new Pregunta(
                        rs.getInt("id"),
                        rs.getString("pregunta"),
                        rs.getString("op1"),
                        rs.getString("op2"),
                        rs.getString("op3"),
                        rs.getString("op4"),
                        rs.getInt("resposta"));
                preguntes.add(p);
            }

        } catch (SQLException e) {
            System.err.println("Error al buscar preguntes: " + e.getMessage());
        }

        return preguntes;
    }

    public boolean preguntaExists(String enunciat) {
        if (conn == null)
            return false;

        String sql = "SELECT 1 FROM preguntes WHERE pregunta = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, enunciat);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            System.err.println("Error al comprovar la pregunta: " + e.getMessage());
        }
        return false;
    }

}
