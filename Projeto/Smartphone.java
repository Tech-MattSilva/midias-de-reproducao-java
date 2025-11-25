public class Smartphone extends Device implements IScreenAdjustable, IAdjustableVolume{
    
    public Smartphone(String brand, String model){
        super(brand, model);
    }

    @Override
    public void turnOn(){
        System.out.println("Ligando o Smartphone: " +super.getBrand() + super.getModel());
    }

    @Override
    public void turnOff(){
        System.out.println("Desligando o Smartphone: " +super.getBrand() + super.getModel());
    }

    @Override
    public void playMedia(IMedia media){
        System.out.println("Reproduzindo " + media.getName());
    }

    @Override
    public void adjustBrightness(int value){
        int brightnessValue = value;
        System.out.println("Brilho ajustado para " +brightnessValue);
    }

    @Override
    public void adjustContrast(int value){
        int contrastValue = value;
        System.out.println("Contraste ajustado para " +contrastValue);
    }

    @Override
    public void increaseVolume(int value){
        int increaseValue = value;
        System.out.println("Volume aumentado para " +increaseValue);
    }

    @Override
    public void decreaseVolume(int value){
        int decreaseValue = value;
        System.out.println("Volume reduzido para " +decreaseValue);
    }
}
