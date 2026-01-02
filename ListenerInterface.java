package MusicSystem;

public interface ListenerInterface {
    public String getAccountType();
    public int getSongs();
    public BaseAccount[] getAccounts();
    public void setAccounts(BaseAccount[] accounts);
}
