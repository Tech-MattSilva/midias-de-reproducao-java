public abstract class Device {
    //Atributos 
    private String brand;
    private String model;
    private boolean ligado = false;
    private int volume = 0;

    //Construtor
    public Device(String brand, String model){
        this.brand = brand;
        this.model = model;
    }

    //Metodos abstratos
    public abstract void turnOn();
    public abstract void turnOff();

    //Metodo que da play em uma midia
    public void playMedia(IMedia media){
        System.out.println("Reproduzindo mídia no dispositivo: " + brand + " " + model);
        media.play();
    }

    //Getters e Setters
    public String getBrand(){
        return brand;
    }

    public String getModel(){
        return model;
    }

    public boolean isLigado() {
        return ligado;
    }

    public void setLigado(boolean ligado) {
        this.ligado = ligado;
    }

    public int getVolume() {
        return volume;
    }

    public void setVolume(int volume) {
        this.volume = volume;
    }

    
}

