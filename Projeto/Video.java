public class Video implements IMedia{
    private String name;

    public Video(String name){
        this.name = name;
    }

    

    @Override
    public void play(){
        System.out.println("Reproduzindo vídeo");
    }

    @Override
    public void stop(){
        System.out.println("Parando vídeo");
    }



    public String getName() {
        return name;
    }



    public void setName(String name) {
        this.name = name;
    }


}
