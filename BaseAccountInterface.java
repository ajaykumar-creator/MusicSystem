package MusicSystem;

public interface BaseAccountInterface {
    public void playSong(int songs);
    public void stopSong();
    public int getPlaylistId();
    public void setPlaylistId(int playlistId);
    public int getDuration();
    public void setDuration(int duration);
    public Listener getListener();
    public void setListener(Listener listener);
    }
