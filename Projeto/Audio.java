public class Audio implements IMedia {

    private String name;

    public Audio(String name){
        this.name = name;
    }

    @Override
    public void play(){
        System.out.println("Reproduzindo áudio: " + name);
    }

    @Override
    public void stop(){
        System.out.println("Parando áudio: " + name);
    }

    @Override
    public String getName() {
        return name;
    }
}
