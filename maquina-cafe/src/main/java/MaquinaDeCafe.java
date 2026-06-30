public class MaquinaDeCafe {

    private Cafetera cafe;
    public Vaso vasosPequeno;
    public Vaso vasosMediano;
    public Vaso vasosGrande;
    private Azucarero azucar;

    public MaquinaDeCafe() {
    }

    // ── Setters / Getters ──────────────────────────────────────────────

    public void setCafetera(Cafetera cafe) {
        this.cafe = cafe;
    }

    public Cafetera getCafetera() {
        return cafe;
    }

    public void setVasosPequeno(Vaso vasosPequeno) {
        this.vasosPequeno = vasosPequeno;
    }

    public Vaso getVasosPequeno() {
        return vasosPequeno;
    }

    public void setVasosMediano(Vaso vasosMediano) {
        this.vasosMediano = vasosMediano;
    }

    public Vaso getVasosMediano() {
        return vasosMediano;
    }

    public void setVasosGrande(Vaso vasosGrande) {
        this.vasosGrande = vasosGrande;
    }

    public Vaso getVasosGrande() {
        return vasosGrande;
    }

    public void setAzucarero(Azucarero azucar) {
        this.azucar = azucar;
    }

    public Azucarero getAzucarero() {
        return azucar;
    }

    // ── Lógica principal ───────────────────────────────────────────────

    /**
     * Devuelve el objeto Vaso correspondiente al tipo solicitado.
     * @param tipoDeVaso "pequeno", "mediano" o "grande"
     */
    public Vaso getTipoDeVaso(String tipoDeVaso) {
        switch (tipoDeVaso.toLowerCase()) {
            case "pequeno":  return vasosPequeno;
            case "mediano":  return vasosMediano;
            case "grande":   return vasosGrande;
            default:         return null;
        }
    }

    /**
     * Intenta servir un vaso de café con azúcar.
     *
     * @param vaso              Tipo de vaso seleccionado
     * @param cantidadDeVasos   Número de vasos requeridos (normalmente 1)
     * @param cantidadDeAzucar  Cucharadas de azúcar deseadas
     * @return "Felicitaciones" si todo salió bien,
     *         "No hay Vasos"   si no hay vasos disponibles,
     *         "No hay Cafe"    si no hay café suficiente,
     *         "No hay Azucar"  si no hay azúcar suficiente.
     */
    public String getVasoDeCafe(Vaso vaso, int cantidadDeVasos, int cantidadDeAzucar) {

        // 1. Verificar vasos
        if (!vaso.hasVasos(cantidadDeVasos)) {
            return "No hay Vasos";
        }

        // 2. Verificar café (usa el contenido del vaso como oz requeridas)
        if (!cafe.hasCafe(vaso.getContenido())) {
            return "No hay Cafe";
        }

        // 3. Verificar azúcar
        if (!azucar.hasAzucar(cantidadDeAzucar)) {
            return "No hay Azucar";
        }

        // 4. Descontar recursos
        vaso.giveVasos(cantidadDeVasos);
        cafe.giveCafe(vaso.getContenido());
        azucar.giveAzucar(cantidadDeAzucar);

        return "Felicitaciones";
    }
}
