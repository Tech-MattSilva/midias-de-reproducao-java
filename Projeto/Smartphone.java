public class Smartphone extends Device implements IScreenAdjustable, IAdjustableVolume {
    
    //Construtor
    public Smartphone(String brand, String model){
        super(brand, model);
    }


    //Ligar o Smartphone
    @Override
    public void turnOn(){
        System.out.println("Ligando o Smartphone: " + getBrand() + " " + getModel());
        super.setLigado(true);
    }

    //Desligar o Smartphone
    @Override
    public void turnOff(){
        System.out.println("Desligando o Smartphone: " + getBrand() + " " + getModel());
        super.setLigado(false);
    }

    //Ajustar o brilho
    @Override
    public void adjustBrightness(int value){
        System.out.println("Ajustando o brilho do Smartphone para " + value);
    }

    //Ajustar o contraste
    @Override
    public void adjustContrast(int value){
        System.out.println("Ajustando o contraste do Smartphone para " + value);
    }

    //Método para aumentar volume, não permitindo valor abaixo de 0 ou maior que 100
    @Override
    public void increaseVolume(int value){
        if(value >= 0 && value <= 100){
            super.setVolume(value);
            System.out.println("Aumentando o volume do Smartphone em " +super.getVolume());
        }else{
            System.out.println("Valor invalido para aumentar o volume...");
        }
    }

    //Método para reduzir volume, não permitindo valor abaixo de 0 ou maior que 100
    @Override
    public void decreaseVolume(int value){
        if(value >= 0 && value <= 100){
            super.setVolume(value);
            System.out.println("Diminuindo o volume do Smartphone em " +super.getVolume());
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
            System.out.println("O smartphone esta desligado! É preciso ligá-lo para reproduzir a mídia...");
        }
    }
}

