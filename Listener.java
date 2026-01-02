package MusicSystem;

public class Listener implements ListenerInterface{
    private int playlistId;
    private String accountType;
    private int songs;
    private BaseAccount[] accounts = new BaseAccount[2];

    // Constructor
    public Listener(int playlistId, String accountType, int songs) {
        this.playlistId = playlistId;
        this.accountType = accountType;
        this.songs = songs;
    }

    public String getAccountType() {
        return accountType;
    }
    public int getSongs() {
        return songs;
    }

    public BaseAccount[] getAccounts() {
        return accounts;
    }

    public void setAccounts(BaseAccount[] accounts) {
        this.accounts = accounts;
    }
}