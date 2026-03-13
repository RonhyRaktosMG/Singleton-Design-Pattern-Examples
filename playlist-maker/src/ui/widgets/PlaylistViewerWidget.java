package ui.widgets;

import javax.swing.*;
import java.awt.*;
import java.util.List;

import playlist.*;

public class PlaylistViewerWidget extends JPanel {
    private JTextArea playlistArea;

    public PlaylistViewerWidget() {

        playlistArea = new JTextArea();
        playlistArea.setEditable(false);
        add(new JScrollPane(playlistArea), BorderLayout.CENTER);

        setPreferredSize(new Dimension(200, 400));

        // Load existing playlists
        loadplaylists();
    }

    private void loadplaylists() {
        PlaylistManager manager = PlaylistManager.getInstance();
        List<String> playlists = manager.getPlaylists();
        
        for (int i = 0; i < playlists.size(); i++) {
            playlistArea.append(playlists.get(i) + "\n");
        }
    }
    
}
