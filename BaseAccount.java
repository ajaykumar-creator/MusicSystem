package MusicSystem;

public abstract class BaseAccount implements BaseAccountInterface{
    private  int playlistId;
    private int duration;
    private Listener listener;

    public void playSong(int songs){
        duration=songs*3;
        System.out.println("Song Playing");
        System.out.println("Duration:"+duration+"mins");
    }; //abstract

    public void stopSong() {
        System.out.println("Song Stopped");
    }

    public int getPlaylistId() {
        return playlistId;
    }

    public void setPlaylistId(int playlistId) {
        this.playlistId = playlistId;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public Listener getListener() {
        return listener;
    }

    public void setListener(Listener listener) {
        this.listener = listener;
    }
}