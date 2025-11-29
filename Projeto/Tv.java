public class Tv extends Device implements IScreenAdjustable, IAdjustableVolume {

    //Construtor
    public Tv(String brand, String model){
        super(brand, model);
    }

    //Ligar a TV
    @Override
    public void turnOn(){
        System.out.println("Ligando o TV: " + getBrand() + " " + getModel());
        super.setLigado(true);
    }

    //Desligar a TV
    @Override
    public void turnOff(){
        System.out.println("Desligando o TV: " + getBrand() + " " + getModel());
        super.setLigado(false); 
    }

    //Ajustar o brilho
    @Override
    public void adjustBrightness(int value){
        System.out.println("Ajustando o brilho da TV para " + value);
    }

    //Ajustar o contraste
    @Override
    public void adjustContrast(int value){
        System.out.println("Ajustando o contraste da TV para " + value);
    }

    //Método para aumentar volume, não permitindo valor abaixo de 0 ou maior que 100
    @Override
    public void increaseVolume(int value){
        if(value >= 0 && value <= 100){
            super.setVolume(value);
            System.out.println("Aumentando o volume da TV em " +super.getVolume());
        }else{
            System.out.println("Valor invalido para aumentar o volume...");
        }
    }

    //Método para reduzir volume, não permitindo valor abaixo de 0 ou maior que 100
    @Override
    public void decreaseVolume(int value){
        if(value >= 0 && value <= 100){
            super.setVolume(value);
            System.out.println("Diminuindo o volume da TV em " +super.getVolume());
        }else{
            System.out.println("Valor invalido para reduzir o volume...");
        }
    }

    //Tocar mídia, somente se o dispositivo estiver ligado
    @Override
    public void playMedia(IMedia media){
        if(super.isLigado()){
            System.out.println("Reproduzindo mídia no dispositivo: " + super.getBrand()+ " " +super.getModel());
            media.play();
        }else{
            System.out.println("A televisao esta desligada! É preciso ligá-la para reproduzir a mídia...");
        }
    }
}
