import volume.*;

public class Main {
    
    public static void main(String[] args) {
        VolumeManager manager1 = VolumeManager.getInstance();
        manager1.incrementCurrentVolume();
        System.out.println(manager1);

        VolumeManager manager2 = VolumeManager.getInstance();
        manager2.incrementCurrentVolume();
        System.out.println(manager2);
    }

}
