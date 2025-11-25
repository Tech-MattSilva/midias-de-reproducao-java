public abstract class Device {
    
    private String brand;
    private String model;

    public Device(String brand, String model){
        this.brand = brand;
        this.model = model;
    }

    public abstract void turnOn();
    public abstract void turnOff();

    public void playMedia(IMedia media){
        System.out.println("Reproduzindo mídia no dispositivo: " + brand + " " + model);
        media.play();
    }

    public String getBrand(){
        return brand;
    }

    public String getModel(){
        return model;
    }
}

