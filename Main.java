package MusicSystem;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter account type (FREE / PREMIUM):");
        String type = sc.nextLine();

        System.out.println("Enter number of songs:");
        int songs = sc.nextInt();
        Listener listener = new Listener(0, type, songs);

        BaseAccount[] arr = listener.getAccounts();

        if (listener.getAccountType().equals("FREE")) {

            FreeAccount free = new FreeAccount(0);
            free.setListener(listener);

            arr[0] = free;
            arr[0].playSong(listener.getSongs());

            System.out.println("Limited songs with ads");
        }


        else if (listener.getAccountType().equals("PREMIUM")) {

            PremiumAccount premium = new PremiumAccount(0);
            premium.setListener(listener);

            arr[1] = premium;           // ← SAME PATTERN
            arr[1].playSong(listener.getSongs());

            System.out.println("Unlimited songs");
        }

        else {
            System.out.println("Invalid account type");
        }

        sc.close();
    }
}
