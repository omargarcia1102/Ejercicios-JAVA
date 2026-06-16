package whiles;

public class ejercicio3 {
    private int papelDisponible;
    private int paginasImprimir;

    public ejercicio3(int papelDisponible, int paginasImprimir) {
        this.papelDisponible = papelDisponible;
        this.paginasImprimir = paginasImprimir;
    }

    public int getPapelDisponible() {
        return papelDisponible;
    }

    public void setPapelDisponible(int papelDisponible) {
        this.papelDisponible = papelDisponible;
    }

    public int getPaginasImprimir() {
        return paginasImprimir;
    }

    public void setPaginasImprimir(int paginasImprimir) {
        this.paginasImprimir = paginasImprimir;
    }


    public String imprimir() {
        if (paginasImprimir > papelDisponible) {
            return "Papel insuficiente";
        } else {
            papelDisponible -= paginasImprimir;
            return "Imprimiendo " + paginasImprimir + " paginas. Papel restante: " + papelDisponible;
        }
    }
}