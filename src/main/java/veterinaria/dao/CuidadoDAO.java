package veterinaria.dao;

import veterinaria.model.Cuidado;

import java.sql.SQLException;
import java.util.List;

public interface CuidadoDAO {

    void insertar(Cuidado cuidado) throws SQLException;

    Cuidado buscarPorId(int id) throws SQLException;

    List<Cuidado> listar() throws SQLException;

    List<Cuidado> listarPorEspecie(int idEspecie) throws SQLException;

    boolean actualizar(Cuidado cuidado) throws SQLException;

    boolean eliminar(int id) throws SQLException;
}
