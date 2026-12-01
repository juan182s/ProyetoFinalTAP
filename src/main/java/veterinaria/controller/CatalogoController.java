package veterinaria.controller;

import veterinaria.dao.CategoriaEspecieDAO;
import veterinaria.dao.CategoriaEspecieDAOImpl;
import veterinaria.dao.CuidadoDAO;
import veterinaria.dao.CuidadoDAOImpl;
import veterinaria.dao.EspecieDAO;
import veterinaria.dao.EspecieDAOImpl;
import veterinaria.dao.ZonaDAO;
import veterinaria.dao.ZonaDAOImpl;
import veterinaria.view.CatalogoView;
import veterinaria.view.componentes.Alertas;

import java.sql.SQLException;
import java.util.function.Consumer;

public class CatalogoController {

    private final CatalogoView view;
    private final ZonaDAO zonaDAO = new ZonaDAOImpl();
    private final CategoriaEspecieDAO categoriaDAO = new CategoriaEspecieDAOImpl();
    private final EspecieDAO especieDAO = new EspecieDAOImpl();
    private final CuidadoDAO cuidadoDAO = new CuidadoDAOImpl();
    private final Consumer<String> estado;

    public CatalogoController(CatalogoView view, Consumer<String> estado) {
        this.view = view;
        this.estado = estado;
        view.getBtnRecargar().setOnAction(evento -> cargar());
    }

    public void cargar() {
        try {
            view.getZonas().setAll(zonaDAO.listar());
            view.getCategorias().setAll(categoriaDAO.listar());
            view.getEspecies().setAll(especieDAO.listar());
            view.getCuidados().setAll(cuidadoDAO.listar());
            estado.accept("Catálogo cargado: " + view.getZonas().size() + " zonas, "
                    + view.getCategorias().size() + " categorías, "
                    + view.getEspecies().size() + " especies y "
                    + view.getCuidados().size() + " cuidados.");
        } catch (SQLException e) {
            Alertas.error("No se pudo cargar el catálogo.\n" + e.getMessage());
        }
    }
}
