public class Audio implements IMedia {
    
    @Override
    public void play(){
        System.out.println("Reproduzindo áudio");
    }

    public void stop(){
        System.out.println("Parando áudio");
    }
}
