public class Computer extends Device implements IAdjustableVolume {

    //Construtor
    public Computer(String brand, String model){
        super(brand, model);
    }

    //Ligar o computador
    @Override
    public void turnOn(){
        System.out.println("Ligando o Computador: " + getBrand() + " " + getModel());
        super.setLigado(true);
    }

    //Desligar o Computador
    @Override
    public void turnOff(){
        System.out.println("Desligando o Computador: " + getBrand() + " " + getModel());
        super.setLigado(false);
    }

    //Método para aumentar volume, não permitindo valor abaixo de 0 ou maior que 100
    @Override
    public void increaseVolume(int value){
        if(value >= 0 && value <= 100){
            super.setVolume(value);
            System.out.println("Aumentando o volume do Computador em " +super.getVolume());
        }else{
            System.out.println("Valor invalido para aumentar o volume...");
        }
    }

    //Método para reduzir volume, não permitindo valor abaixo de 0 ou maior que 100
    @Override
    public void decreaseVolume(int value){
        if(value >= 0 && value <= 100){
            super.setVolume(value);
            System.out.println("Diminuindo o volume do Computador em " +super.getVolume());
        }else{
            System.out.println("Valor invalido para reduzir o volume...");
        }
    }

    //Tocar midia, somente se estiver ligado
    @Override
    public void playMedia(IMedia media){
        if(super.isLigado()){
            System.out.println("Reproduzindo mídia no dispositivo: " + super.getBrand()+ " " +super.getModel());
            media.play();
        }else{
            System.out.println("O computador esta desligado! É preciso ligá-lo para reproduzir a mídia...");
        }
    }
}

