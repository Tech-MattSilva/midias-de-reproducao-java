
public class Main {
    public static void main(String[] args) {
        //Instancias
        Tv televisao = new Tv("Samsung", "Smart TV");
        Computer computador = new Computer("Lenovo", "Notebook gamer LOQ");
        Smartphone celular = new Smartphone("Samsung", "S23 Ultra");

        Audio audio1 = new Audio("Podcast de Tecnologia");
        Video video1 = new Video("Filme Star Wars");
        Video video2 = new Video("Video MrBeast");

        System.out.println("----SIMULACAO COM A TELEVISAO----");
            televisao.turnOn();
            televisao.playMedia(video1);
            televisao.adjustBrightness(75);
            televisao.increaseVolume(50);
            video1.stop();
            televisao.turnOff();
        System.out.println("");

        System.out.println("----SIMULACAO COM O SMARTPHONE----");
            celular.turnOn();
            celular.playMedia(audio1);
            celular.adjustBrightness(60);
            celular.increaseVolume(80);
            audio1.stop();
            celular.turnOff();
        System.out.println("");

        System.out.println("----SIMULACAO COM O COMPUTADOR----");
            computador.turnOn();
            computador.playMedia(video2);
            computador.increaseVolume(100);
            video2.stop();
            computador.turnOff();
        System.out.println("");
       
        
    }
}
