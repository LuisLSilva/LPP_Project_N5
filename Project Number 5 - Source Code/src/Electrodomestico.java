public class Electrodomestico {
    private String marca;
    private int potenciaMax;
    private String estado;

    public Electrodomestico(){

    }

    public Electrodomestico(String marca, int potenciaMax, String estado) {
        this.marca = marca;
        this.potenciaMax = potenciaMax;
        this.estado = estado;
    }

    public Electrodomestico(Electrodomestico electrodomestico){
        this.marca = electrodomestico.marca;
        this.potenciaMax = electrodomestico.potenciaMax;
        this.estado = electrodomestico.estado;
    }

    public String getMarca() {
        return marca;
    }

    public int getPotenciaMax() {
        return potenciaMax;
    }

    public String getEstado() {
        return estado;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setPotenciaMax(int potenciaMax) {
        this.potenciaMax = potenciaMax;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

//    public int consumo(){
//
//        if(!this.estado){
//            return 0;
//        }else{
//            return getPotenciaMax();
//        }
//    }

    @Override
    public String toString() {
        return "Electrodomestico -> [ Marca = " + marca + ", Potência Máxima = " + potenciaMax + ", Estado = " + estado + "]";
    }
}
