package veterinaria.model;

public class Cuidado {

    private int idCuidado;
    private int idEspecie;
    private TipoCuidado tipo;
    private String descripcion;

    /** Campo de apoyo para mostrar el nombre de la especie en la tabla (no se guarda). */
    private String especieNombre;

    public Cuidado() {
    }

    public Cuidado(int idEspecie, TipoCuidado tipo, String descripcion) {
        this.idEspecie = idEspecie;
        this.tipo = tipo;
        this.descripcion = descripcion;
    }

    public Cuidado(int idCuidado, int idEspecie, TipoCuidado tipo, String descripcion) {
        this.idCuidado = idCuidado;
        this.idEspecie = idEspecie;
        this.tipo = tipo;
        this.descripcion = descripcion;
    }

    public int getIdCuidado() {
        return idCuidado;
    }

    public void setIdCuidado(int idCuidado) {
        this.idCuidado = idCuidado;
    }

    public int getIdEspecie() {
        return idEspecie;
    }

    public void setIdEspecie(int idEspecie) {
        this.idEspecie = idEspecie;
    }

    public TipoCuidado getTipo() {
        return tipo;
    }

    public void setTipo(TipoCuidado tipo) {
        this.tipo = tipo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getEspecieNombre() {
        return especieNombre;
    }

    public void setEspecieNombre(String especieNombre) {
        this.especieNombre = especieNombre;
    }

    @Override
    public String toString() {
        return tipo + ": " + descripcion;
    }
}
