public class MaquinaLavar extends Electrodomestico {

    private double capacidade;
    private char eficiencia_energetica;


    public MaquinaLavar(String marca, int potenciaMax, String estado, double capacidade, char eficiencia_energetica) {
        super(marca, potenciaMax, estado);
        this.capacidade = capacidade;
        this.eficiencia_energetica = eficiencia_energetica;
    }

    public MaquinaLavar(Electrodomestico electrodomestico, double capacidade, char eficiencia_energetica) {
        super(electrodomestico.getMarca(), electrodomestico.getPotenciaMax(), electrodomestico.getEstado());
        this.capacidade = capacidade;
        this.eficiencia_energetica = eficiencia_energetica;
    }

    public MaquinaLavar(double capacidade, char eficiencia_energetica) {
        this.capacidade = capacidade;
        this.eficiencia_energetica = eficiencia_energetica;
    }

    public MaquinaLavar(MaquinaLavar maquinaLavar) {
        this.capacidade = maquinaLavar.capacidade;
        this.eficiencia_energetica = maquinaLavar.eficiencia_energetica;
    }

    public double getCapacidade() {
        return capacidade;
    }

    public void setKg(double capacidade) {
        this.capacidade = capacidade;
    }

    public char getEficiencia_energetica() {
        return eficiencia_energetica;
    }

    public void setEficiencia_energetica(char eficiencia_energetica) {
        this.eficiencia_energetica = eficiencia_energetica;
    }

    @Override
    public String toString() {
        return  super.toString()+ ", Máquina de Lavar [" + " Capacidade = " + capacidade +"Kgs , Eficiência Energética = " + eficiencia_energetica + "]";
    }
}





