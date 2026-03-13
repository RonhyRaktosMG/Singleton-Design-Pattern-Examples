package playlist;

import java.util.List;
import java.util.ArrayList;

public class PlaylistManager {
    private static PlaylistManager instance;
    private List<String> playlists;

    private PlaylistManager ()
    {
        playlists = new ArrayList<>();
    }

    public static PlaylistManager getInstance ()
    {
        if (instance == null) {
            instance = new PlaylistManager();
        }
        return instance;
    }

    public void add(String artist, String title)
    {
        playlists.add(artist + " - " + title);
    }

    public List<String> getPlaylists()
    {
        return playlists;
    }
}
