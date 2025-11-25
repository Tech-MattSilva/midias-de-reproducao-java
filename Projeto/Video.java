public class Video implements IMedia {
    
    private String name;

    public Video(String name){
        this.name = name;
    }

    @Override
    public void play(){
        System.out.println("Reproduzindo vídeo: " + name);
    }

    @Override
    public void stop(){
        System.out.println("Parando vídeo: " + name);
    }

    @Override
    public String getName() {
        return name;
    }
}

