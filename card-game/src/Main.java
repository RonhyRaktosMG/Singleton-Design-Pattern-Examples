import game.*;

public class Main {
    
    public static void main(String[] args) {
        GameManager manager = GameManager.getInstance();


        manager.setGameStatus("Playing");

        System.out.println(manager);
    }

}
