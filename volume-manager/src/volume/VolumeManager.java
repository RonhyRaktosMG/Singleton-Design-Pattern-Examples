package volume;


public class VolumeManager 
{
    public VolumeManager() {

    }


    private static VolumeManager instance;

    public static VolumeManager getInstance()
    {
        if (VolumeManager.instance == null)
        {
            VolumeManager.instance = new VolumeManager();
        }
        return VolumeManager.instance;
    }


    private int currentVolume = 10;


    public void setCurrentVolume (int _volume)
    {
        currentVolume = _volume;
    }

    public void incrementCurrentVolume ()
    {
        currentVolume++;
        
        if (currentVolume > 100)
        {
            currentVolume = 100;
        }
    }

    public void decrementCurrentVolume ()
    {
        currentVolume--;

        if (currentVolume < 0)
        {
            currentVolume = 0;
        }
    }

    @Override
    public String toString()
    {
        return "Volume : " + currentVolume + "\n";
    } 

}