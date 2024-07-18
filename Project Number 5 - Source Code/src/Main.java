
import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        List<Electrodomestico> lista = new ArrayList<>();

        do {

            System.out.println();
            System.out.println("Escolhe uma seguinte opção:");
            System.out.println("1 - Registo de Televisões.");
            System.out.println("2 - Registo de MicroOndas.");
            System.out.println("3 - Registo de Máquinas de Lavar.");
            System.out.println("4 - Ver a lista de Electrodomésticos inseridos.");
            System.out.println("5 - Alterar dados de um registo.");
            System.out.println("6 - A contagem dos aparelhos na lista de electrodomésticos.");
            System.out.println("7 - Sair do programa.");
            System.out.println();

            System.out.print("Escolha:");
            Scanner input = new Scanner(System.in);
            int choice = input.nextInt();


            switch (choice) {

                case 1:
                    System.out.println("-- Registe uma Televisão-- ");
                    System.out.println();

                    Electrodomestico electrodomestico = new Main().registeElectrodomestico();

                    System.out.print("Introduza o canal, por defeito em que está a televisão:");
                    Scanner inputCanal = new Scanner(System.in);
                    int canal = inputCanal.nextInt();

                    System.out.print("Introduza o volume, por defeito em que está a televisão:");
                    Scanner inputVolume = new Scanner(System.in);
                    int volume = inputVolume.nextInt();

                    System.out.print("Introduza o tamanho fixo da televisão:");
                    Scanner inputTamanho = new Scanner(System.in);
                    int tamanho = inputTamanho.nextInt();

                    System.out.println("A Televisão tem coluna de som?");
                    System.out.print("Resposta:");
                    Scanner inputResposta = new Scanner(System.in);
                    String resposta = inputResposta.next();

                    if(resposta.equals("sim".toLowerCase().trim())){

                        System.out.print("Insira a potência da coluna de som:");
                        Scanner inputPotencia = new Scanner(System.in);
                        int potencia = inputPotencia.nextInt();

                        System.out.println("A coluna de som está ligada?");
                        System.out.print("Resposta:");
                        Scanner inputLigado = new Scanner(System.in);
                        String ligado = inputLigado.next();

                        if(!ligado.equals("sim")){
                            ligado="não";
                        }

                        lista.add(new Tv(electrodomestico, canal, volume, tamanho, new ColunaSom(potencia, ligado)));
                    }
                    else{
                        lista.add(new Tv(electrodomestico, canal, volume, tamanho, null));
                    }

                    break;

                case 2:
                    System.out.println("-- Registe um MicroOndas -- ");
                    System.out.println();

                    electrodomestico = new Main().registeElectrodomestico();

                    System.out.print("Introduza a potência do MicroOndas:");
                    Scanner inputPotencia = new Scanner(System.in);
                    int potencia = inputPotencia.nextInt();

                    System.out.print("Introduza o tempo de funcionamento do MicroOndas:");
                    Scanner inputTempo = new Scanner(System.in);
                    int tempo = inputTempo.nextInt();

                    lista.add(new MicroOndas(electrodomestico, potencia, tempo));

                    break;

                case 3:

                    System.out.println("-- Registe uma Máquina de Lavar -- ");
                    System.out.println();

                    electrodomestico = new Main().registeElectrodomestico();

                    System.out.print("Introduza a capacidade da Máquina de lavar:");
                    Scanner inputCapacidade = new Scanner(System.in);
                    int capacidade = inputCapacidade.nextInt();

                    System.out.print("Introduza qual a letra de Eficiência Energética:");
                    Scanner inputEE = new Scanner(System.in);
                    char eficiencia_energetica = inputEE.next().toUpperCase().charAt(0);

                    lista.add(new MaquinaLavar(electrodomestico, capacidade, eficiencia_energetica));
                    break;

                case 4:

                    for(int i=0; i<lista.size(); i++){
                        String result = lista.get(i).toString();
                        System.out.println("Número da lista:"+(i+1)+" - " +result);
                    }

                    break;

                case 5:
                    System.out.println("Escolha dentro da lista de Electrodoméstico, o número do registo que deseja alterar?");
                    Scanner inputNum = new Scanner(System.in);
                    int numLista = inputNum.nextInt();
                    numLista= numLista-1;

                    System.out.println("[ A lista ]");
                    for(int i=0; i<lista.size(); i++){
                        String result = lista.get(i).toString();
                        System.out.println("Número da lista:"+(i+1)+" - " +result);
                    }

                    System.out.println();

                    if(numLista<lista.size()) {

                        for (int i = 0; i < lista.size(); i++) {

                            if ((i) == numLista){
                                if(lista.get(i) instanceof Tv) {

                                    Electrodomestico setElectrodomestico = new Main().registeElectrodomestico();
                                    Tv setTv = new Main().registeTv();

                                    lista.set(i, new Tv(setElectrodomestico, setTv.getCanal(), setTv.getVolume(), setTv.getTamanhoFixo(), setTv.getColunaSom()));

                                } else if (lista.get(i) instanceof MaquinaLavar) {

                                    Electrodomestico setElectrodomestico2 = new Main().registeElectrodomestico();
                                    MaquinaLavar setMaquinaLavar = new Main().registeMaquinaLavar();

                                    lista.set(i, new MaquinaLavar(setElectrodomestico2, setMaquinaLavar.getCapacidade(), setMaquinaLavar.getEficiencia_energetica()));

                                } else if (lista.get(i) instanceof MicroOndas) {
                                    Electrodomestico setElectrodomestico3 = new Main().registeElectrodomestico();
                                    MicroOndas microOndas = new Main().registeMicroOndas();

                                    lista.set(i, new MicroOndas(setElectrodomestico3, microOndas.getPotencia(), microOndas.getTempoFuncionamento()));
                                }

                            }
                        }
                    }
                    else{
                        System.out.println("O número do registo que introduziu não existe. Necessita de introduzir um número maior 0 e menor que "+lista.size());
                    }

                    System.out.println();
                    System.out.println("[ Lista actualizada ]. ");

                    for(int i=0; i<lista.size(); i++){
                        String result = lista.get(i).toString();
                        System.out.println("Número da lista:"+(i+1)+" - " +result);
                    }

                    break;

                case 6:

                    int tvCounter = 0, maquilavarCounter = 0, microOndasCounter = 0;

                    for(int i=0; i<lista.size(); i++) {

                        if (lista.get(i) instanceof Tv) {
                            tvCounter++;
                        } else if (lista.get(i) instanceof MaquinaLavar) {
                            maquilavarCounter++;
                        } else if (lista.get(i) instanceof MicroOndas) {
                            microOndasCounter++;
                        }
                    }

                        System.out.println("Contagem dos aparelhos na lista de Electrodomésticos:");
                        System.out.println("Número de Televisões: "+tvCounter);
                        System.out.println("Número de MicroOndas:" +microOndasCounter);
                        System.out.println("Número de Máquinas de Lavar: "+maquilavarCounter);
                        break;

                case 7:
                    System.out.println("Saiu do programa.");
                    System.exit(0);
            }

        } while (true);
    }

    public Electrodomestico registeElectrodomestico(){

        System.out.print("Introduze a marca do electrodoméstico:");
        Scanner inputMarca = new Scanner(System.in);
        String marca = inputMarca.next();

        System.out.print("Introduza a potencia máxima electrodoméstico:");
        Scanner inputPotenciaMaxima = new Scanner(System.in);
        int potenciaMaxima = inputPotenciaMaxima.nextInt();

        System.out.print("Introduza o estado electrodoméstico [ligado ou desligado]:");
        Scanner inputEstado = new Scanner(System.in);
        String estado = inputEstado.next();

        if(!estado.equals("ligado")){
            estado = "desligado";
        }


        return new Electrodomestico(marca, potenciaMaxima, estado);
    }

    public Tv registeTv(){

        System.out.print("Introduza o canal, por defeito em que está a televisão:");
        Scanner inputCanal = new Scanner(System.in);
        int canal = inputCanal.nextInt();

        System.out.print("Introduza o volume, por defeito em que está a televisão:");
        Scanner inputVolume = new Scanner(System.in);
        int volume = inputVolume.nextInt();

        System.out.print("Introduza o tamanho fixo da televisão:");
        Scanner inputTamanho = new Scanner(System.in);
        int tamanho = inputTamanho.nextInt();

        System.out.println("A Televisão tem coluna de som?");
        System.out.print("Resposta:");
        Scanner inputResposta = new Scanner(System.in);
        String resposta = inputResposta.next();

        if(resposta.equals("sim".toLowerCase().trim())){

            System.out.print("Insira a potência da coluna de som:");
            Scanner inputPotencia = new Scanner(System.in);
            int potencia = inputPotencia.nextInt();

            System.out.println("A coluna de som está ligada?");
            System.out.print("Resposta:");
            Scanner inputLigado = new Scanner(System.in);
            String ligado = inputLigado.next();

            if(!ligado.equals("sim")){
                ligado="não";
            }

            return new Tv(canal, volume, tamanho, new ColunaSom(potencia, ligado));
        }
        else{
            return new Tv(canal, volume, tamanho, null);
        }
    }

    public MicroOndas registeMicroOndas() {

        System.out.print("Introduza a potência do MicroOndas:");
        Scanner inputPotencia = new Scanner(System.in);
        int potencia = inputPotencia.nextInt();

        System.out.print("Introduza o tempo de funcionamento do MicroOndas:");
        Scanner inputTempo = new Scanner(System.in);
        int tempo = inputTempo.nextInt();

        return new MicroOndas(potencia, tempo);

    }

    public MaquinaLavar registeMaquinaLavar(){

        System.out.print("Introduza a capacidade da Máquina de lavar:");
        Scanner inputCapacidade = new Scanner(System.in);
        int capacidade = inputCapacidade.nextInt();

        System.out.print("Introduza qual a letra de Eficiência Energética:");
        Scanner inputEE = new Scanner(System.in);
        char eficiencia_energetica = inputEE.next().toUpperCase().charAt(0);

        return new MaquinaLavar(capacidade, eficiencia_energetica);
    }


}

