package veterinaria.view;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TableView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import veterinaria.model.CategoriaEspecie;
import veterinaria.model.Cuidado;
import veterinaria.model.Especie;
import veterinaria.model.Zona;
import veterinaria.view.componentes.Ui;

/**
 * Pestana de solo lectura con las tablas de catalogo: zonas, categorias,
 * especies y cuidados.
 */
public class CatalogoView {

    private final BorderPane root = new BorderPane();
    private final TabPane tabs = new TabPane();
    private final Button btnRecargar = new Button("Recargar catálogo");

    private final TableView<Zona> tablaZonas = new TableView<>();
    private final TableView<CategoriaEspecie> tablaCategorias = new TableView<>();
    private final TableView<Especie> tablaEspecies = new TableView<>();
    private final TableView<Cuidado> tablaCuidados = new TableView<>();

    private final ObservableList<Zona> zonas = FXCollections.observableArrayList();
    private final ObservableList<CategoriaEspecie> categorias = FXCollections.observableArrayList();
    private final ObservableList<Especie> especies = FXCollections.observableArrayList();
    private final ObservableList<Cuidado> cuidados = FXCollections.observableArrayList();

    public CatalogoView() {
        configurarZonas();
        configurarCategorias();
        configurarEspecies();
        configurarCuidados();

        tabs.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);
        tabs.getTabs().addAll(
                new Tab("Zonas", conTabla(tablaZonas)),
                new Tab("Categorías", conTabla(tablaCategorias)),
                new Tab("Especies", conTabla(tablaEspecies)),
                new Tab("Cuidados", conTabla(tablaCuidados)));

        btnRecargar.getStyleClass().add("button-secundario");
        HBox barra = new HBox(12, new Label("Catálogo de la base de datos veterinaria"), btnRecargar);
        barra.setAlignment(Pos.CENTER_LEFT);
        barra.setPadding(new Insets(8));

        root.setTop(barra);
        root.setCenter(tabs);
    }

    private Node conTabla(TableView<?> tabla) {
        VBox caja = new VBox(tabla);
        VBox.setVgrow(tabla, Priority.ALWAYS);
        caja.setPadding(new Insets(8));
        return caja;
    }

    private void configurarZonas() {
        tablaZonas.setItems(zonas);
        tablaZonas.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
        tablaZonas.setPlaceholder(new Label("Sin zonas"));
        tablaZonas.getColumns().addAll(
                Ui.<Zona>columna("ID", "idZona", 60),
                Ui.<Zona>columna("Nombre", "nombre", 200),
                Ui.<Zona>columna("Ciudad", "ciudad", 200),
                Ui.<Zona>columna("Estado", "estado", 200));
    }

    private void configurarCategorias() {
        tablaCategorias.setItems(categorias);
        tablaCategorias.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
        tablaCategorias.setPlaceholder(new Label("Sin categorías"));
        tablaCategorias.getColumns().addAll(
                Ui.<CategoriaEspecie>columna("ID", "idCategoria", 60),
                Ui.<CategoriaEspecie>columna("Nombre", "nombre", 300),
                Ui.<CategoriaEspecie>columna("Tipo", "tipo", 160));
    }

    private void configurarEspecies() {
        tablaEspecies.setItems(especies);
        tablaEspecies.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
        tablaEspecies.setPlaceholder(new Label("Sin especies"));
        tablaEspecies.getColumns().addAll(
                Ui.<Especie>columna("ID", "idEspecie", 55),
                Ui.<Especie>columna("Nombre", "nombre", 170),
                Ui.<Especie>columna("Categoría", "categoriaNombre", 150),
                Ui.<Especie>columna("Nombre científico", "nombreCientifico", 220),
                Ui.<Especie>columna("Esperanza de vida", "esperanzaVida", 130),
                Ui.<Especie>columna("Descripción", "descripcion", 350));
    }

    private void configurarCuidados() {
        tablaCuidados.setItems(cuidados);
        tablaCuidados.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
        tablaCuidados.setPlaceholder(new Label("Sin cuidados"));
        tablaCuidados.getColumns().addAll(
                Ui.<Cuidado>columna("ID", "idCuidado", 55),
                Ui.<Cuidado>columna("Especie", "especieNombre", 140),
                Ui.<Cuidado>columna("Tipo", "tipo", 120),
                Ui.<Cuidado>columna("Descripción", "descripcion", 550));
    }

    public BorderPane getRoot() {
        return root;
    }

    public Button getBtnRecargar() {
        return btnRecargar;
    }

    public ObservableList<Zona> getZonas() {
        return zonas;
    }

    public ObservableList<CategoriaEspecie> getCategorias() {
        return categorias;
    }

    public ObservableList<Especie> getEspecies() {
        return especies;
    }

    public ObservableList<Cuidado> getCuidados() {
        return cuidados;
    }
}
