public class ColunaSom {

    private int potencia;
    private String estado;

    public ColunaSom() {

    }

    public ColunaSom(int potencia, String estado) {
        this.potencia = potencia;
        this.estado = estado;
    }

    public ColunaSom(ColunaSom colunaSom) {
        this.potencia = colunaSom.potencia;
        this.estado = colunaSom.estado;
    }

    public int getPotencia() {
        return potencia;
    }

    public void setPotencia(int potencia) {
        this.potencia = potencia;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
            return "Potência = " + potencia + ", Ligado = " + estado + ']';
        }
    }


