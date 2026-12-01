package veterinaria.dao;

import veterinaria.factory.ConnectionFactory;
import veterinaria.model.Cuidado;
import veterinaria.model.TipoCuidado;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class CuidadoDAOImpl implements CuidadoDAO {

    private static final String SELECT =
            "SELECT c.id_cuidado, c.id_especie, c.tipo, c.descripcion, e.nombre AS especie_nombre "
                    + "FROM cuidado c "
                    + "JOIN especie e ON e.id_especie = c.id_especie";

    private Cuidado mapear(ResultSet rs) throws SQLException {
        Cuidado cuidado = new Cuidado(
                rs.getInt("id_cuidado"),
                rs.getInt("id_especie"),
                TipoCuidado.valueOf(rs.getString("tipo")),
                rs.getString("descripcion"));
        cuidado.setEspecieNombre(rs.getString("especie_nombre"));
        return cuidado;
    }

    @Override
    public void insertar(Cuidado cuidado) throws SQLException {
        String sql = "INSERT INTO cuidado (id_especie, tipo, descripcion) VALUES (?, ?, ?)";
        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, cuidado.getIdEspecie());
            ps.setString(2, cuidado.getTipo().name());
            ps.setString(3, cuidado.getDescripcion());
            ps.executeUpdate();
            try (ResultSet claves = ps.getGeneratedKeys()) {
                if (claves.next()) {
                    cuidado.setIdCuidado(claves.getInt(1));
                }
            }
        }
    }

    @Override
    public Cuidado buscarPorId(int id) throws SQLException {
        String sql = SELECT + " WHERE c.id_cuidado = ?";
        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        }
    }

    @Override
    public List<Cuidado> listar() throws SQLException {
        List<Cuidado> lista = new ArrayList<>();
        String sql = SELECT + " ORDER BY e.nombre, c.tipo";
        try (Connection con = ConnectionFactory.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(mapear(rs));
            }
        }
        return lista;
    }

    @Override
    public List<Cuidado> listarPorEspecie(int idEspecie) throws SQLException {
        List<Cuidado> lista = new ArrayList<>();
        String sql = SELECT + " WHERE c.id_especie = ? ORDER BY c.tipo";
        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idEspecie);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapear(rs));
                }
            }
        }
        return lista;
    }

    @Override
    public boolean actualizar(Cuidado cuidado) throws SQLException {
        String sql = "UPDATE cuidado SET id_especie = ?, tipo = ?, descripcion = ? WHERE id_cuidado = ?";
        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, cuidado.getIdEspecie());
            ps.setString(2, cuidado.getTipo().name());
            ps.setString(3, cuidado.getDescripcion());
            ps.setInt(4, cuidado.getIdCuidado());
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean eliminar(int id) throws SQLException {
        String sql = "DELETE FROM cuidado WHERE id_cuidado = ?";
        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}
