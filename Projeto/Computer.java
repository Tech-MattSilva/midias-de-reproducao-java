public class Computer extends Device implements IAdjustableVolume{
    public Computer(String brand, String model){
        super(brand, model);
    }

    @Override
    public void turnOn(){
        System.out.println("Ligando o Computador: " +super.getBrand() + super.getModel());
    }

    @Override
    public void turnOff(){
        System.out.println("Desligando o Computador: " +super.getBrand() + super.getModel());
    }

    @Override
    public void playMedia(IMedia media){
        System.out.println("Reproduzindo " + media.getName());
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
